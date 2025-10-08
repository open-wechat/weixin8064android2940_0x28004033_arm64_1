package u15;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.matrix.ManualDumpActivity;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import wk5.i0;
import wk5.n0;

/* loaded from: classes11.dex */
public final class o extends d {

    /* renamed from: d, reason: collision with root package name */
    public static final o f368986d = new o();

    /* renamed from: e, reason: collision with root package name */
    public static final r4 f368987e;

    /* renamed from: f, reason: collision with root package name */
    public static final oh5.g f368988f;

    /* renamed from: g, reason: collision with root package name */
    public static final oh5.g f368989g;

    /* renamed from: h, reason: collision with root package name */
    public static final q[] f368990h;

    static {
        r4 r4VarH = r4.H("MatrixResPluginManualDump");
        f368987e = r4VarH;
        f368988f = oh5.h.a(n.f368985d);
        String strS = r4VarH.s("build_rev");
        if (!kotlin.jvm.internal.o.b(z.f182620e, strS)) {
            m2.j("MicroMsg.MatrixResPluginManualDu", "revision changed: " + strS + " -> " + z.f182620e, null);
            r4VarH.A("build_rev", z.f182620e);
            m2.j("MicroMsg.MatrixResPluginManualDu", "reset", null);
            r4VarH.d();
        }
        f368989g = oh5.h.a(m.f368984d);
        f368990h = new q[]{r.b("MiuiDecorCaptionView"), r.b("InputMethodManager"), r.b("mCastProjectionCallbacks"), r.b("OppoGestureAreaDetection"), r.b("com.huawei.android.hwaps.EventAnalyzed"), r.b("android.view.WindowManagerGlobal"), r.b("android.view.accessibility.AccessibilityManager"), r.b("com.android.internal.widget.FtMainPanelLayout"), r.b("Longshot"), r.b("com.huawei.imax.intercept.cfg.WebViewDumperCfg"), r.b("com.huawei.contentsensor.agent.ContentSensorManager"), r.b("com.huawei.imax.intercept.dumper.WeChatDumper"), r.b("com.huawei.imax.intercept.ContentInterceptor"), r.b("MiuiPhoneWindow"), r.b("com.huawei.uifirst.smartslide.HighFreqSmartSlideModel"), r.b("com.mediatek.boostfwk.identify.scroll.ScrollIdentify"), r.b("com.tencent.xweb.xwalk.plugin.XWalkReaderBasePlugin"), r.b("ActivityClientRecord"), r.b("Oplus"), r.b("HwViewRootImpl$ViewGestureListener"), r.b("ViewPostImeInputStage"), r.b("DisplayManagerGlobal")};
    }

    @Override // u15.d
    public String c() {
        return ManualDumpActivity.class.getName();
    }

