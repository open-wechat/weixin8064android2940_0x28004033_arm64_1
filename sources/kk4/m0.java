package kk4;

import com.tencent.mm.plugin.webview.ui.tools.game.GameWebViewUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameWebViewUI f291073d;

    public m0(GameWebViewUI gameWebViewUI) {
        this.f291073d = gameWebViewUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = GameWebViewUI.I3;
        GameWebViewUI gameWebViewUI = this.f291073d;
        if (gameWebViewUI.f173760g != null) {
            m2.j("MicroMsg.Wepkg.GameWebViewUI", "home page, reload url:%s from net", gameWebViewUI.T1);
            gameWebViewUI.f173760g.stopLoading();
            gameWebViewUI.f173760g.loadUrl(gameWebViewUI.T1);
        }
    }
}
