package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class bj implements com.tencent.mm.pluginsdk.ui.span.a1 {

    /* renamed from: a */
    public final /* synthetic */ String f158153a;

    /* renamed from: b */
    public final /* synthetic */ SnsLikesTextView f158154b;

    public bj(SnsLikesTextView snsLikesTextView, String str) {
        this.f158154b = snsLikesTextView;
        this.f158153a = str;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.a1
    public void a(View view, Object obj) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView$1");
        q1 q1Var = this.f158154b.f157477q;
        if (q1Var != null) {
            q1Var.f160311b = 13;
            q1Var.a(view, obj);
            ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).Ka(this.f158153a, 7L);
        }
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView$1");
    }
}
