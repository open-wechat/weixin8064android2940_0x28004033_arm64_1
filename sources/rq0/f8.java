package rq0;

import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.moviecomposing.PlaybackSession;
import com.tencent.maas.moviecomposing.Timeline;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class f8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f347934d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y8 f347935e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Timeline f347936f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MJTime f347937g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f8(y8 y8Var, Timeline timeline, MJTime mJTime, Continuation continuation) {
        super(2, continuation);
        this.f347935e = y8Var;
        this.f347936f = timeline;
        this.f347937g = mJTime;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f8(this.f347935e, this.f347936f, this.f347937g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f347934d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y8 y8Var = this.f347935e;
            this.f347934d = 1;
            if (y8Var.V3(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.f347935e.f348520J = this.f347936f;
                y8 y8Var2 = this.f347935e;
                b7 b7Var = b7.f347808g;
                y8Var2.B = b7Var;
                y8Var2.f348524z.postValue(b7Var);
                return f0Var;
            }
            ResultKt.throwOnFailure(obj);
        }
        if (this.f347935e.G == null) {
            kotlinx.coroutines.l.f(null, new e8(this.f347935e, null), 1, null);
        } else {
            PlaybackSession playbackSession = this.f347935e.G;
            if (playbackSession != null) {
                playbackSession.release();
            }
        }
        y8 y8Var3 = this.f347935e;
        b7 b7Var2 = b7.f347807f;
        y8Var3.B = b7Var2;
        y8Var3.f348524z.postValue(b7Var2);
        this.f347935e.C.postValue(this.f347936f.l());
        y8 y8Var4 = this.f347935e;
        Timeline timeline = this.f347936f;
        MJTime mJTime = this.f347937g;
        this.f347934d = 2;
        y8Var4.getClass();
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new k8(timeline, mJTime, y8Var4, null), this);
        if (objG != aVar) {
            objG = f0Var;
        }
        if (objG == aVar) {
            return aVar;
        }
        this.f347935e.f348520J = this.f347936f;
        y8 y8Var22 = this.f347935e;
        b7 b7Var3 = b7.f347808g;
        y8Var22.B = b7Var3;
        y8Var22.f348524z.postValue(b7Var3);
        return f0Var;
    }
}
