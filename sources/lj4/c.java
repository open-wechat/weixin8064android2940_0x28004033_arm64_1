package lj4;

import android.content.Intent;
import android.view.View;
import android.view.Window;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.webview.luggage.ipc.GaussianBlurProxyUI;
import h21.a2;
import h21.c2;
import h21.e2;
import h21.f2;
import j11.w0;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ GaussianBlurProxyUI f298400d;

    public c(GaussianBlurProxyUI gaussianBlurProxyUI) {
        this.f298400d = gaussianBlurProxyUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View decorView;
        int i16 = GaussianBlurProxyUI.f172197e;
        GaussianBlurProxyUI gaussianBlurProxyUI = this.f298400d;
        boolean z16 = false;
        boolean booleanExtra = gaussianBlurProxyUI.getIntent().getBooleanExtra("key_gaussian_ui_fullscreen", false);
        e2 e2Var = e2.f258156e;
        c2 c2Var = c2.f258131d;
        if ("dragBar".equals(gaussianBlurProxyUI.getIntent().getStringExtra("key_gaussian_ui_style"))) {
            e2Var = e2.f258155d;
            c2Var = c2.f258132e;
            z16 = true;
        }
        e2 e2Var2 = e2Var;
        c2 c2Var2 = c2Var;
        boolean z17 = z16;
        w0 w0Var = new w0();
        w0Var.f275952b = gaussianBlurProxyUI.getIntent().getStringExtra("key_gaussian_ui_appid");
        w0Var.f275950a = gaussianBlurProxyUI.getIntent().getStringExtra("key_gaussian_ui_username");
        w0Var.f275960f = gaussianBlurProxyUI.getIntent().getStringExtra("key_gaussian_ui_path");
        w0Var.f275967k = gaussianBlurProxyUI.getIntent().getIntExtra("key_gaussian_ui_scene", x31.b.CTRL_INDEX);
        Intent intent = gaussianBlurProxyUI.getIntent();
        Window window = gaussianBlurProxyUI.getWindow();
        w0Var.G = new HalfScreenConfig(true, intent.getIntExtra("key_gaussian_ui_height", (((window == null || (decorView = window.getDecorView()) == null) ? gaussianBlurProxyUI.getResources().getDisplayMetrics().heightPixels : decorView.getHeight()) * 3) / 4), null, true, new HalfScreenConfig.BackgroundShapeConfig(gaussianBlurProxyUI.getContext().getResources().getDimension(R.dimen.c9), true, true, false, false), false, null, a2.f258101e, booleanExtra, true, null, f2.f258169d, false, false, null, false, 0, null, 0, 0, 0, false, false, false, e2Var2, false, null, 0, z17, null, false, 0, false, false, booleanExtra, booleanExtra, c2Var2, null, null, false, null, null, false, -287345564, 2019, null);
        w0Var.K = new b(new WeakReference(gaussianBlurProxyUI));
        ((oc) ((b5) n0.c(b5.class))).Ia(gaussianBlurProxyUI.getContext(), w0Var);
    }
}
