package ql0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f337958d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f337959e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(int i16, x xVar, Continuation continuation) {
        super(2, continuation);
        this.f337958d = i16;
        this.f337959e = xVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f337958d, this.f337959e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        u uVar = (u) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        uVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m2.j("MicroMsg.Camera.GLEnvBuilder", "setRotate:" + this.f337958d, null);
        am0.k kVar = this.f337959e.f337972m;
        int i16 = this.f337958d;
        kVar.getClass();
        m2.j("MicroMsg.Camera.CameraKitModel", "updateRotate >> " + i16 + " origin >> " + kVar, null);
        kVar.f4317d = i16;
        kVar.a();
        return f0.f319900a;
    }
}
