package u04;

import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class s0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oh5.l f368857d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v0 f368858e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(oh5.l lVar, v0 v0Var, Continuation continuation) {
        super(2, continuation);
        this.f368857d = lVar;
        this.f368858e = v0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicMediaErrorPc$initCollectLivePhotoWorkFlowJob$1$1$1");
        s0 s0Var = new s0(this.f368857d, this.f368858e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicMediaErrorPc$initCollectLivePhotoWorkFlowJob$1$1$1");
        return s0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicMediaErrorPc$initCollectLivePhotoWorkFlowJob$1$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicMediaErrorPc$initCollectLivePhotoWorkFlowJob$1$1$1");
        s0 s0Var = (s0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        s0Var.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicMediaErrorPc$initCollectLivePhotoWorkFlowJob$1$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicMediaErrorPc$initCollectLivePhotoWorkFlowJob$1$1$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicMediaErrorPc$initCollectLivePhotoWorkFlowJob$1$1$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int i16 = ((Bundle) this.f368857d.f319908e).getInt("key_err_code", 0);
        v0 v0Var = this.f368858e;
        v0Var.f("collect is error event the code: " + i16);
        SnsMethodCalculate.markStartTimeMs("access$dealAlertTips", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicMediaErrorPc");
        v0Var.getClass();
        SnsMethodCalculate.markStartTimeMs("dealAlertTips", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicMediaErrorPc");
        y04.c cVar = y04.c.f428627d;
        if (i16 == 1) {
            MMActivity mMActivityC = v0Var.c();
            String strR = is4.a.r(v0Var.c(), R.string.o9r);
            kotlin.jvm.internal.o.f(strR, "getString(...)");
            SnsMethodCalculate.markStartTimeMs("showMsgTipsKnowAlert", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicUIHelper");
            tw4.e1.D(mMActivityC, strR, "", is4.a.r(mMActivityC, R.string.f46425vi), false, cVar);
            SnsMethodCalculate.markEndTimeMs("showMsgTipsKnowAlert", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicUIHelper");
        } else if (i16 != 2) {
            v0Var.e("dealAlertTips the errCode is inValid");
        } else {
            MMActivity mMActivityC2 = v0Var.c();
            String strR2 = is4.a.r(v0Var.c(), R.string.o9q);
            kotlin.jvm.internal.o.f(strR2, "getString(...)");
            SnsMethodCalculate.markStartTimeMs("showMsgTipsKnowAlert", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicUIHelper");
            tw4.e1.D(mMActivityC2, strR2, "", is4.a.r(mMActivityC2, R.string.f46425vi), false, cVar);
            SnsMethodCalculate.markEndTimeMs("showMsgTipsKnowAlert", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicUIHelper");
        }
        SnsMethodCalculate.markEndTimeMs("dealAlertTips", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicMediaErrorPc");
        SnsMethodCalculate.markEndTimeMs("access$dealAlertTips", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicMediaErrorPc");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.widget.multi_image.component.MultiPicMediaErrorPc$initCollectLivePhotoWorkFlowJob$1$1$1");
        return f0Var;
    }
}
