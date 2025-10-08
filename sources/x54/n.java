package x54;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import e64.o0;
import e64.o1;
import ja0.i0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.r;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ph5.n0;
import r44.f0;
import t54.d0;
import t54.e0;
import zk5.k0;

/* loaded from: classes10.dex */
public final class n extends qb3.a {

    /* renamed from: i */
    public static final m f420897i = new m(null);

    /* renamed from: d */
    public final Context f420898d;

    /* renamed from: e */
    public final int f420899e;

    /* renamed from: f */
    public final long f420900f;

    /* renamed from: g */
    public final int f420901g;

    /* renamed from: h */
    public final boolean f420902h;

    public n(Context context, String str, int i16, long j16, int i17, boolean z16) {
        o.g(context, "context");
        this.f420898d = context;
        this.f420899e = i16;
        this.f420900f = j16;
        this.f420901g = i17;
        this.f420902h = z16;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v5 */
    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) throws JSONException {
        Object obj;
        int i16;
        k0 k0Var;
        Iterator it;
        Object obj2;
        String strA;
        Iterator it5;
        int iIntValue;
        String strReplaceAll;
        o.g(scope, "scope");
        o.g(request, "request");
        qb3.d dVar = new qb3.d(request);
        k0 k0Var2 = new k0();
        List listA = f420897i.a(this.f420898d);
        Iterator it6 = listA.iterator();
        while (it6.hasNext()) {
            dVar.f335204c.add((c64.g) it6.next());
        }
        k0Var2.g(dVar);
        StringBuilder sb6 = new StringBuilder();
        Iterator it7 = listA.iterator();
        ?? r56 = 0;
        int i17 = 0;
        while (true) {
            obj = null;
            i16 = 1;
            if (!it7.hasNext()) {
                break;
            }
            int i18 = i17 + 1;
            c75.c cVar = (c75.c) it7.next();
            if (cVar instanceof c64.c) {
                if (i17 != 0) {
                    sb6.append(";");
                }
                c64.c cVar2 = (c64.c) cVar;
                if (cVar2.f19818d.f341982b.size() > 0) {
                    r44.e eVar = cVar2.f19818d;
                    b64.f fVar = (b64.f) eVar.f341982b.get(0);
                    if (fVar.field_IconID.equals("userdefine")) {
                        strReplaceAll = i0.x(fVar, false, 1, null).f219268i;
                        if (strReplaceAll != null && strReplaceAll.length() != 0) {
                            i16 = 0;
                        }
                        if (i16 == 0) {
                            o.d(strReplaceAll);
                            Pattern patternCompile = Pattern.compile("[#;]");
                            o.f(patternCompile, "compile(...)");
                            strReplaceAll = patternCompile.matcher(strReplaceAll).replaceAll(" ");
                            o.f(strReplaceAll, "replaceAll(...)");
                        }
                    } else {
                        strReplaceAll = fVar.field_IconID;
                    }
                    sb6.append(strReplaceAll);
                    sb6.append("#");
                    sb6.append(eVar.f341982b.size());
                }
            }
            i17 = i18;
        }
        String string = sb6.toString();
        o.f(string, "toString(...)");
        JSONArray jSONArray = new JSONArray();
        Iterator it8 = listA.iterator();
        String str = "";
        while (it8.hasNext()) {
            c64.g gVar = (c64.g) it8.next();
            if (gVar instanceof c64.c) {
                c64.c cVar3 = (c64.c) gVar;
                o0 o0VarX = i0.x((i0) cVar3.f19818d.f341982b.get(r56), r56, i16, obj);
                b64.f fVarM = f0.f341985a.M(tf1.a.a());
                if (!o.b(b64.c.b((b64.f) cVar3.f19818d.f341982b.get(r56)), fVarM != null ? b64.c.b(fVarM) : null)) {
                    HashMap map = new HashMap();
                    r44.e eVar2 = cVar3.f19818d;
                    Iterator it9 = eVar2.f341982b.iterator();
                    while (it9.hasNext()) {
                        Iterator it10 = it8;
                        String str2 = ((b64.f) it9.next()).field_IconID;
                        if (map.containsKey(str2)) {
                            Integer num = (Integer) map.get(str2);
                            o.d(str2);
                            if (num != null) {
                                iIntValue = num.intValue() + 1;
                                it5 = it9;
                            } else {
                                it5 = it9;
                                iIntValue = 1;
                            }
                            map.put(str2, Integer.valueOf(iIntValue));
                        } else {
                            it5 = it9;
                            o.d(str2);
                            map.put(str2, 1);
                        }
                        it8 = it10;
                        it9 = it5;
                    }
                    it = it8;
                    HashSet hashSet = new HashSet();
                    Iterator it11 = map.entrySet().iterator();
                    int iIntValue2 = 0;
                    while (it11.hasNext()) {
                        Map.Entry entry = (Map.Entry) it11.next();
                        Iterator it12 = it11;
                        if (((Number) entry.getValue()).intValue() >= iIntValue2) {
                            iIntValue2 = ((Number) entry.getValue()).intValue();
                            hashSet.add(entry.getKey());
                        }
                        it11 = it12;
                    }
                    if (hashSet.size() != 1) {
                        Iterator it13 = eVar2.f341982b.iterator();
                        while (true) {
                            if (!it13.hasNext()) {
                                strA = b64.c.a((b64.f) eVar2.f341982b.get(0));
                                break;
                            }
                            b64.f fVar2 = (b64.f) it13.next();
                            Iterator it14 = it13;
                            if (hashSet.contains(fVar2.field_IconID)) {
                                strA = fVar2.field_IconID;
                                break;
                            }
                            it13 = it14;
                        }
                    } else {
                        Iterator it15 = hashSet.iterator();
                        o.f(it15, "iterator(...)");
                        strA = it15.hasNext() ? (String) it15.next() : b64.c.a((b64.f) eVar2.f341982b.get(0));
                    }
                } else {
                    strA = fVarM.field_IconID;
                    it = it8;
                }
                JSONObject jSONObject = new JSONObject();
                oy0.e eVar3 = oy0.f.f323081a;
                k0Var = k0Var2;
                eVar3.d(jSONObject, "iconid", strA, false);
                o1 o1VarJ = p64.i.a().j(strA);
                eVar3.d(jSONObject, "icontype", Integer.valueOf(o1VarJ != null ? o1VarJ.f219281g : 0), false);
                eVar3.d(jSONObject, "uv", Integer.valueOf(cVar3.f19818d.f341982b.size()), false);
                eVar3.d(jSONObject, "customtitle", p64.i.a().m(o0VarX), false);
                jSONArray.put(jSONObject);
            } else {
                k0Var = k0Var2;
                it = it8;
            }
            if (gVar instanceof c64.f) {
                d0 d0Var = e0.f361620c;
                ArrayList iconDataList = ((c64.f) gVar).f19819d;
                o.g(iconDataList, "iconDataList");
                m2.j("MicroMsg.TopicSelfItemHelper", "dealMyStatusListJson >> " + iconDataList.size(), null);
                if (iconDataList.size() == 1) {
                    e0.f361624g = "";
                } else {
                    try {
                        JSONArray jSONArray2 = new JSONArray();
                        int size = iconDataList.size();
                        int i19 = 1;
                        while (i19 < size) {
                            Object obj3 = iconDataList.get(i19);
                            o.f(obj3, "get(...)");
                            i64.a aVar = (i64.a) obj3;
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("icon_pos", i19 - 1);
                            jSONObject2.put("icon_id", n0.V(aVar.f267378c));
                            jSONObject2.put("icon_type", aVar.f267380e);
                            jSONObject2.put("days_before", aVar.f267377b);
                            jSONObject2.put("icon_cnt", aVar.f267378c.size());
                            jSONArray2.put(jSONObject2);
                            i19++;
                            iconDataList = iconDataList;
                        }
                        e0.f361624g = jSONArray2.toString();
                    } catch (JSONException unused) {
                        obj2 = null;
                        m2.e("MicroMsg.TopicSelfItemHelper", "dealMyStatusListJson >> error", null);
                        e0.f361624g = "";
                    }
                }
                obj2 = null;
                String str3 = e0.f361624g;
                str = str3 == null ? "" : str3;
            } else {
                obj2 = null;
            }
            obj = obj2;
            it8 = it;
            k0Var2 = k0Var;
            r56 = 0;
            i16 = 1;
        }
        k0 k0Var3 = k0Var2;
        String strA2 = f64.b.f226103a.a(this.f420900f, this.f420901g, this.f420902h);
        f64.o oVar = f64.o.f226133a;
        int i26 = this.f420899e;
        long j16 = this.f420900f;
        String string2 = jSONArray.toString();
        o.f(string2, "toString(...)");
        Pattern patternCompile2 = Pattern.compile(",");
        o.f(patternCompile2, "compile(...)");
        String strReplaceAll2 = patternCompile2.matcher(string2).replaceAll(";");
        o.f(strReplaceAll2, "replaceAll(...)");
        f64.o.h(oVar, 1L, null, 0, null, string, null, i26, 0L, j16, null, null, strReplaceAll2, strA2, str, 1710, null);
        return new r(k0Var3);
    }
}
