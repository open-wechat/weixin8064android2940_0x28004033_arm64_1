package com.tencent.mm.plugin.sns.ui.improve.component;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.SnsCommentFooter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes4.dex */
public final class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveInputUIC f158950d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f158951e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f158952f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ SnsCommentFooter f158953g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f158954h;

    public a0(ImproveInputUIC improveInputUIC, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.f0 f0Var2, SnsCommentFooter snsCommentFooter, View view) {
        this.f158950d = improveInputUIC;
        this.f158951e = f0Var;
        this.f158952f = f0Var2;
        this.f158953g = snsCommentFooter;
        this.f158954h = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$scrollRecyclerViewToInputView$runnable$1");
        ImproveInputUIC improveInputUIC = this.f158950d;
        if (improveInputUIC.getActivity().isDestroyed() || improveInputUIC.getActivity().isFinishing()) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$scrollRecyclerViewToInputView$runnable$1");
            return;
        }
        StringBuilder sb6 = new StringBuilder("scrollRecyclerViewToInputView index:");
        kotlin.jvm.internal.f0 f0Var = this.f158951e;
        sb6.append(f0Var.f292775d);
        sb6.append(" lastFooterBottom:");
        kotlin.jvm.internal.f0 f0Var2 = this.f158952f;
        sb6.append(f0Var2.f292775d);
        sb6.append(" currBottom:");
        SnsCommentFooter snsCommentFooter = this.f158953g;
        sb6.append(snsCommentFooter.getCurrBottom());
        m2.j("MicroMsg.Improve.InputUIC", sb6.toString(), null);
        if (f0Var2.f292775d != snsCommentFooter.getCurrBottom()) {
            int i16 = f0Var.f292775d;
            f0Var.f292775d = i16 - 1;
            if (i16 > 0) {
                f0Var2.f292775d = snsCommentFooter.getCurrBottom();
                new q3().postDelayed(this, 10L);
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$scrollRecyclerViewToInputView$runnable$1");
                return;
            }
        }
        ImproveInputUIC improveInputUIC2 = this.f158950d;
        View view = this.f158954h;
        SnsCommentFooter snsCommentFooter2 = this.f158953g;
        SnsMethodCalculate.markStartTimeMs("access$getViewBottomRawY", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        int iK3 = improveInputUIC2.K3(view);
        SnsMethodCalculate.markEndTimeMs("access$getViewBottomRawY", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC");
        ImproveInputUIC.M3(improveInputUIC2, view, snsCommentFooter2, iK3, 0, 8, null);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveInputUIC$scrollRecyclerViewToInputView$runnable$1");
    }
}
