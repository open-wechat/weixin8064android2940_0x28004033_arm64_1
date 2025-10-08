package vi0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class r0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f382079d;

    public r0(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r0(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new r0((Continuation) obj2).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        ?? r122;
        Object objU9;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f382079d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            bv4.m mVarC = bv4.n0.c(rw.u.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            rw.w wVarE5 = rw.u.e5((rw.u) mVarC, null, 1, null);
            String str = t0.f382091h;
            String str2 = t0.f382092i;
            this.f382079d = 1;
            r122 = 1;
            objU9 = rw.w.u9(wVarE5, str, true, str2, 0, 0, null, null, this, 120, null);
            if (objU9 == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objU9 = obj;
            r122 = 1;
        }
        oh5.o oVar = (oh5.o) objU9;
        boolean zBooleanValue = ((Boolean) oVar.f319915d).booleanValue();
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (zBooleanValue) {
            StringBuilder sb6 = new StringBuilder("#checkAndMakeToReady unzip dir=");
            Object obj2 = oVar.f319917f;
            sb6.append((String) obj2);
            m2.j("LiveCore.LiveFilterUtil", sb6.toString(), null);
            String str3 = ((String) obj2) + "/manifest.json";
            if (!w6.k(str3)) {
                m2.e("LiveCore.LiveFilterUtil", "#checkAndMakeToReady manifestFile not exist", null);
                try {
                    StringBuilder sb7 = new StringBuilder();
                    Iterable iterableT = w6.t((String) obj2, false);
                    if (iterableT != null) {
                        Iterator it = iterableT.iterator();
                        while (it.hasNext()) {
                            sb7.append(((x1) it.next()).f199918b);
                            sb7.append(",");
                        }
                    }
                    ah0.z.a(np2.b.f313277b, "vfs_clear_health_in_filter", false, null, null, false, false, new l0(sb7), 60, null);
                } catch (Exception e16) {
                    m2.e("LiveCore.LiveFilterUtil", e16.toString(), null);
                }
                w6.f((String) obj2);
                return f0Var;
            }
            ah0.z.a(np2.b.f313277b, "vfs_clear_health_in_filter", false, null, null, false, false, m0.f382061d, 60, null);
            String str4 = ((String) obj2) + "/contents.json";
            if (!w6.k(str4)) {
                m2.e("LiveCore.LiveFilterUtil", "#checkAndMakeToReady contentsFile not exist", null);
                return f0Var;
            }
            try {
                String strN = w6.N(str3);
                if (((strN == null || strN.length() == 0) ? r122 : false) == true) {
                    return f0Var;
                }
                m2.j("LiveCore.LiveFilterUtil", "#checkAndMakeToReady manifestFileText=" + strN, null);
                JSONArray jSONArray = new JSONObject(strN).getJSONArray("files");
                kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
                c0Var.f292771d = r122;
                kotlin.jvm.internal.o.d(jSONArray);
                ys4.c.d(jSONArray, new n0(oVar, c0Var));
                if (!c0Var.f292771d) {
                    m2.e("LiveCore.LiveFilterUtil", "#checkAndMakeToReady something wrong. rm dir " + ((String) obj2), null);
                    w6.f((String) obj2);
                    return f0Var;
                }
                String strN2 = w6.N(str4);
                if ((strN2 == null || strN2.length() == 0) ? r122 : false) {
                    return f0Var;
                }
                m2.j("LiveCore.LiveFilterUtil", "#checkAndMakeToReady contentsFileText=" + strN2, null);
                JSONObject jSONObject = new JSONObject(strN2);
                t0 t0Var = t0.f382084a;
                String strOptString = jSONObject.optString("defaultItem");
                kotlin.jvm.internal.o.f(strOptString, "optString(...)");
                t0.f382089f = strOptString;
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
                if (jSONArrayOptJSONArray != null) {
                    ys4.c.d(jSONArrayOptJSONArray, new o0(oVar));
                }
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("badges");
                if (jSONArrayOptJSONArray2 != null) {
                    ys4.c.d(jSONArrayOptJSONArray2, new p0(arrayList));
                }
                d.f381963a.a(b.f381952g, arrayList, t0.f382091h);
            } catch (Exception e17) {
                ((ArrayList) t0.f382090g).clear();
                m2.j("LiveCore.LiveFilterUtil", e17.getMessage(), null);
            }
        }
        List list = t0.f382090g;
        if (((list.isEmpty() ? 1 : 0) ^ r122) != 0) {
            ArrayList arrayList2 = (ArrayList) list;
            if (arrayList2.size() > r122) {
                ph5.g0.t(arrayList2, new q0());
            }
            t0 t0Var2 = t0.f382084a;
            t0.f382088e = r122;
        }
        return f0Var;
    }
}
