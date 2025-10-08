package com.tencent.mars.cdn;

import com.tencent.mars.cdn.RealtimeTransportTest;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import di5.p;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import uh5.a;
import vh5.f;
import vh5.l;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "Loh5/f0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@f(c = "com.tencent.mars.cdn.RealtimeTransportTest$test$1$1$1", f = "RealtimeTransportTest.kt", l = {PlayerException.EXCEPTION_IN_RELEASE}, m = "invokeSuspend")
/* loaded from: classes12.dex */
public final class RealtimeTransportTest$test$1$1$1 extends l implements p {
    final /* synthetic */ RealtimeTransportTest.FileTransportParam $param;
    int label;
    final /* synthetic */ RealtimeTransportTest this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealtimeTransportTest$test$1$1$1(RealtimeTransportTest realtimeTransportTest, RealtimeTransportTest.FileTransportParam fileTransportParam, Continuation<? super RealtimeTransportTest$test$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = realtimeTransportTest;
        this.$param = fileTransportParam;
    }

    @Override // vh5.a
    public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
        return new RealtimeTransportTest$test$1$1$1(this.this$0, this.$param, continuation);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f373049d;
        int i16 = this.label;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            RealtimeTransportTest realtimeTransportTest = this.this$0;
            RealtimeTransportTest.FileTransportParam fileTransportParam = this.$param;
            this.label = 1;
            if (realtimeTransportTest.testSmallFileTypes(fileTransportParam, this) == aVar) {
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
        return ((RealtimeTransportTest$test$1$1$1) create(x0Var, continuation)).invokeSuspend(f0.f319900a);
    }
}
