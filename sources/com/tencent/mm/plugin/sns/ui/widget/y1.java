package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.R;
import com.tencent.mm.emoji.view.EmojiStatusView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class y1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsCommentEmoticonDetailUI f161448d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(SnsCommentEmoticonDetailUI snsCommentEmoticonDetailUI) {
        super(0);
        this.f161448d = snsCommentEmoticonDetailUI;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI$emoticonView$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI$emoticonView$2");
        EmojiStatusView emojiStatusView = (EmojiStatusView) this.f161448d.findViewById(R.id.stl);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI$emoticonView$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI$emoticonView$2");
        return emojiStatusView;
    }
}
