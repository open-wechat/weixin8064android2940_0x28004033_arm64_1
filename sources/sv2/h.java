package sv2;

import com.tencent.mm.plugin.game.media.background.GameFakeVideoUI;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.tools.i3;

/* loaded from: classes13.dex */
public class h implements i3 {

    /* renamed from: a */
    public final /* synthetic */ GameFakeVideoUI f359360a;

    public h(GameFakeVideoUI gameFakeVideoUI) {
        this.f359360a = gameFakeVideoUI;
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void a() {
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationEnd() {
        new q3().post(new g(this));
    }

    @Override // com.tencent.mm.ui.tools.i3
    public void onAnimationStart() {
    }
}
