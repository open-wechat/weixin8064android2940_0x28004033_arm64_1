package eu4;

import ah0.v;
import com.tencent.mm.app.z;
import com.tencent.mm.autogen.mmdata.rpt.SystemServiceHookStatusStruct;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.o;
import oh5.l;
import oh5.n;
import org.json.JSONObject;
import ph5.c1;
import wk5.i0;
import yt4.e1;
import yt4.g0;
import yt4.h0;
import yt4.n0;
import zt4.i;

/* loaded from: classes8.dex */
public final class g {

    /* renamed from: a */
    public static final g f224072a = new g();

    /* renamed from: b */
    public static final String f224073b;

    /* renamed from: c */
    public static final CopyOnWriteArrayList f224074c;

    /* renamed from: d */
    public static final HashMap f224075d;

    /* renamed from: e */
    public static final ArrayList f224076e;

    /* renamed from: f */
    public static final long f224077f;

    /* renamed from: g */
    public static final oh5.g f224078g;

    static {
        new HashMap();
        f224073b = "MicroMsg.SensitiveReporter";
        f224074c = new CopyOnWriteArrayList();
        f224075d = new HashMap();
        f224076e = new ArrayList();
        f224077f = 2000L;
        f224078g = oh5.h.a(b.f224062d);
    }

    public static final void a(g gVar, SystemServiceHookStatusStruct systemServiceHookStatusStruct) {
        gVar.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = f224074c;
        synchronized (copyOnWriteArrayList) {
            copyOnWriteArrayList.add(systemServiceHookStatusStruct);
        }
        ((q3) ((n) f224078g).getValue()).sendEmptyMessage(1);
    }

    public final void b(String methodName, String throwAbleStr) {
        o.g(methodName, "methodName");
        o.g(throwAbleStr, "throwAbleStr");
        v.L(f224073b, false, new e(throwAbleStr, methodName), 2, null);
    }

    public final void c(h0 permission, g0 g0Var, String str) {
        String str2 = f224073b;
        String str3 = "";
        o.g(permission, "permission");
        try {
            m2.j(str2, "[reportUnControlSwitch] enter", null);
            String str4 = g0Var != null ? g0Var.f439616d : null;
            if (str4 == null) {
                str4 = "null";
            }
            int i16 = g0Var != null ? g0Var.f439617e : -1;
            ((e1) ((n0) bv4.n0.c(n0.class))).getClass();
            List list = (List) i.f447428e.get(permission.f439632d);
            boolean z16 = !(list != null && list.contains(str4));
            m2.j(str2, "[reportUnControlSwitch] permission:" + permission + ", business:" + g0Var + ", isUnControl:" + z16 + ", process:" + z.f51272c, null);
            if (z16) {
                String string = r4.G().getString("webview_url_prefs_url", "");
                i40.g0 g0Var2 = (i40.g0) bv4.n0.c(i40.g0.class);
                String strE0 = g0Var2 != null ? ph5.n0.e0(((com.tencent.mm.feature.lite.i) g0Var2).Jb(), "|", null, null, 0, null, null, 62, null) : "";
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("currentUrl", string);
                jSONObject.put("liteAppIdStr", strE0);
                if (str != null) {
                    str3 = str;
                }
                jSONObject.put("appBrandId", str3);
                jSONObject.put("activityDump", fh0.a.a());
                jSONObject.put("callerStack", c4.b(true));
                String string2 = jSONObject.toString();
                o.f(string2, "toString(...)");
                m2.j(str2, "[reportUnControlSwitch] json = ".concat(i0.r(string2, ",", ";", false)), null);
                lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                String string3 = jSONObject.toString();
                o.f(string3, "toString(...)");
                ((kq1.a) vVar).lc("request_sys_permission", c1.j(new l("business_id", i0.r(string3, ",", ";", false)), new l("sys_permission_id", String.valueOf(permission.f439633e)), new l("business_scene_id", String.valueOf(i16))), 33328);
            }
            m2.j(str2, "[reportUnControlSwitch] exit", null);
        } catch (Throwable th6) {
            m2.j(str2, "[reportUnControlSwitch] error:" + th6.getMessage(), null);
        }
    }
}
