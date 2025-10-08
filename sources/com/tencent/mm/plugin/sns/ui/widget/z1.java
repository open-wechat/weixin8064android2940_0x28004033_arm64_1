package com.tencent.mm.plugin.sns.ui.widget;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import tw4.g4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class z1 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsCommentEmoticonDetailUI f161453d;

    public z1(SnsCommentEmoticonDetailUI snsCommentEmoticonDetailUI) {
        this.f161453d = snsCommentEmoticonDetailUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        SnsMethodCalculate.markStartTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI$longClickToShowAddEmoticonSheet$1");
        g4Var.f(1, this.f161453d.getString(R.string.f48966o92));
        SnsMethodCalculate.markEndTimeMs("onCreateMMMenu", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI$longClickToShowAddEmoticonSheet$1");
    }
}
