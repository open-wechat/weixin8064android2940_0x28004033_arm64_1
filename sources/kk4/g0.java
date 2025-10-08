package kk4;

import com.tencent.mm.plugin.webview.ui.tools.game.GameWebViewUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes6.dex */
public class g0 extends com.tencent.mm.plugin.wepkg.event.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f291050a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GameWebViewUI f291051b;

    public g0(GameWebViewUI gameWebViewUI, String str) {
        this.f291051b = gameWebViewUI;
        this.f291050a = str;
    }

    @Override // com.tencent.mm.plugin.wepkg.event.d
    public void a(String str) {
        GameWebViewUI gameWebViewUI = this.f291051b;
        if (gameWebViewUI.D3) {
            return;
        }
        gameWebViewUI.D3 = true;
        gameWebViewUI.F2.postDelayed(new e0(this), 1000L);
    }

    @Override // com.tencent.mm.plugin.wepkg.event.d
    public void b(boolean z16) {
        int i16 = GameWebViewUI.I3;
        this.f291051b.F2.post(new f0(this, z16));
    }

    @Override // com.tencent.mm.plugin.wepkg.event.d
    public void c() {
        m2.j("MicroMsg.Wepkg.GameWebViewUI", "onReload", null);
        GameWebViewUI gameWebViewUI = this.f291051b;
        gameWebViewUI.H3 = true;
        if (gameWebViewUI.G3) {
            gameWebViewUI.G3 = false;
            gameWebViewUI.H3 = false;
            x3.i(new m0(gameWebViewUI), 100L);
        }
    }
}
