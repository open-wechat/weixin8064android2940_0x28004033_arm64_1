package com.tencent.mars.cdn;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import di5.p;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import uh5.a;
import vh5.f;
import vh5.l;
import zk5.w;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@f(c = "com.tencent.mars.cdn.RealtimeTransportTest$testSmallFileTypes$5$2$1$downloadErr$1", f = "RealtimeTransportTest.kt", l = {ITPEventID.RICH_MEDIA_SYNCHRONIZER_SET_URL}, m = "invokeSuspend")
/* loaded from: classes12.dex */
public final class RealtimeTransportTest$testSmallFileTypes$5$2$1$downloadErr$1 extends l implements p {
    final /* synthetic */ w $downloadResultChannel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealtimeTransportTest$testSmallFileTypes$5$2$1$downloadErr$1(w wVar, Continuation<? super RealtimeTransportTest$testSmallFileTypes$5$2$1$downloadErr$1> continuation) {
        super(2, continuation);
        this.$downloadResultChannel = wVar;
    }

    @Override // vh5.a
    public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
        return new RealtimeTransportTest$testSmallFileTypes$5$2$1$downloadErr$1(this.$downloadResultChannel, continuation);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f373049d;
        int i16 = this.label;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            w wVar = this.$downloadResultChannel;
            this.label = 1;
            obj = wVar.n(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return new Integer(((CdnLogic.C2CDownloadResult) obj).errorCode);
    }

    @Override // di5.p
    public final Object invoke(x0 x0Var, Continuation<? super Integer> continuation) {
        return ((RealtimeTransportTest$testSmallFileTypes$5$2$1$downloadErr$1) create(x0Var, continuation)).invokeSuspend(f0.f319900a);
    }
}
