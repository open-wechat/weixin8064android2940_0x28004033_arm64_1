package kk4;

import com.tencent.mm.plugin.webview.ui.tools.game.GameWebViewUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lk4.l f291061d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GameWebViewUI f291062e;

    public j0(GameWebViewUI gameWebViewUI, lk4.l lVar) {
        this.f291062e = gameWebViewUI;
        this.f291061d = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        GameWebViewUI gameWebViewUI = this.f291062e;
        if (gameWebViewUI.isFinishing() || gameWebViewUI.W1) {
            m2.j("MicroMsg.Wepkg.GameWebViewUI", "tryShow bottom sheet failed, the activity has been destroyed.", null);
        } else {
            this.f291061d.c();
        }
    }
}
