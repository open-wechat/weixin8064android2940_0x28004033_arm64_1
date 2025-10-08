package ql0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f337956d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f337957e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(boolean z16, x xVar, Continuation continuation) {
        super(2, continuation);
        this.f337956d = z16;
        this.f337957e = xVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f337956d, this.f337957e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t tVar = (t) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        tVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.j("MicroMsg.Camera.GLEnvBuilder", "setMirror:" + this.f337956d, null);
        this.f337957e.f337972m.f4318e = this.f337956d;
        return f0.f319900a;
    }
}
