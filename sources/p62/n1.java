package p62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.y81;

/* loaded from: classes3.dex */
public final class n1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f324979d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f324980e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Integer f324981f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p1 f324982g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(m82.h hVar, Continuation continuation, int i16, Integer num, p1 p1Var) {
        super(2, continuation);
        this.f324979d = hVar;
        this.f324980e = i16;
        this.f324981f = num;
        this.f324982g = p1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n1(this.f324979d, continuation, this.f324980e, this.f324981f, this.f324982g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n1 n1Var = (n1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        n1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        long j16 = ((y81) ((m82.i) this.f324979d).f303345b).getLong(1);
        StringBuilder sb6 = new StringBuilder("sucess syncBGMAction action = ");
        sb6.append(this.f324980e);
        sb6.append(", curSongId:");
        sb6.append(this.f324981f);
        sb6.append("}, cur_volume:");
        p1 p1Var = this.f324982g;
        sb6.append(((zd2.v0) p1Var.f325032e.a(zd2.v0.class)).f444242w4);
        sb6.append(", timeStamp:");
        sb6.append(j16);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicPresenter", sb6.toString(), null);
        p1Var.c().sendMessage(p1Var.c().obtainMessage(p1Var.f325040p, new Long(j16)));
        return oh5.f0.f319900a;
    }
}
