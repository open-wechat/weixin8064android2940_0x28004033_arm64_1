package com.tencent.mm.plugin.sns.ui;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public class js implements Continuation {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMActivity f159605d;

    public js(MMActivity mMActivity) {
        this.f159605d = mMActivity;
    }

    @Override // kotlin.coroutines.Continuation
    public th5.l getContext() {
        SnsMethodCalculate.markStartTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$71");
        th5.m mVar = th5.m.f364638d;
        SnsMethodCalculate.markEndTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$71");
        return mVar;
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(Object obj) {
        SnsMethodCalculate.markStartTimeMs("resumeWith", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$71");
        Boolean bool = SnsTimeLineUI.f157678r2;
        SnsMethodCalculate.markStartTimeMs("access$6900", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        SnsTimeLineUI.u7(this.f159605d, obj);
        SnsMethodCalculate.markEndTimeMs("access$6900", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
        SnsMethodCalculate.markEndTimeMs("resumeWith", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$71");
    }
}
