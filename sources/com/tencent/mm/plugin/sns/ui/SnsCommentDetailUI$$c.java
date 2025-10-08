package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final /* synthetic */ class SnsCommentDetailUI$$c implements pq3.o2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SnsCommentDetailUI f157170a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f157171b;

    public /* synthetic */ SnsCommentDetailUI$$c(SnsCommentDetailUI snsCommentDetailUI, View view) {
        this.f157170a = snsCommentDetailUI;
        this.f157171b = view;
    }

    public final void a() {
        int i16 = SnsCommentDetailUI.C2;
        SnsCommentDetailUI snsCommentDetailUI = this.f157170a;
        snsCommentDetailUI.getClass();
        SnsMethodCalculate.markStartTimeMs("lambda$initView$1", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
        snsCommentDetailUI.E7(this.f157171b);
        pq3.p pVar = snsCommentDetailUI.N1;
        pVar.getClass();
        SnsMethodCalculate.markStartTimeMs("setTeachClickCallback", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
        pVar.f330036e = null;
        SnsMethodCalculate.markEndTimeMs("setTeachClickCallback", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
        SnsMethodCalculate.markEndTimeMs("lambda$initView$1", "com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI");
    }
}
