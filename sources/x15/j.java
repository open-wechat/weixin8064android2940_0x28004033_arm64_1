package x15;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class j extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f419448d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q43.f f419449e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q43.i f419450f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q43.h f419451g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(boolean z16, q43.f fVar, q43.i iVar, q43.h hVar, Continuation continuation) {
        super(2, continuation);
        this.f419448d = z16;
        this.f419449e = fVar;
        this.f419450f = iVar;
        this.f419451g = hVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f419448d, this.f419449e, this.f419450f, this.f419451g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        j jVar = (j) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        jVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        q43.f fVar = this.f419449e;
        fVar.c();
        this.f419450f.a(fVar, this.f419451g);
        return f0.f319900a;
    }
}