    public final void d(String activityName, String refKey, String hprofPath, String refChain) throws ClassNotFoundException {
        Object[] objArr;
        boolean z16;
        Notification.Builder builder;
        String str;
        kotlin.jvm.internal.o.g(activityName, "activityName");
        kotlin.jvm.internal.o.g(refKey, "refKey");
        kotlin.jvm.internal.o.g(hprofPath, "hprofPath");
        kotlin.jvm.internal.o.g(refChain, "refChain");
        if (TextUtils.isEmpty(refChain)) {
            m2.e("MicroMsg.MatrixResPluginManualDu", "refChain is empty", null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        q[] qVarArr = f368990h;
        int length = qVarArr.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                break;
            }
            q qVar = qVarArr[i16];
            q[] qVarArr2 = qVarArr;
            if (System.currentTimeMillis() < qVar.f368994b) {
                arrayList.add(qVar);
            }
            i16++;
            qVarArr = qVarArr2;
        }
        if (arrayList.isEmpty()) {
            objArr = null;
            z16 = false;
        } else {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                objArr = null;
                if (n0.A(refChain, (CharSequence) ((q) it.next()).f368993a, false, 2, null)) {
                    z16 = true;
                    break;
                }
            }
            objArr = null;
            z16 = false;
        }
        if (z16) {
            m2.e("MicroMsg.MatrixResPluginManualDu", "match white list, skip show Activity", objArr);
            return;
        }
        Intent intent = new Intent();
        intent.putExtra(EnvConsts.ACTIVITY_MANAGER_SRVNAME, activityName);
        intent.putExtra("ref_key", refKey);
        intent.putExtra("leak_process", com.tencent.mm.app.z.f51272c);
        intent.putExtra("hprof_path", hprofPath);
        intent.putExtra("leak_detail", refChain);
        boolean zA = vs4.c.a();
        o oVar = f368986d;
        if (zA) {
            StringBuilder sb6 = new StringBuilder("leak activity: ");
            sb6.append(activityName);
            sb6.append("\nhprof path: ");
            sb6.append(hprofPath);
            sb6.append("\nleak reference: ");
            sb6.append(i0.r(refChain, ";", "\n", false));
            sb6.append("\n");
            oVar.getClass();
            String str2 = ((SimpleDateFormat) ((oh5.n) f368989g).getValue()).format(Calendar.getInstance().getTime());
            r6 r6Var = new r6(a3.f181960a.getExternalCacheDir(), "leak_" + activityName + '_' + str2 + ".txt");
            String strO = r6Var.o();
            String string = sb6.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            byte[] bytes = string.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            w6.T(strO, bytes, 0, bytes.length);
            m2.j("MicroMsg.MatrixResPluginManualDu", "write leak info to file " + r6Var.n(), null);
        }
        String str3 = z.f182616a;
        r4 r4Var = f368987e;
        long jP = r4Var.p(activityName, 0L);
        if (jP < 0) {
            if (System.currentTimeMillis() - (-jP) > TimeUnit.DAYS.toMillis(1L)) {
                jP = 0;
            }
        }
        StringBuilder sb7 = new StringBuilder("leaking ");
        sb7.append(activityName);
        sb7.append(" occurred ");
        long j16 = 1 + jP;
        sb7.append(j16);
        sb7.append(" times");
        m2.j("MicroMsg.MatrixResPluginManualDu", sb7.toString(), null);
        r4Var.y(activityName, j16);
        if (jP == 0) {
            oVar.b(intent);
            return;
        }
        if (jP > 0) {
            intent.putExtra("issue_tapd", true);
            oVar.b(intent);
            return;
        }
        Context context = a3.f181960a;
        intent.setClassName(context, oVar.c());
        Context context2 = a3.f181960a;
        int i17 = Build.VERSION.SDK_INT;
        PendingIntent activity = PendingIntent.getActivity(context2, 0, intent, i17 >= 31 ? 201326592 : 134217728);
        String strConcat = n0.k0(activityName, '.', activityName).concat(" \u6cc4\u6f0f\uff0c\u8bf7\u6ce8\u610f \u26a0\ufe0f");
        if (i17 >= 26) {
            kotlin.jvm.internal.o.d(context);
            if (i17 >= 26) {
                Object systemService = context.getSystemService("notification");
                kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                NotificationManager notificationManager = (NotificationManager) systemService;
                str = "com.tencent.matrix.resource.processor.ManualDumpProcessor";
                if (notificationManager.getNotificationChannel("com.tencent.matrix.resource.processor.ManualDumpProcessor") == null) {
                    vi.j.e("MicroMsg.MatrixResPluginManualDu", "create channel", new Object[0]);
                    notificationManager.createNotificationChannel(new NotificationChannel("com.tencent.matrix.resource.processor.ManualDumpProcessor", "com.tencent.matrix.resource.processor.ManualDumpProcessor", 4));
                }
            } else {
                str = null;
            }
            builder = new Notification.Builder(context, str);
        } else {
            builder = new Notification.Builder(context);
        }
        builder.setContentTitle(strConcat).setPriority(0).setStyle(new Notification.BigTextStyle().bigText("\u70b9\u51fb\u67e5\u770b\u8be6\u60c5")).setAutoCancel(true).setContentIntent(activity).setSmallIcon(R.drawable.f38651ah2).setWhen(System.currentTimeMillis());
        Notification notificationBuild = builder.build();
        kotlin.jvm.internal.o.f(notificationBuild, "build(...)");
        ((NotificationManager) ((oh5.n) f368988f).getValue()).notify(activityName.hashCode() + 272, notificationBuild);
    }
}
