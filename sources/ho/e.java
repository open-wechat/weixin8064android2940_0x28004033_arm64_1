package ho;

import android.text.TextUtils;
import android.util.SparseArray;
import com.tencent.mm.plugin.webview.ui.tools.q4;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.z2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes6.dex */
public class e {

    /* renamed from: f */
    public static final String f263466f = z2.f184811a + "configlist/";

    /* renamed from: a */
    public final SparseArray f263467a = new SparseArray();

    /* renamed from: b */
    public final r4 f263468b = r4.H("configListDecoder_debug_xml");

    /* renamed from: c */
    public final List f263469c = new ArrayList();

    /* renamed from: d */
    public final Set f263470d = new LinkedHashSet();

    /* renamed from: e */
    public volatile boolean f263471e = false;

    public static String c(int i16) {
        return f263466f + "config_" + i16 + ".xml";
    }

    public List a() throws IOException {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        String strA = h.a(new String[]{"FullScreenMpLinkPrefixList", "MpLinkPrefix"});
        h hVarD = d(1);
        Map map = null;
        if (hVarD != null && (hVarD instanceof i)) {
            HashMap map2 = ((i) hVarD).f263483f;
            if (map2.containsKey("MPConfig")) {
                Object obj = ((HashMap) map2.get("MPConfig")).get(strA);
                if (obj instanceof Map) {
                    map = (Map) obj;
                } else {
                    m2.s("MicroMsg.ConfigListInfoExtension", "get item list, but item object no instance of list", null);
                }
            }
        }
        if (map != null && !map.isEmpty()) {
            for (int i16 = 0; i16 < 100; i16++) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(i16 == 0 ? strA : strA + i16);
                sb6.append(".");
                String string = sb6.toString();
                Iterator it = map.keySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z16 = false;
                        break;
                    }
                    if (((String) it.next()).startsWith(string)) {
                        z16 = true;
                        break;
                    }
                }
                if (!z16) {
                    break;
                }
                String str = (String) map.get(string + "urlPrefix");
                if (!TextUtils.isEmpty(str)) {
                    io.a aVar = new io.a();
                    o.g(str, "<set-?>");
                    aVar.f271255a = str;
                    for (int i17 = 0; i17 < 100; i17++) {
                        StringBuilder sb7 = new StringBuilder();
                        sb7.append(string);
                        sb7.append(i17 != 0 ? "showTypeList.showType" + i17 : "showTypeList.showType");
                        String string2 = sb7.toString();
                        if (!map.containsKey(string2)) {
                            break;
                        }
                        String str2 = (String) map.get(string2);
                        if (TextUtils.isEmpty(str2)) {
                            break;
                        }
                        try {
                            aVar.f271256b.add(Integer.valueOf(str2.trim()));
                        } catch (NumberFormatException unused) {
                        }
                    }
                    arrayList.add(aVar);
                }
            }
        }
        return arrayList;
    }

    public String b(int i16, String str, String str2) {
        h hVarD = d(i16);
        if (hVarD == null) {
            return null;
        }
        HashMap map = hVarD.f263480b;
        if (map.containsKey(str)) {
            return (String) ((HashMap) map.get(str)).get(str2);
        }
        return null;
    }

    public final h d(int i16) throws IOException {
        if (!this.f263471e) {
            synchronized (this) {
                if (!this.f263471e) {
                    int i17 = 0;
                    while (true) {
                        int[] iArr = h.f263478e;
                        if (i17 >= 1) {
                            break;
                        }
                        f(iArr[i17]);
                        i17++;
                    }
                    this.f263471e = true;
                }
            }
        }
        if (this.f263467a.get(i16) == null) {
            f(i16);
        }
        return (h) this.f263467a.get(i16);
    }

    public List e() {
        String strB = b(1, "IBeacon", "Content");
        if (x8.K0(strB)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        try {
            Iterator<String> itKeys = new JSONObject(strB.replace(",}", "}")).keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (next != null) {
                    arrayList.add(next.toString());
                }
            }
        } catch (JSONException e16) {
            m2.e("MicroMsg.ConfigListDecoder", "[oneliang] json parse exception: " + e16.getMessage(), null);
        }
        return arrayList;
    }

    public void f(int i16) throws IOException {
        InputStream inputStreamE = null;
        try {
            try {
                z7 z7VarA = z7.a(c(i16));
                String str = z7VarA.f199965f;
                if (str != null) {
                    String strK = e8.k(str, false, false);
                    if (!str.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                com.tencent.mm.vfs.z2 z2VarO = a3.f199467a.o(z7VarA, null);
                if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
                    inputStreamE = w6.E(z7VarA, a3.f199467a.o(z7VarA, z2VarO));
                    InputStreamReader inputStreamReader = new InputStreamReader(inputStreamE, ProtocolPackage.ServerEncoding);
                    BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                    StringBuffer stringBuffer = new StringBuffer();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        } else {
                            stringBuffer.append(line);
                        }
                    }
                    g(i16, stringBuffer.toString());
                    inputStreamReader.close();
                    bufferedReader.close();
                }
                if (inputStreamE != null) {
                    try {
                        inputStreamE.close();
                    } catch (IOException e16) {
                        boolean z16 = x8.f182599a;
                        m2.e("MicroMsg.ConfigListDecoder", "exception:%s", c4.c(e16));
                    }
                }
            } catch (Throwable th6) {
                if (inputStreamE != null) {
                    try {
                        inputStreamE.close();
                    } catch (IOException e17) {
                        boolean z17 = x8.f182599a;
                        m2.e("MicroMsg.ConfigListDecoder", "exception:%s", c4.c(e17));
                    }
                }
                throw th6;
            }
        } catch (Exception e18) {
            boolean z18 = x8.f182599a;
            m2.e("MicroMsg.ConfigListDecoder", "exception:%s", c4.c(e18));
            if (inputStreamE != null) {
                try {
                    inputStreamE.close();
                } catch (IOException e19) {
                    m2.e("MicroMsg.ConfigListDecoder", "exception:%s", c4.c(e19));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:184:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x007c A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(int r21, java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 860
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ho.e.g(int, java.lang.String):void");
    }

    public final void h(int i16) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.f263470d);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((q4) ((d) it.next())).getClass();
            if (i16 == 1) {
                synchronized (com.tencent.mm.plugin.webview.ui.tools.r4.f176652a) {
                    com.tencent.mm.plugin.webview.ui.tools.r4.f176656e.clear();
                }
            }
        }
        m2.j("MicroMsg.ConfigListDecoder", "notifyConfigFileUpdate configID=%s ", Integer.valueOf(i16));
        ((ArrayList) this.f263469c).clear();
        ((ArrayList) this.f263469c).addAll(a());
    }

    public int i() {
        try {
            return x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("VoiceVOIPSwitch"), 0);
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("MicroMsg.ConfigListDecoder", "exception:%s", c4.c(e16));
            return 0;
        }
    }
}
