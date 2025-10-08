package aq4;

import com.tencent.mm.pluginsdk.ui.emoji.RTChattingEmojiView;
import mq.b;

/* loaded from: classes10.dex */
public class a implements b {

    /* renamed from: a */
    public final /* synthetic */ RTChattingEmojiView f8733a;

    public a(RTChattingEmojiView rTChattingEmojiView) {
        this.f8733a = rTChattingEmojiView;
    }

    @Override // mq.b
    public void a(int i16) {
        RTChattingEmojiView rTChattingEmojiView = this.f8733a;
        if (i16 == 0) {
            rTChattingEmojiView.d(!rTChattingEmojiView.f180401q ? 1 : 0);
        } else if (i16 == -1) {
            int i17 = RTChattingEmojiView.f180390r;
            rTChattingEmojiView.d(3);
        } else {
            int i18 = RTChattingEmojiView.f180390r;
            rTChattingEmojiView.d(2);
        }
    }
}
