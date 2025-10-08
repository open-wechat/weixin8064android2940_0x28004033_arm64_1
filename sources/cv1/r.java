package cv1;

import com.tencent.mm.plugin.emojicapture.ui.EmojiVideoPlayTextureView;
import com.tencent.mm.pluginsdk.ui.tools.r3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class r implements h63.c {

    /* renamed from: a */
    public final /* synthetic */ EmojiVideoPlayTextureView f206421a;

    public r(EmojiVideoPlayTextureView emojiVideoPlayTextureView) {
        this.f206421a = emojiVideoPlayTextureView;
    }

    @Override // h63.c
    public void a(int i16, int i17, int i18) {
        EmojiVideoPlayTextureView emojiVideoPlayTextureView = this.f206421a;
        m2.j(emojiVideoPlayTextureView.f93080h, "video size changed size[%d, %d] degrees[%d]", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        emojiVideoPlayTextureView.f93086q = i16;
        emojiVideoPlayTextureView.f93085p = i17;
        emojiVideoPlayTextureView.f93082m.f206395d.u(i16, i17);
        r3 r3Var = emojiVideoPlayTextureView.f93090u;
        if (r3Var != null) {
            r3Var.R4(emojiVideoPlayTextureView.f93086q, emojiVideoPlayTextureView.f93085p);
        }
    }

    @Override // h63.c
    public void onCompletion() {
        r3 r3Var = this.f206421a.f93090u;
        if (r3Var != null) {
            r3Var.onCompletion();
        }
    }

    @Override // h63.c
    public void onError(int i16, int i17) {
        r3 r3Var = this.f206421a.f93090u;
        if (r3Var != null) {
            r3Var.onError(i16, i17);
        }
    }

    @Override // h63.c
    public void onPrepared() {
        EmojiVideoPlayTextureView emojiVideoPlayTextureView = this.f206421a;
        m2.j(emojiVideoPlayTextureView.f93080h, "onPrepared: ", null);
        emojiVideoPlayTextureView.f93087r = true;
        r3 r3Var = emojiVideoPlayTextureView.f93090u;
        if (r3Var != null) {
            r3Var.onPrepared();
        }
        emojiVideoPlayTextureView.requestLayout();
    }

    @Override // h63.c
    public void onSeekComplete() {
        int i16 = EmojiVideoPlayTextureView.f93079z;
        EmojiVideoPlayTextureView emojiVideoPlayTextureView = this.f206421a;
        emojiVideoPlayTextureView.getClass();
        if (!emojiVideoPlayTextureView.f93088s) {
            String str = emojiVideoPlayTextureView.f93080h;
            emojiVideoPlayTextureView.f93088s = true;
            return;
        }
        String str2 = emojiVideoPlayTextureView.f93080h;
        h63.j jVar = emojiVideoPlayTextureView.f93084o;
        if (jVar != null) {
            jVar.d();
        }
        h63.j jVar2 = emojiVideoPlayTextureView.f93084o;
        if (jVar2 != null) {
            jVar2.n();
        }
    }
}
