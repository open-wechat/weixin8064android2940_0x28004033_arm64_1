package ib3;

import di5.p;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import l65.k;
import oh5.f0;
import vh5.l;

/* loaded from: classes10.dex */
public final class f extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f269201d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f269202e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ cc4.a f269203f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f269204g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(a aVar, i iVar, cc4.a aVar2, List list, Continuation continuation) {
        super(2, continuation);
        this.f269201d = aVar;
        this.f269202e = iVar;
        this.f269203f = aVar2;
        this.f269204g = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f269201d, this.f269202e, this.f269203f, this.f269204g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        f fVar = (f) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        fVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        k kVarA = this.f269201d.f269184a;
        if (kVarA == null) {
            kVarA = this.f269202e.f269209a.a(this.f269203f, null);
            this.f269201d.f269184a = kVarA;
        }
        if (!y0.h(this.f269202e.f269211c)) {
            kVarA.destroy();
        }
        cc4.a aVar2 = this.f269203f;
        kVarA.setSize(aVar2.f22827a, aVar2.f22828b);
        kVarA.a(this.f269204g, new e(this.f269202e, this.f269201d, this.f269203f));
        return f0.f319900a;
    }
}
