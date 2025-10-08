package dx3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class m extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f216980d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f216981e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f216982f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.l f216983g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String str, int i16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f216981e = str;
        this.f216982f = i16;
        this.f216983g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.model.withta.WithTaRemove$Companion$showAlertListDialog$2$1");
        m mVar = new m(this.f216981e, this.f216982f, this.f216983g, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.model.withta.WithTaRemove$Companion$showAlertListDialog$2$1");
        return mVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.model.withta.WithTaRemove$Companion$showAlertListDialog$2$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.model.withta.WithTaRemove$Companion$showAlertListDialog$2$1");
        Object objInvokeSuspend = ((m) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.model.withta.WithTaRemove$Companion$showAlertListDialog$2$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.model.withta.WithTaRemove$Companion$showAlertListDialog$2$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.model.withta.WithTaRemove$Companion$showAlertListDialog$2$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f216980d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k kVar = k.f216975a;
            this.f216980d = 1;
            obj = kVar.t(this.f216981e, this.f216982f, this);
            if (obj == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.model.withta.WithTaRemove$Companion$showAlertListDialog$2$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.model.withta.WithTaRemove$Companion$showAlertListDialog$2$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f216983g.invoke(Boolean.valueOf(((Boolean) obj).booleanValue()));
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.model.withta.WithTaRemove$Companion$showAlertListDialog$2$1");
        return f0Var;
    }
}
