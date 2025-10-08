package s65;

import com.tencent.mm.api.IEmojiInfo;
import vj.w9;

/* loaded from: classes13.dex */
public class o implements w9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f352572a;

    public o(h hVar) {
        this.f352572a = hVar;
    }

    @Override // vj.w9
    public void a(IEmojiInfo iEmojiInfo) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BaseDrawingView", "[onSelectedEmoji] emojiInfo:%s", iEmojiInfo);
        ((qq4.n) this.f352572a.getPresenter()).q(iEmojiInfo);
        onHide();
    }

    @Override // vj.w9
    public void onHide() {
        h hVar = this.f352572a;
        hVar.setActionBarVisible(true);
        hVar.c(true);
        hVar.setFooterVisible(true);
    }
}
