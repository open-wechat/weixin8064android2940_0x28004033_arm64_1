package r11;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.task.c1;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;
import com.tencent.mm.plugin.appbrand.ui.g8;
import com.tencent.mm.plugin.appbrand.w0;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.plugin.appbrand.xb;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes8.dex */
public class g0 extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h0 f341410a;

    public g0(h0 h0Var) {
        this.f341410a = h0Var;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String stringExtra;
        if (intent == null || !"android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(intent.getAction()) || (stringExtra = intent.getStringExtra(TPReportKeys.PlayerStep.PLAYER_REASON)) == null) {
            return;
        }
        m2.j("MicroMsg.BaseAppBrandUIHomePressReceiver", "[home_pressed] action: %s, reason: %s", intent.getAction(), stringExtra);
        boolean zEquals = stringExtra.equals("homekey");
        c1 c1Var = c1.f83801a;
        if (!zEquals) {
            if (stringExtra.equals("recentapps") || stringExtra.equals("assist")) {
                g8 g8Var = (g8) this.f341410a;
                if (g8Var.f84507b.f84538d.isPaused()) {
                    return;
                }
                c1Var.a(g8Var.f84507b.f84538d, "onRecentAppsPressed");
                AppBrandRuntime activeRuntime = g8Var.f84507b.f84538d.mRuntimeContainer.getActiveRuntime();
                if (activeRuntime == null) {
                    return;
                }
                x0.g(activeRuntime.f70470m, w0.RECENT_APPS_PRESSED);
                return;
            }
            return;
        }
        g8 g8Var2 = (g8) this.f341410a;
        if (g8Var2.f84507b.f84538d.isPaused()) {
            return;
        }
        c1Var.a(g8Var2.f84507b.f84538d, "onHomePressed");
        AppBrandUI appBrandUI = g8Var2.f84507b.f84538d;
        appBrandUI.D = true;
        AppBrandRuntime activeRuntime2 = appBrandUI.mRuntimeContainer.getActiveRuntime();
        if (activeRuntime2 == null) {
            return;
        }
        xb xbVar = activeRuntime2.f70464e;
        if (xbVar != null && xbVar.getActiveRuntime() == activeRuntime2) {
            activeRuntime2.K();
        }
        x0.g(activeRuntime2.f70470m, w0.HOME_PRESSED);
    }
}
