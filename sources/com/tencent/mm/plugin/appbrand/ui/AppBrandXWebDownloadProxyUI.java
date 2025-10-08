package com.tencent.mm.plugin.appbrand.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.WindowManager;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.HashMap;
import org.xwalk.core.XWalkEnvironment;

@tw4.a(7)
/* loaded from: classes6.dex */
public final class AppBrandXWebDownloadProxyUI extends MMActivity {

    /* renamed from: i */
    public static boolean f84259i;

    /* renamed from: e */
    public eg5.c f84260e = null;

    /* renamed from: f */
    public com.tencent.mm.ui.widget.dialog.r3 f84261f;

    /* renamed from: g */
    public Handler f84262g;

    /* renamed from: h */
    public Runnable f84263h;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XWeb.MM.AppBrandXWebDownloadProxyUI", "onCreate", null);
        com.tencent.mm.ui.n9.e(getWindow());
        ((nc0.a0) ((mc0.e) bv4.n0.c(mc0.e.class))).getClass();
        com.tencent.mm.xwebutil.x0.c();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XWeb.MM.AppBrandXWebDownloadProxyUI", "onCreate, kill tools", null);
        ((nc0.d0) ((oc0.u) bv4.n0.c(oc0.u.class))).getClass();
        com.tencent.mm.xwebutil.r0.b("com.tencent.mm.intent.ACTION_KILL_TOOLS_PROCESS");
        boolean zL = com.tencent.xweb.z2.l();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XWeb.MM.AppBrandXWebDownloadProxyUI", "onCreate, current status downloading:%b", Boolean.valueOf(zL));
        if (!zL) {
            com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(getContext(), null, null, true, true, null);
            this.f84261f = r3VarP;
            r3VarP.setOnCancelListener(new yb(this));
            if (this.f84260e == null) {
                this.f84260e = new ec(this, null);
            }
            com.tencent.xweb.a3.f204198c = this.f84260e;
            gg5.w3.f("XWebUpdater", "checkNeedDownload, start check runtime update");
            HashMap map = new HashMap();
            map.put("UpdaterCheckType", "2");
            ((eg5.h0) eg5.m0.f221258a).e(XWalkEnvironment.f321769c, map);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XWeb.MM.AppBrandXWebDownloadProxyUI", "onCreate, is foreground downloading", null);
        if (f84259i) {
            setResult(0, new Intent());
            finish();
            return;
        }
        if (this.f84260e == null) {
            this.f84260e = new ec(this, null);
        }
        com.tencent.xweb.a3.f204198c = this.f84260e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XWeb.MM.AppBrandXWebDownloadProxyUI", "onCreate, xweb is downloading, ignore duplicated request", null);
        com.tencent.mm.ui.widget.dialog.r3 r3VarP2 = tw4.e1.P(getContext(), getContext().getString(R.string.yv), getContext().getString(R.string.se), true, true, null);
        this.f84261f = r3VarP2;
        if (r3VarP2.getWindow() != null) {
            WindowManager.LayoutParams attributes = this.f84261f.getWindow().getAttributes();
            attributes.dimAmount = 0.0f;
            this.f84261f.getWindow().setAttributes(attributes);
        }
        this.f84261f.setOnCancelListener(new wb(this));
        Handler handler = new Handler();
        this.f84262g = handler;
        xb xbVar = new xb(this);
        this.f84263h = xbVar;
        handler.postDelayed(xbVar, 20000L);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        Runnable runnable;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.XWeb.MM.AppBrandXWebDownloadProxyUI", "onDestroy", null);
        this.f84260e = null;
        com.tencent.xweb.a3.f204198c = null;
        Handler handler = this.f84262g;
        if (handler != null && (runnable = this.f84263h) != null) {
            handler.removeCallbacks(runnable);
        }
        super.onDestroy();
    }
}
