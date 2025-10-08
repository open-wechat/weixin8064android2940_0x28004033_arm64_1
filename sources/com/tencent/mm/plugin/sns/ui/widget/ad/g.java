package com.tencent.mm.plugin.sns.ui.widget.ad;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ad.widget.anim.EdgeAlphaFrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f161144d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(v0 v0Var) {
        super(0);
        this.f161144d = v0Var;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$leftFrameLayout$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$leftFrameLayout$2");
        ViewGroup viewGroupK = this.f161144d.K();
        EdgeAlphaFrameLayout edgeAlphaFrameLayout = viewGroupK != null ? (EdgeAlphaFrameLayout) viewGroupK.findViewById(R.id.f39195ez) : null;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$leftFrameLayout$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$leftFrameLayout$2");
        return edgeAlphaFrameLayout;
    }
}
