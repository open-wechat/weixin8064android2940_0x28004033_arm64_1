package com.tencent.mm.plugin.sns.ui.improve.component;

import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import com.tencent.mm.plugin.sns.ui.SnsCommentFooter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.List;

/* loaded from: classes4.dex */
public final class b0 extends WindowInsetsAnimation.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImproveInputUIC f158961a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f158962b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SnsCommentFooter f158963c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f158964d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(ImproveInputUIC improveInputUIC, View view, SnsCommentFooter snsCommentFooter, int i16) {
        super(1);
        this.f158961a = improveInputUIC;
        this.f158962b = view;
        this.f158963c = snsCommentFooter;
        this.f158964d = i16;
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public void onEnd(WindowInsetsAnimation animation) {
        SnsMethodCalculate.markStartTimeMs("onEnd", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$scrollRecyclerViewToInputView_R$callback$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onEnd(animation);
        ImproveInputUIC.M3(this.f158961a, this.f158962b, this.f158963c, this.f158964d, 0, 8, null);
        this.f158963c.setWindowInsetsAnimationCallback(null);
        SnsMethodCalculate.markEndTimeMs("onEnd", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$scrollRecyclerViewToInputView_R$callback$1");
    }

    @Override // android.view.WindowInsetsAnimation.Callback
    public WindowInsets onProgress(WindowInsets insets, List animations) {
        SnsMethodCalculate.markStartTimeMs("onProgress", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$scrollRecyclerViewToInputView_R$callback$1");
        kotlin.jvm.internal.o.g(insets, "insets");
        kotlin.jvm.internal.o.g(animations, "animations");
        SnsMethodCalculate.markEndTimeMs("onProgress", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$scrollRecyclerViewToInputView_R$callback$1");
        return insets;
    }
}
