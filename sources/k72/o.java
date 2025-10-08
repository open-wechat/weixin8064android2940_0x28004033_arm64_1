package k72;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.gq1;

/* loaded from: classes9.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f286839d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f286840e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r0 f286841f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f286842g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(m82.h hVar, Continuation continuation, kotlin.jvm.internal.h0 h0Var, r0 r0Var, int i16) {
        super(2, continuation);
        this.f286839d = hVar;
        this.f286840e = h0Var;
        this.f286841f = r0Var;
        this.f286842g = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f286839d, continuation, this.f286840e, this.f286841f, this.f286842g);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o oVar = (o) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        oVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        gq1 gq1Var = (gq1) ((m82.i) this.f286839d).f303345b;
        m2.j("FinderLiveRequestSongController", "clearSong success", null);
        this.f286840e.f292782d = gq1Var;
        kotlin.jvm.internal.o.d(gq1Var);
        r0.N3(this.f286841f, this.f286842g, gq1Var, "clearSong");
        return oh5.f0.f319900a;
    }
}
