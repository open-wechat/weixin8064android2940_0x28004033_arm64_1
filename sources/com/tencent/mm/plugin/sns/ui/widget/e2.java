package com.tencent.mm.plugin.sns.ui.widget;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class e2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsCommentEmoticonDetailUI f161262d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e2(SnsCommentEmoticonDetailUI snsCommentEmoticonDetailUI) {
        super(0);
        this.f161262d = snsCommentEmoticonDetailUI;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI$parentView$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI$parentView$2");
        View viewFindViewById = this.f161262d.findViewById(R.id.stj);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI$parentView$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI$parentView$2");
        return viewFindViewById;
    }
}
