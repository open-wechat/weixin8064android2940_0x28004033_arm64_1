package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class eo extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ SnsSpringUploadUI f158486d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eo(SnsSpringUploadUI snsSpringUploadUI) {
        super(0);
        this.f158486d = snsSpringUploadUI;
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI$inputView$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI$inputView$2");
        View viewFindViewById = this.f158486d.findViewById(R.id.n7w);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI$inputView$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.SnsSpringUploadUI$inputView$2");
        return viewFindViewById;
    }
}
