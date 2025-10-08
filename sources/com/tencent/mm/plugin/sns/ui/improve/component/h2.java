package com.tencent.mm.plugin.sns.ui.improve.component;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.SnsCommentFooter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes4.dex */
public final class h2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SnsWsFoldInputUIC f159029d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.f0 f159030e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.f0 f159031f;

    /* renamed from: g */
    public final /* synthetic */ SnsCommentFooter f159032g;

    /* renamed from: h */
    public final /* synthetic */ View f159033h;

    public h2(SnsWsFoldInputUIC snsWsFoldInputUIC, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.f0 f0Var2, SnsCommentFooter snsCommentFooter, View view) {
        this.f159029d = snsWsFoldInputUIC;
        this.f159030e = f0Var;
        this.f159031f = f0Var2;
        this.f159032g = snsCommentFooter;
        this.f159033h = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$scrollRecyclerViewToInputView$runnable$1");
        SnsWsFoldInputUIC snsWsFoldInputUIC = this.f159029d;
        if (snsWsFoldInputUIC.getActivity().isDestroyed() || snsWsFoldInputUIC.getActivity().isFinishing()) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$scrollRecyclerViewToInputView$runnable$1");
            return;
        }
        StringBuilder sb6 = new StringBuilder("scrollRecyclerViewToInputView index:");
        kotlin.jvm.internal.f0 f0Var = this.f159030e;
        sb6.append(f0Var.f292775d);
        sb6.append(" lastFooterBottom:");
        kotlin.jvm.internal.f0 f0Var2 = this.f159031f;
        sb6.append(f0Var2.f292775d);
        sb6.append(" currBottom:");
        SnsCommentFooter snsCommentFooter = this.f159032g;
        sb6.append(snsCommentFooter.getCurrBottom());
        m2.j("MicroMsg.WS.InputUIC", sb6.toString(), null);
        if (f0Var2.f292775d != snsCommentFooter.getCurrBottom()) {
            int i16 = f0Var.f292775d;
            f0Var.f292775d = i16 - 1;
            if (i16 > 0) {
                f0Var2.f292775d = snsCommentFooter.getCurrBottom();
                new q3().postDelayed(this, 10L);
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$scrollRecyclerViewToInputView$runnable$1");
                return;
            }
        }
        SnsMethodCalculate.markStartTimeMs("access$getViewBottomRawY", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        int iM3 = snsWsFoldInputUIC.M3(this.f159033h);
        SnsMethodCalculate.markEndTimeMs("access$getViewBottomRawY", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        SnsMethodCalculate.markStartTimeMs("scrollToViewBottom$default", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        snsWsFoldInputUIC.getClass();
        SnsMethodCalculate.markStartTimeMs("scrollToViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        int[] iArr = new int[2];
        snsCommentFooter.getLocationInWindow(iArr);
        int i17 = iM3 - iArr[1];
        if (i17 == 0) {
            SnsMethodCalculate.markEndTimeMs("scrollToViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        } else {
            snsWsFoldInputUIC.L3().scrollBy(0, i17);
            SnsMethodCalculate.markEndTimeMs("scrollToViewBottom", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        }
        SnsMethodCalculate.markEndTimeMs("scrollToViewBottom$default", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.improve.component.SnsWsFoldInputUIC$scrollRecyclerViewToInputView$runnable$1");
    }
}
