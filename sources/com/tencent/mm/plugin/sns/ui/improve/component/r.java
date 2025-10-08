package com.tencent.mm.plugin.sns.ui.improve.component;

import android.os.Bundle;
import android.view.GestureDetector;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class r extends j implements rz3.c0 {

    /* renamed from: d */
    public boolean f159085d;

    /* renamed from: e */
    public final GestureDetector f159086e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f159086e = new GestureDetector(getContext(), new q(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveFixUIC");
        getOverScrollView().setDispatchTouchListener(this);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveFixUIC");
    }
}
