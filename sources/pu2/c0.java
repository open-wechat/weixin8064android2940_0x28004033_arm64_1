package pu2;

import androidx.lifecycle.j0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f330732d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f330733e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j0 f330734f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(String str, String str2, j0 j0Var, Continuation continuation) {
        super(2, continuation);
        this.f330732d = str;
        this.f330733e = str2;
        this.f330734f = j0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f330732d, this.f330733e, this.f330734f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c0 c0Var = (c0) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        c0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ju2.k kVar;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        synchronized (ju2.k.class) {
            if (ju2.k.f284314c == null) {
                ju2.k.f284314c = new ju2.k();
            }
            kVar = ju2.k.f284314c;
        }
        kVar.a(this.f330732d, this.f330733e, 0, new b0(this.f330734f));
        return f0.f319900a;
    }
}
