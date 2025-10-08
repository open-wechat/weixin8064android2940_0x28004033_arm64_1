package b95;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f13656d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f13657e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(g0 g0Var, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f13656d = g0Var;
        this.f13657e = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.f13656d, this.f13657e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        g0 g0Var = this.f13656d;
        boolean z16 = g0Var.f13590r;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (z16) {
            m2.e("MicroMsg.ILinkVoIPCameraHelper", "is fliping", null);
            return f0Var;
        }
        g0Var.f13590r = true;
        g0Var.f13586n = true;
        rd4.a aVar2 = this.f13656d.f13581f;
        if (aVar2 != null) {
            aVar2.a();
        }
        this.f13656d.f13586n = false;
        this.f13656d.f();
        this.f13657e.invoke();
        this.f13656d.f13590r = false;
        return f0Var;
    }
}
