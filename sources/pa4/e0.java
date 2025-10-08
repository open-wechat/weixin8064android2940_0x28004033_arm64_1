package pa4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.tmassistantsdk.downloadservice.Downloads;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONArray;
import org.json.JSONException;
import wq4.c96;

/* loaded from: classes9.dex */
public final class e0 extends com.tencent.mm.sdk.event.n {

    /* renamed from: d, reason: collision with root package name */
    public static final e0 f326186d = new e0();

    /* renamed from: e, reason: collision with root package name */
    public static String f326187e = "";

    /* renamed from: f, reason: collision with root package name */
    public static String f326188f = "";

    /* renamed from: g, reason: collision with root package name */
    public static String f326189g = "";

    /* renamed from: h, reason: collision with root package name */
    public static JSONArray f326190h = new JSONArray();

    /* renamed from: i, reason: collision with root package name */
    public static JSONArray f326191i = new JSONArray();

    /* renamed from: m, reason: collision with root package name */
    public static List f326192m = ph5.c0.i(f326190h, f326191i, new JSONArray());

    /* renamed from: n, reason: collision with root package name */
    public static c96 f326193n = new c96();

    /* renamed from: o, reason: collision with root package name */
    public static final List f326194o;

    static {
        ArrayList arrayList = new ArrayList();
        f326194o = arrayList;
        d0 d0Var = d0.f326184d;
        m2.j("MicroMsg.XUpdate.XUpdateManager", "init!", null);
        arrayList.add(new WeakReference(d0Var));
    }

    public e0() {
        super(0);
    }

