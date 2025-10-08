package po0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ c0 f329119d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(c0 c0Var, Continuation continuation) {
        super(2, continuation);
        this.f329119d = c0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f329119d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b0 b0Var = (b0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        b0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.j("MicroMsg.MovieComposingMusicPlayer", "stop play", null);
        c0 c0Var = this.f329119d;
        b bVar = c0Var.f329122b;
        if (bVar != null) {
            bVar.stop();
        }
        b bVar2 = c0Var.f329122b;
        if (bVar2 != null) {
            bVar2.recycle();
        }
        c0Var.f329122b = null;
        c0Var.f329123c = null;
        return oh5.f0.f319900a;
    }
}
