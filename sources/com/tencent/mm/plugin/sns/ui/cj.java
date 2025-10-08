package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.mv5;

/* loaded from: classes4.dex */
public class cj implements com.tencent.mm.pluginsdk.ui.span.a1 {

    /* renamed from: a */
    public final /* synthetic */ int f158309a;

    /* renamed from: b */
    public final /* synthetic */ mv5 f158310b;

    /* renamed from: c */
    public final /* synthetic */ vs f158311c;

    /* renamed from: d */
    public final /* synthetic */ SnsLikesTextView f158312d;

    public cj(SnsLikesTextView snsLikesTextView, int i16, mv5 mv5Var, vs vsVar) {
        this.f158312d = snsLikesTextView;
        this.f158309a = i16;
        this.f158310b = mv5Var;
        this.f158311c = vsVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.a1
    public void a(View view, Object obj) {
        mv5 mv5Var;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView$2");
        SnsLikesTextView snsLikesTextView = this.f158312d;
        if (snsLikesTextView.f157477q != null) {
            if (this.f158309a == 0 && (mv5Var = this.f158310b) != null && pw3.l0.M(this.f158311c.f160842a, mv5Var)) {
                snsLikesTextView.f157477q.f160311b = 0;
            } else {
                snsLikesTextView.f157477q.f160311b = 13;
            }
            snsLikesTextView.f157477q.a(view, obj);
        }
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView$2");
    }
}
