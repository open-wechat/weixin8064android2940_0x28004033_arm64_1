package com.tencent.mm.plugin.sns.ui.widget;

import android.view.View;
import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.tools.n3;

/* loaded from: classes3.dex */
public final class f2 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f161271d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsCommentEmoticonDetailUI f161272e;

    public f2(View view, SnsCommentEmoticonDetailUI snsCommentEmoticonDetailUI) {
        this.f161271d = view;
        this.f161272e = snsCommentEmoticonDetailUI;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        SnsMethodCalculate.markStartTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI$runEnterAnimation$$inlined$doOnPreDraw$1");
        this.f161271d.getViewTreeObserver().removeOnPreDrawListener(this);
        int i16 = SnsCommentEmoticonDetailUI.f161027n;
        SnsMethodCalculate.markStartTimeMs("access$getAnimationHelper", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        SnsCommentEmoticonDetailUI snsCommentEmoticonDetailUI = this.f161272e;
        n3 n3VarM6 = snsCommentEmoticonDetailUI.M6();
        SnsMethodCalculate.markEndTimeMs("access$getAnimationHelper", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        int width = SnsCommentEmoticonDetailUI.L6(snsCommentEmoticonDetailUI).getWidth();
        int height = SnsCommentEmoticonDetailUI.L6(snsCommentEmoticonDetailUI).getHeight();
        n3VarM6.f197277f = width;
        n3VarM6.f197278g = height;
        SnsMethodCalculate.markStartTimeMs("access$getAnimationHelper", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        n3 n3VarM62 = snsCommentEmoticonDetailUI.M6();
        SnsMethodCalculate.markEndTimeMs("access$getAnimationHelper", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        View viewL6 = SnsCommentEmoticonDetailUI.L6(snsCommentEmoticonDetailUI);
        SnsMethodCalculate.markStartTimeMs("access$getBackgroundView", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        View viewN6 = snsCommentEmoticonDetailUI.N6();
        SnsMethodCalculate.markEndTimeMs("access$getBackgroundView", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        n3VarM62.c(viewL6, viewN6, null);
        SnsMethodCalculate.markEndTimeMs("onPreDraw", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI$runEnterAnimation$$inlined$doOnPreDraw$1");
        return true;
    }
}
