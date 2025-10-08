package com.tencent.mm.plugin.sns.ui.widget.ad;

import android.view.ViewGroup;
import android.view.ViewStub;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v0 f161148d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.y f161149e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(v0 v0Var, androidx.lifecycle.y yVar) {
        super(0);
        this.f161148d = v0Var;
        this.f161149e = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$multiViewGroup$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$multiViewGroup$2");
        v0 v0Var = this.f161148d;
        v0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getActionBtnContainer", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        SnsMethodCalculate.markEndTimeMs("getActionBtnContainer", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent");
        ViewStub viewStub = (ViewStub) v0Var.f161198o.findViewById(R.id.f43194n20);
        ViewGroup viewGroup = viewStub != null ? (ViewGroup) bv3.y0.g(viewStub) : null;
        if (viewGroup == null) {
            m2.e(v0Var.j(), "weird multiView inflate!", null);
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$multiViewGroup$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.ad.AdMultiProductComponent$multiViewGroup$2");
        return viewGroup;
    }
}
