package u04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class n0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f368843d;

    public n0(r0 r0Var) {
        this.f368843d = r0Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc$initCollectEventJob$1$1");
        oh5.l lVar = (oh5.l) obj;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc$initCollectEventJob$1$1");
        String str = "collect event code: " + ((Number) lVar.f319907d).intValue();
        r0 r0Var = this.f368843d;
        r0Var.f(str);
        Number number = (Number) lVar.f319907d;
        int iIntValue = number.intValue();
        if (iIntValue == 1) {
            r0.p(r0Var, true);
        } else if (iIntValue != 2) {
            r0Var.e("invalid code >> " + number.intValue());
        } else {
            r0.p(r0Var, false);
        }
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc$initCollectEventJob$1$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicLivePhotoWorkPc$initCollectEventJob$1$1");
        return f0Var;
    }
}
