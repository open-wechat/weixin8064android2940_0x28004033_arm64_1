package mq;

import com.tencent.mm.emoji.view.EmojiPanelInputComponent;

/* loaded from: classes7.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiPanelInputComponent f306173d;

    public j(EmojiPanelInputComponent emojiPanelInputComponent) {
        this.f306173d = emojiPanelInputComponent;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f306173d.f61834g.setVisibility(0);
    }
}