    public final c96 b() {
        String string;
        boolean z16;
        c96 dialog;
        Object objM311constructorimpl;
        String strFa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_full_pkg_update_url_params, "[]", true);
        String strFa2 = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_full_pkg_update_url_params_2, "[]", true);
        String strFa3 = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_full_pkg_update_url_params_3, "[]", true);
        if (!r4.H("xupdate_repairer").getBoolean("REPAIRER_KEY_MOCK_DialogEnable", false) || (string = r4.H("xupdate_repairer").getString("REPAIRER_KEY_MOCK_Json", "")) == null) {
            string = "";
        }
        if ((string.length() > 0) && (!r4.H("xupdate_repairer").getBoolean("REPAIRER_KEY_MOCK_DialogEnable", false) || (strFa = r4.H("xupdate_repairer").getString("REPAIRER_KEY_MOCK_Json", "")) == null)) {
            strFa = "";
        }
        if (kotlin.jvm.internal.o.b(strFa, f326187e) && kotlin.jvm.internal.o.b(strFa2, f326188f) && kotlin.jvm.internal.o.b(strFa3, f326189g)) {
            z16 = false;
        } else {
            try {
                kotlin.jvm.internal.o.d(strFa);
                f326187e = strFa;
                kotlin.jvm.internal.o.d(strFa2);
                f326188f = strFa2;
                f326189g = strFa2;
                f326190h = new JSONArray(f326187e);
                f326191i = new JSONArray(f326188f);
                f326192m = ph5.c0.i(f326190h, f326191i, new JSONArray(f326189g));
                z16 = true;
            } catch (JSONException e16) {
                m2.n("MicroMsg.XUpdate.XUpdateManager", e16, "", new Object[0]);
            }
        }
        if (z16) {
            for (JSONArray jSONArray : f326192m) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    int length = jSONArray.length();
                    for (int i16 = 0; i16 < length; i16++) {
                        m2.j("MicroMsg.XUpdate.XUpdateManager", "try parse json: " + jSONArray.getJSONObject(i16), null);
                        c96 c96Var = new c96();
                        c96Var.fromJson(jSONArray.getJSONObject(i16).toString());
                        String str = c96Var.f396248h;
                        if (kotlin.jvm.internal.o.b(str != null ? wk5.n0.h0(str, new ji5.k(0, 5)) : null, wk5.n0.h0(c0.f326176a.c(), new ji5.k(0, 5)))) {
                            f326193n = c96Var;
                            break;
                        }
                    }
                    objM311constructorimpl = Result.m311constructorimpl(oh5.f0.f319900a);
                } catch (Throwable th6) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
                }
                Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
                if (thM314exceptionOrNullimpl != null) {
                    m2.n("MicroMsg.XUpdate.XUpdateManager", thM314exceptionOrNullimpl, "parse DialogInfo fail", new Object[0]);
                }
                if (Result.m318isSuccessimpl(objM311constructorimpl)) {
                    m2.j("MicroMsg.XUpdate.XUpdateManager", "parse DialogInfo success: old-" + f326193n.f396248h + " new-" + f326193n.f396247g, null);
                }
            }
            c96 c96Var2 = f326193n;
            if (c96Var2.f396261x <= 0) {
                c96Var2.f396261x = 1;
            }
            if (c96Var2.f396262y <= 0) {
                c96Var2.f396261x = Downloads.MAX_RETYR_AFTER;
            }
            if (l(c96Var2.f396247g)) {
                f326193n = new c96();
            }
            dialog = f326193n;
        } else {
            dialog = f326193n;
        }
        kotlin.jvm.internal.o.g(dialog, "dialog");
        if (r4.H("xupdate_repairer").getBoolean("REPAIRER_KEY_MOCK_DialogEnable", false)) {
            dialog.f396259v = r4.H("xupdate_repairer").getInt("REPAIRER_KEY_MOCK_IsShowRedot", 0);
            dialog.f396260w = r4.H("xupdate_repairer").getInt("REPAIRER_KEY_MOCK_IsShowDialog", 0);
            dialog.f396261x = r4.H("xupdate_repairer").getInt("REPAIRER_KEY_MOCK_ShowDialogMaxTimes", 0);
            dialog.f396262y = r4.H("xupdate_repairer").getInt("REPAIRER_KEY_MOCK_ShowDialogIntervalTime", 0);
        }
        return dialog;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0082  */
    @Override // com.tencent.mm.sdk.event.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean callback(com.tencent.mm.sdk.event.IEvent r6) {
        /*
            r5 = this;
            com.tencent.mm.autogen.events.ConfigUpdatedEvent r6 = (com.tencent.mm.autogen.events.ConfigUpdatedEvent) r6
            java.lang.String r0 = "event"
            kotlin.jvm.internal.o.g(r6, r0)
            r0 = 0
            dl.m3 r6 = r6.f51420g
            if (r6 != 0) goto Le
            goto L88
        Le:
            boolean r1 = tq4.lf.f366628i
            if (r1 != 0) goto L88
            java.lang.String r1 = r6.f213570a
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r1 != 0) goto L88
            java.lang.String r6 = r6.f213570a
            java.lang.String r1 = "configName"
            kotlin.jvm.internal.o.f(r6, r1)
            java.lang.String r1 = "clicfg_full_pkg_update_url_params"
            boolean r6 = wk5.n0.y(r6, r1, r0)
            if (r6 != 0) goto L2a
            goto L88
        L2a:
            java.lang.String r6 = "MicroMsg.XUpdate.XUpdateManager"
            java.lang.String r1 = "ConfigUpdatedEvent"
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r6, r1, r2)
            r6 = 1
            java.lang.String r1 = "X Config Callback"
            r5.n(r6, r1)
            java.lang.Class<ma4.e> r1 = ma4.e.class
            bv4.m r1 = bv4.n0.c(r1)
            ma4.e r1 = (ma4.e) r1
            la4.o r1 = (la4.o) r1
            r1.getClass()
            android.content.Context r2 = com.tencent.mm.sdk.platformtools.a3.f181960a
            java.lang.String r3 = "UpdaterConfigSharedPreferences"
            android.content.SharedPreferences r2 = r2.getSharedPreferences(r3, r0)
            java.lang.String r3 = "getSharedPreferences(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            java.lang.String r3 = "KeyXUpdateVersion"
            java.lang.String r4 = ""
            java.lang.String r2 = r2.getString(r3, r4)
            if (r2 != 0) goto L5d
            goto L5e
        L5d:
            r4 = r2
        L5e:
            int r2 = r4.length()
            if (r2 <= 0) goto L66
            r2 = r6
            goto L67
        L66:
            r2 = r0
        L67:
            if (r2 == 0) goto L88
            pa4.e0 r2 = pa4.e0.f326186d
            wq4.c96 r2 = r2.b()
            java.lang.String r2 = r2.f396247g
            if (r2 == 0) goto L7f
            int r2 = r2.length()
            if (r2 != 0) goto L7b
            r2 = r6
            goto L7c
        L7b:
            r2 = r0
        L7c:
            if (r2 != 0) goto L7f
            goto L80
        L7f:
            r6 = r0
        L80:
            if (r6 != 0) goto L88
            r1.Fa()
            r1.Ca()
        L88:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: pa4.e0.callback(com.tencent.mm.sdk.event.IEvent):boolean");
    }

    public final void f(String md52) {
        kotlin.jvm.internal.o.g(md52, "md5");
        m2.e("MicroMsg.XUpdate.XUpdateManager", "ignoreVersion: ".concat(md52), null);
        r4.H("MMKV_NAME_XUPDATE_IGNORE_NEWAPKMD5").putString(md52, md52);
        ((la4.o) ((ma4.e) n0.c(ma4.e.class))).Fa();
        ((la4.o) ((ma4.e) n0.c(ma4.e.class))).Ca();
    }

    public final boolean l(String str) {
        if (str == null || str.length() == 0) {
            return true;
        }
        return r4.H("MMKV_NAME_XUPDATE_IGNORE_NEWAPKMD5").f(str);
    }

    public final void n(boolean z16, String str) {
        m2.j("MicroMsg.XUpdate.XUpdateManager", "setNeedNotifyFlag:" + z16 + " from " + str, null);
        r4.H("MMKV_NAME_XUPDATE_COMM_KV").putBoolean("MMKV_KEY_NeedNotifyFlag", z16);
    }
}
