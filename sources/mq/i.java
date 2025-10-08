package mq;

import com.tencent.mm.emoji.view.EmojiPanelInputComponent;

/* loaded from: classes7.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ EmojiPanelInputComponent f306172d;

    public i(EmojiPanelInputComponent emojiPanelInputComponent) {
        this.f306172d = emojiPanelInputComponent;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f306172d.f61834g.setVisibility(4);
    }
}
