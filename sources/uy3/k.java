package uy3;

import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.gm6;
import ys0.o;

/* loaded from: classes4.dex */
public final class k extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f376928d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f376929e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f376930f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(j jVar, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f376929e = jVar;
        this.f376930f = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.helper.ThirdAppJumpHelper$awaitTmplInfoBlocking$1");
        k kVar = new k(this.f376929e, this.f376930f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.helper.ThirdAppJumpHelper$awaitTmplInfoBlocking$1");
        return kVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.helper.ThirdAppJumpHelper$awaitTmplInfoBlocking$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.helper.ThirdAppJumpHelper$awaitTmplInfoBlocking$1");
        Object objInvokeSuspend = ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.helper.ThirdAppJumpHelper$awaitTmplInfoBlocking$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.helper.ThirdAppJumpHelper$awaitTmplInfoBlocking$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.helper.ThirdAppJumpHelper$awaitTmplInfoBlocking$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f376928d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            fs0.g gVar = (fs0.g) n0.c(fs0.g.class);
            j jVar = this.f376929e;
            jVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getTemplateId", "com.tencent.mm.plugin.sns.ui.helper.ThirdAppJumpHelper$MiaoJianCutSameInfo");
            SnsMethodCalculate.markEndTimeMs("getTemplateId", "com.tencent.mm.plugin.sns.ui.helper.ThirdAppJumpHelper$MiaoJianCutSameInfo");
            this.f376928d = 1;
            ((ps0.i) gVar).getClass();
            obj = o.f439136a.b(jVar.f376926a, 4, this);
            if (obj == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.helper.ThirdAppJumpHelper$awaitTmplInfoBlocking$1");
                return aVar;
            }
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.helper.ThirdAppJumpHelper$awaitTmplInfoBlocking$1");
                throw illegalStateException;
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f376930f.invoke((gm6) obj);
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.helper.ThirdAppJumpHelper$awaitTmplInfoBlocking$1");
        return f0Var;
    }
}
