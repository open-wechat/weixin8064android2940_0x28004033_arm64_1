package kk4;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.ui.tools.game.GameWebViewUI;

/* loaded from: classes6.dex */
public class e0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g0 f291045d;

    public e0(g0 g0Var) {
        this.f291045d = g0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        GameWebViewUI gameWebViewUI = this.f291045d.f291051b;
        if (gameWebViewUI.D3) {
            synchronized (gameWebViewUI.E3) {
                if (gameWebViewUI.f173813z != null && gameWebViewUI.D3) {
                    FrameLayout frameLayout = new FrameLayout(gameWebViewUI);
                    gameWebViewUI.C3 = frameLayout;
                    frameLayout.setClickable(true);
                    gameWebViewUI.f173813z.addView(gameWebViewUI.C3, new FrameLayout.LayoutParams(-1, -1));
                    gameWebViewUI.C3.addView(LayoutInflater.from(gameWebViewUI).inflate(R.layout.bsh, (ViewGroup) gameWebViewUI.f173813z, false), new FrameLayout.LayoutParams(-2, -2, 17));
                }
            }
        }
    }
}
