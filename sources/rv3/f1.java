package rv3;

import android.content.Context;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;

/* loaded from: classes4.dex */
public final class f1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f350078d;

    /* renamed from: e */
    public final /* synthetic */ SnsInfo f350079e;

    /* renamed from: f */
    public final /* synthetic */ k1 f350080f;

    /* renamed from: g */
    public final /* synthetic */ Context f350081g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(SnsInfo snsInfo, k1 k1Var, Context context, Continuation continuation) {
        super(2, continuation);
        this.f350079e = snsInfo;
        this.f350080f = k1Var;
        this.f350081g = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$requestDynamicData$1");
        f1 f1Var = new f1(this.f350079e, this.f350080f, this.f350081g, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$requestDynamicData$1");
        return f1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$requestDynamicData$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$requestDynamicData$1");
        Object objInvokeSuspend = ((f1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$requestDynamicData$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$requestDynamicData$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$requestDynamicData$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f350078d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.j jVarE = mt3.o.f306761d.e(bv3.d0.c(this.f350079e));
            e1 e1Var = new e1(this.f350080f, this.f350081g);
            this.f350078d = 1;
            if (((g3) jVarE).a(e1Var, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$requestDynamicData$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$requestDynamicData$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.widget.interactionlabel.AdStateSettingBarComponent$requestDynamicData$1");
        return f0Var;
    }
}
