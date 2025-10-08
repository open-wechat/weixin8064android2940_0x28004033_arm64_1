package com.tencent.mars.cdn;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mars.cdn.RealtimeTransportTest;
import di5.p;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import uh5.a;
import vh5.f;
import vh5.l;
import zk5.w;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "Loh5/f0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@f(c = "com.tencent.mars.cdn.RealtimeTransportTest$UploadCallback$onApplyFileIDReceived$1", f = "RealtimeTransportTest.kt", l = {235}, m = "invokeSuspend")
/* loaded from: classes12.dex */
public final class RealtimeTransportTest$UploadCallback$onApplyFileIDReceived$1 extends l implements p {
    final /* synthetic */ CdnLogic.ApplyFileidResult $result;
    int label;
    final /* synthetic */ RealtimeTransportTest.UploadCallback this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealtimeTransportTest$UploadCallback$onApplyFileIDReceived$1(RealtimeTransportTest.UploadCallback uploadCallback, CdnLogic.ApplyFileidResult applyFileidResult, Continuation<? super RealtimeTransportTest$UploadCallback$onApplyFileIDReceived$1> continuation) {
        super(2, continuation);
        this.this$0 = uploadCallback;
        this.$result = applyFileidResult;
    }

    @Override // vh5.a
    public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
        return new RealtimeTransportTest$UploadCallback$onApplyFileIDReceived$1(this.this$0, this.$result, continuation);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f373049d;
        int i16 = this.label;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            w wVar = this.this$0.fileIDChannel;
            if (wVar == null) {
                return null;
            }
            CdnLogic.ApplyFileidResult applyFileidResult = this.$result;
            o.d(applyFileidResult);
            String str = applyFileidResult.fileId;
            o.d(str);
            this.label = 1;
            if (wVar.p(str, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }

    @Override // di5.p
    public final Object invoke(x0 x0Var, Continuation<? super f0> continuation) {
        return ((RealtimeTransportTest$UploadCallback$onApplyFileIDReceived$1) create(x0Var, continuation)).invokeSuspend(f0.f319900a);
    }
}
