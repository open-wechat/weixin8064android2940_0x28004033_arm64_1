package po0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ c0 f329174d;

    /* renamed from: e */
    public final /* synthetic */ boolean f329175e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f329176f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(c0 c0Var, boolean z16, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f329174d = c0Var;
        this.f329175e = z16;
        this.f329176f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f329174d, this.f329175e, this.f329176f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t tVar = (t) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        tVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.j("MicroMsg.MovieComposingMusicPlayer", "pause play", null);
        b bVar = this.f329174d.f329122b;
        if (bVar != null) {
            y64.b.h(bVar, this.f329175e, false, 2, null);
        }
        di5.a aVar2 = this.f329176f;
        if (aVar2 != null) {
            aVar2.invoke();
        }
        return oh5.f0.f319900a;
    }
}
