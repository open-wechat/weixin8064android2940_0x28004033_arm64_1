package md2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class u0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ m82.h f304221d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.storage.y2 f304222e;

    /* renamed from: f */
    public final /* synthetic */ int f304223f;

    /* renamed from: g */
    public final /* synthetic */ kotlin.jvm.internal.c0 f304224g;

    /* renamed from: h */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f304225h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(m82.h hVar, Continuation continuation, com.tencent.mm.storage.y2 y2Var, int i16, kotlin.jvm.internal.c0 c0Var, com.tencent.mm.ui.widget.dialog.i1 i1Var) {
        super(2, continuation);
        this.f304221d = hVar;
        this.f304222e = y2Var;
        this.f304223f = i16;
        this.f304224g = c0Var;
        this.f304225h = i1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u0(this.f304221d, continuation, this.f304222e, this.f304223f, this.f304224g, this.f304225h);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        u0 u0Var = (u0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        u0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveUtil", "[checkGiftLegalArgeement] cgi success", null);
        rg0.j1.u().d().x(this.f304222e, new Integer(this.f304223f));
        this.f304224g.f292771d = true;
        this.f304225h.t();
        return oh5.f0.f319900a;
    }
}
