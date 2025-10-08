package com.tencent.mars.cdn;

import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import di5.p;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y3;
import oh5.f0;
import uh5.a;
import vh5.f;
import vh5.l;
import zk5.w;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "Loh5/f0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@f(c = "com.tencent.mars.cdn.RealtimeTransportTest$testSmallFileTypes$5$2", f = "RealtimeTransportTest.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes12.dex */
public final class RealtimeTransportTest$testSmallFileTypes$5$2 extends l implements p {
    final /* synthetic */ w $downloadResultChannel;
    final /* synthetic */ String $tag;
    private /* synthetic */ Object L$0;
    int label;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/x0;", "Loh5/f0;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    @f(c = "com.tencent.mars.cdn.RealtimeTransportTest$testSmallFileTypes$5$2$1", f = "RealtimeTransportTest.kt", l = {ITPEventID.RICH_MEDIA_SYNCHRONIZER_ON_ERROR}, m = "invokeSuspend")
    /* renamed from: com.tencent.mars.cdn.RealtimeTransportTest$testSmallFileTypes$5$2$1 */
    public static final class AnonymousClass1 extends l implements p {
        final /* synthetic */ w $downloadResultChannel;
        final /* synthetic */ String $tag;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(w wVar, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$downloadResultChannel = wVar;
            this.$tag = str;
        }

        @Override // vh5.a
        public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$downloadResultChannel, this.$tag, continuation);
        }

        @Override // vh5.a
        public final Object invokeSuspend(Object obj) {
            a aVar = a.f373049d;
            int i16 = this.label;
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                RealtimeTransportTest$testSmallFileTypes$5$2$1$downloadErr$1 realtimeTransportTest$testSmallFileTypes$5$2$1$downloadErr$1 = new RealtimeTransportTest$testSmallFileTypes$5$2$1$downloadErr$1(this.$downloadResultChannel, null);
                this.label = 1;
                obj = y3.c(3000L, realtimeTransportTest$testSmallFileTypes$5$2$1$downloadErr$1, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Integer num = (Integer) obj;
            String str = this.$tag;
            if (num != null) {
                num.intValue();
                return f0.f319900a;
            }
            throw new IllegalArgumentException((str + " not finish download in 3000 ms").toString());
        }

        @Override // di5.p
        public final Object invoke(x0 x0Var, Continuation<? super f0> continuation) {
            return ((AnonymousClass1) create(x0Var, continuation)).invokeSuspend(f0.f319900a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealtimeTransportTest$testSmallFileTypes$5$2(w wVar, String str, Continuation<? super RealtimeTransportTest$testSmallFileTypes$5$2> continuation) {
        super(2, continuation);
        this.$downloadResultChannel = wVar;
        this.$tag = str;
    }

    @Override // vh5.a
    public final Continuation<f0> create(Object obj, Continuation<?> continuation) {
        RealtimeTransportTest$testSmallFileTypes$5$2 realtimeTransportTest$testSmallFileTypes$5$2 = new RealtimeTransportTest$testSmallFileTypes$5$2(this.$downloadResultChannel, this.$tag, continuation);
        realtimeTransportTest$testSmallFileTypes$5$2.L$0 = obj;
        return realtimeTransportTest$testSmallFileTypes$5$2;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.f373049d;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        kotlinx.coroutines.l.d((x0) this.L$0, null, null, new AnonymousClass1(this.$downloadResultChannel, this.$tag, null), 3, null);
        return f0.f319900a;
    }

    @Override // di5.p
    public final Object invoke(x0 x0Var, Continuation<? super f0> continuation) {
        return ((RealtimeTransportTest$testSmallFileTypes$5$2) create(x0Var, continuation)).invokeSuspend(f0.f319900a);
    }
}
