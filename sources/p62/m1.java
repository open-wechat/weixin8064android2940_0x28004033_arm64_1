package p62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class m1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f324959d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f324960e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Integer f324961f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f324962g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(m82.h hVar, Continuation continuation, int i16, Integer num, int i17) {
        super(2, continuation);
        this.f324959d = hVar;
        this.f324960e = i16;
        this.f324961f = num;
        this.f324962g = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m1(this.f324959d, continuation, this.f324960e, this.f324961f, this.f324962g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        m1 m1Var = (m1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        m1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f324959d).f303333b;
        StringBuilder sb6 = new StringBuilder("failed syncBGMAction action = ");
        sb6.append(this.f324960e);
        sb6.append(", curSongId:");
        sb6.append(this.f324961f);
        sb6.append("},errCode:");
        ch0.j jVar = aVar2.f303331a;
        sb6.append(jVar != null ? new Integer(jVar.f23798f) : null);
        sb6.append(", cur_volume:");
        sb6.append(this.f324962g);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicPresenter", sb6.toString(), null);
        return oh5.f0.f319900a;
    }
}
