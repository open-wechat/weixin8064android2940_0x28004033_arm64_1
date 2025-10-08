package kk4;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.webview.ui.tools.game.GameWebViewUI;

/* loaded from: classes6.dex */
public class f0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f291047d;

    /* renamed from: e */
    public final /* synthetic */ g0 f291048e;

    public f0(g0 g0Var, boolean z16) {
        this.f291048e = g0Var;
        this.f291047d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        ViewGroup viewGroup;
        GameWebViewUI gameWebViewUI = this.f291048e.f291051b;
        if (gameWebViewUI.D3) {
            gameWebViewUI.D3 = false;
            synchronized (gameWebViewUI.E3) {
                FrameLayout frameLayout = gameWebViewUI.f173813z;
                if (frameLayout != null && (viewGroup = gameWebViewUI.C3) != null) {
                    frameLayout.removeView(viewGroup);
                }
            }
            if (this.f291047d) {
                this.f291048e.f291051b.f173760g.stopLoading();
                g0 g0Var = this.f291048e;
                ((cm4.x) g0Var.f291051b.f174724s3).e(g0Var.f291050a, !r2.f174730y3, false);
                g0 g0Var2 = this.f291048e;
                g0Var2.f291051b.b8(g0Var2.f291050a, null, false);
            }
        }
    }
}
