package a75;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.popview.EmojiPopView;

/* loaded from: classes10.dex */
public class k implements mq.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EmojiPopView f1509a;

    public k(EmojiPopView emojiPopView) {
        this.f1509a = emojiPopView;
    }

    @Override // mq.b
    public void a(int i16) {
        m2.j("MicroMsg.EmojiPopView", "onStatus: %s", Integer.valueOf(i16));
        EmojiPopView emojiPopView = this.f1509a;
        if (i16 == 1) {
            emojiPopView.f200323g.setVisibility(8);
            emojiPopView.f200322f.setVisibility(0);
        } else {
            emojiPopView.f200322f.setVisibility(4);
            emojiPopView.f200323g.setVisibility(0);
        }
    }
}
