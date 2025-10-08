package s03;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.d0;
import ph5.n0;

/* loaded from: classes.dex */
public final class n {
    public n(kotlin.jvm.internal.i iVar) {
    }

    public final o a(String baseLibPath) {
        Set setV0;
        kotlin.jvm.internal.o.g(baseLibPath, "baseLibPath");
        synchronized (this) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Map map = p.f351355b;
            if (map.containsKey(baseLibPath)) {
                Object obj = ((LinkedHashMap) map).get(baseLibPath);
                kotlin.jvm.internal.o.d(obj);
                if (jCurrentTimeMillis - ((Number) obj).longValue() < 500) {
                    m2.j("LiteAppHelper", "baseLibPath:" + baseLibPath + " has recently check.", null);
                    return new o(true, "");
                }
            }
            map.put(baseLibPath, Long.valueOf(jCurrentTimeMillis));
            try {
                try {
                    x1 x1VarN = w6.n(baseLibPath);
                    String str = x1VarN != null ? x1VarN.f199917a : null;
                    if (str == null) {
                        m2.e("LiteAppHelper", "packageRelPath == null", null);
                        o oVar = new o(false, baseLibPath);
                        m2.j("LiteAppHelper", "check_package_integrity " + baseLibPath + " Execution time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
                        return oVar;
                    }
                    int length = str.length() + 1;
                    z7 z7VarA = z7.a(baseLibPath.concat("/signatures.json"));
                    String str2 = z7VarA.f199965f;
                    if (str2 != null) {
                        String strK = e8.k(str2, false, false);
                        if (!z7VarA.f199965f.equals(strK)) {
                            z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                        }
                    }
                    z2 z2VarO = a3.f199467a.o(z7VarA, null);
                    if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                        m2.e("LiteAppHelper", "signatures not exist", null);
                        o oVar2 = new o(false, "signatures.json");
                        m2.j("LiteAppHelper", "check_package_integrity " + baseLibPath + " Execution time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
                        return oVar2;
                    }
                    Iterable iterableT = w6.t(baseLibPath, true);
                    if (iterableT != null) {
                        ArrayList arrayList = new ArrayList(d0.q(iterableT, 10));
                        Iterator it = iterableT.iterator();
                        while (it.hasNext()) {
                            String relPath = ((x1) it.next()).f199917a;
                            kotlin.jvm.internal.o.f(relPath, "relPath");
                            String strSubstring = relPath.substring(length);
                            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                            arrayList.add(strSubstring);
                        }
                        setV0 = n0.V0(arrayList);
                    } else {
                        setV0 = null;
                    }
                    if (setV0 == null) {
                        o oVar3 = new o(false, baseLibPath);
                        m2.j("LiteAppHelper", "check_package_integrity " + baseLibPath + " Execution time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
                        return oVar3;
                    }
                    JSONArray jSONArray = new JSONObject(w6.N(baseLibPath + "/signatures.json")).getJSONArray("signatures");
                    if (jSONArray == null) {
                        m2.e("LiteAppHelper", "signatures json array not found.", null);
                        o oVar4 = new o(false, "signatures.json");
                        m2.j("LiteAppHelper", "check_package_integrity " + baseLibPath + " Execution time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
                        return oVar4;
                    }
                    int length2 = jSONArray.length();
                    for (int i16 = 0; i16 < length2; i16++) {
                        String string = jSONArray.getJSONObject(i16).getString("file");
                        if (!setV0.contains(string)) {
                            m2.e("LiteAppHelper", "File does not exist: " + string, null);
                            kotlin.jvm.internal.o.d(string);
                            o oVar5 = new o(false, string);
                            m2.j("LiteAppHelper", "check_package_integrity " + baseLibPath + " Execution time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
                            return oVar5;
                        }
                    }
                    m2.j("LiteAppHelper", "all File exist", null);
                    o oVar6 = new o(true, "");
                    m2.j("LiteAppHelper", "check_package_integrity " + baseLibPath + " Execution time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
                    return oVar6;
                } catch (IOException e16) {
                    m2.e("LiteAppHelper", oh5.a.b(e16), null);
                    o oVar7 = new o(false, "IOException");
                    m2.j("LiteAppHelper", "check_package_integrity " + baseLibPath + " Execution time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
                    return oVar7;
                } catch (JSONException e17) {
                    m2.e("LiteAppHelper", oh5.a.b(e17), null);
                    o oVar8 = new o(false, "JSONException");
                    m2.j("LiteAppHelper", "check_package_integrity " + baseLibPath + " Execution time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
                    return oVar8;
                } catch (Exception e18) {
                    m2.e("LiteAppHelper", oh5.a.b(e18), null);
                    o oVar9 = new o(false, "Exception");
                    m2.j("LiteAppHelper", "check_package_integrity " + baseLibPath + " Execution time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
                    return oVar9;
                }
            } catch (Throwable th6) {
                m2.j("LiteAppHelper", "check_package_integrity " + baseLibPath + " Execution time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
                throw th6;
            }
        }
    }

    public final o b(String packagePath) {
        Set setV0;
        kotlin.jvm.internal.o.g(packagePath, "packagePath");
        synchronized (this) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Map map = p.f351355b;
            if (map.containsKey(packagePath)) {
                Object obj = ((LinkedHashMap) map).get(packagePath);
                kotlin.jvm.internal.o.d(obj);
                if (jCurrentTimeMillis - ((Number) obj).longValue() < 500) {
                    m2.j("LiteAppHelper", "packagePath:" + packagePath + " has recently check.", null);
                    return new o(true, "");
                }
            }
            map.put(packagePath, Long.valueOf(jCurrentTimeMillis));
            try {
                try {
                    x1 x1VarN = w6.n(packagePath);
                    String str = x1VarN != null ? x1VarN.f199917a : null;
                    if (str == null) {
                        m2.e("LiteAppHelper", "packageRelPath == null", null);
                        o oVar = new o(false, packagePath);
                        m2.j("LiteAppHelper", "check_package_integrity " + packagePath + " Execution time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
                        return oVar;
                    }
                    int length = str.length() + 1;
                    z7 z7VarA = z7.a(packagePath.concat("/signatures.json"));
                    String str2 = z7VarA.f199965f;
                    if (str2 != null) {
                        String strK = e8.k(str2, false, false);
                        if (!z7VarA.f199965f.equals(strK)) {
                            z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                        }
                    }
                    z2 z2VarO = a3.f199467a.o(z7VarA, null);
                    if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
                        m2.e("LiteAppHelper", "signatures not exist", null);
                        o oVar2 = new o(false, "signatures.json");
                        m2.j("LiteAppHelper", "check_package_integrity " + packagePath + " Execution time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
                        return oVar2;
                    }
                    Iterable iterableT = w6.t(packagePath, true);
                    if (iterableT != null) {
                        ArrayList arrayList = new ArrayList(d0.q(iterableT, 10));
                        Iterator it = iterableT.iterator();
                        while (it.hasNext()) {
                            String relPath = ((x1) it.next()).f199917a;
                            kotlin.jvm.internal.o.f(relPath, "relPath");
                            String strSubstring = relPath.substring(length);
                            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                            arrayList.add(strSubstring);
                        }
                        setV0 = n0.V0(arrayList);
                    } else {
                        setV0 = null;
                    }
                    if (setV0 == null) {
                        o oVar3 = new o(false, packagePath);
                        m2.j("LiteAppHelper", "check_package_integrity " + packagePath + " Execution time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
                        return oVar3;
                    }
                    JSONArray jSONArray = new JSONObject(w6.N(packagePath + "/signatures.json")).getJSONArray("signatures");
                    if (jSONArray == null) {
                        m2.e("LiteAppHelper", "signatures json array not found.", null);
                        o oVar4 = new o(false, "signatures.json");
                        m2.j("LiteAppHelper", "check_package_integrity " + packagePath + " Execution time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
                        return oVar4;
                    }
                    int length2 = jSONArray.length();
                    for (int i16 = 0; i16 < length2; i16++) {
                        String string = jSONArray.getJSONObject(i16).getString("file");
                        if (!setV0.contains(string)) {
                            m2.e("LiteAppHelper", "File does not exist: " + string, null);
                            kotlin.jvm.internal.o.d(string);
                            o oVar5 = new o(false, string);
                            m2.j("LiteAppHelper", "check_package_integrity " + packagePath + " Execution time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
                            return oVar5;
                        }
                    }
                    m2.j("LiteAppHelper", "all File exist", null);
                    o oVar6 = new o(true, "");
                    m2.j("LiteAppHelper", "check_package_integrity " + packagePath + " Execution time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
                    return oVar6;
                } catch (IOException e16) {
                    m2.e("LiteAppHelper", oh5.a.b(e16), null);
                    o oVar7 = new o(false, "IOException");
                    m2.j("LiteAppHelper", "check_package_integrity " + packagePath + " Execution time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
                    return oVar7;
                } catch (JSONException e17) {
                    m2.e("LiteAppHelper", oh5.a.b(e17), null);
                    o oVar8 = new o(false, "JSONException");
                    m2.j("LiteAppHelper", "check_package_integrity " + packagePath + " Execution time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
                    return oVar8;
                } catch (Exception e18) {
                    m2.e("LiteAppHelper", oh5.a.b(e18), null);
                    o oVar9 = new o(false, "Exception");
                    m2.j("LiteAppHelper", "check_package_integrity " + packagePath + " Execution time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
                    return oVar9;
                }
            } catch (Throwable th6) {
                m2.j("LiteAppHelper", "check_package_integrity " + packagePath + " Execution time: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms", null);
                throw th6;
            }
        }
    }
}
