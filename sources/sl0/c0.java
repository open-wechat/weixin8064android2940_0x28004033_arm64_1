package sl0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f357082d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f357083e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(boolean z16, f0 f0Var, Continuation continuation) {
        super(2, continuation);
        this.f357082d = z16;
        this.f357083e = f0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f357082d, this.f357083e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        am0.d dVar;
        boolean z16;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        StringBuilder sb6 = new StringBuilder("switchToCamera back:");
        boolean z17 = this.f357082d;
        sb6.append(z17);
        m2.j("MicroMsg.Camera.CameraKit", sb6.toString(), null);
        f0 f0Var = this.f357083e;
        vl0.i iVar = f0Var.f357097e;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (iVar != null && (dVar = ((vl0.f) iVar).f384197n) != null && ((!(z16 = dVar.f4300c) && z17) || (z16 && !z17))) {
            f0Var.m("switchCamera", new a0(f0Var, null));
        }
        return f0Var2;
    }
}
