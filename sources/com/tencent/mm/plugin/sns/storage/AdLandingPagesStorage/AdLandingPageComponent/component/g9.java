package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.text.Spanned;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class g9 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Spanned f155483d;

    /* renamed from: e */
    public final /* synthetic */ h9 f155484e;

    public g9(h9 h9Var, Spanned spanned) {
        this.f155484e = h9Var;
        this.f155483d = spanned;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageTextComponent$1$2");
        h9 h9Var = this.f155484e;
        TextView textViewL = i9.L(h9Var.f155505f);
        com.tencent.mm.smiley.w1 w1VarGa = com.tencent.mm.smiley.w1.ga();
        Context context = h9Var.f155505f.f155306d;
        textViewL.setText(w1VarGa.sa(this.f155483d, true));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageTextComponent$1$2");
    }
}
