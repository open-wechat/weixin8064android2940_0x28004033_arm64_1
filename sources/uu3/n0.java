package uu3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class n0 extends th5.a implements kotlinx.coroutines.q0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f375921d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(kotlinx.coroutines.p0 p0Var, o0 o0Var) {
        super(p0Var);
        this.f375921d = o0Var;
    }

    @Override // kotlinx.coroutines.q0
    public void handleException(th5.l lVar, Throwable th6) {
        SnsMethodCalculate.markStartTimeMs("handleException", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$special$$inlined$CoroutineExceptionHandler$1");
        com.tencent.mm.sdk.platformtools.m2.e(this.f375921d.j(), "error = ".concat(oh5.a.b(th6)), null);
        pw3.p.c("DynamicComponent", th6);
        SnsMethodCalculate.markEndTimeMs("handleException", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$special$$inlined$CoroutineExceptionHandler$1");
    }
}
