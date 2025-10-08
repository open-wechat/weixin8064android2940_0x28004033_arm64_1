package rv3;

import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import nr3.z2;

/* loaded from: classes4.dex */
public final class r0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f350197d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SnsInfo f350198e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k1 f350199f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(SnsInfo snsInfo, k1 k1Var, Continuation continuation) {
        super(2, continuation);
        this.f350198e = snsInfo;
        this.f350199f = k1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$handleInteractType$1$1");
        r0 r0Var = new r0(this.f350198e, this.f350199f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$handleInteractType$1$1");
        return r0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$handleInteractType$1$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$handleInteractType$1$1");
        Object objInvokeSuspend = ((r0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$handleInteractType$1$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$handleInteractType$1$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$handleInteractType$1$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f350197d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            z2 z2Var = z2.f313937a;
            SnsInfo snsInfo = this.f350198e;
            kotlinx.coroutines.flow.j jVarC = z2Var.c(snsInfo.getSnsId());
            q0 q0Var = new q0(this.f350199f, snsInfo);
            this.f350197d = 1;
            if (((al5.g) jVarC).a(q0Var, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$handleInteractType$1$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$handleInteractType$1$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$handleInteractType$1$1");
        return f0Var;
    }
}
