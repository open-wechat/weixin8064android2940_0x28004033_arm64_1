package sl0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class z extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f357193d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f357194e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(f0 f0Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f357193d = f0Var;
        this.f357194e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z(this.f357193d, this.f357194e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        f0 f0Var = this.f357193d;
        vl0.i iVar = f0Var.f357097e;
        boolean z16 = false;
        if (iVar != null && ((vl0.f) iVar).f384197n.f4303f) {
            z16 = true;
        }
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (!z16) {
            m2.e("MicroMsg.Camera.CameraKit", "camera is not previewing, ignore setLightTorch", null);
            return f0Var2;
        }
        StringBuilder sb6 = new StringBuilder("setRecordStatus >> ");
        boolean z17 = this.f357194e;
        sb6.append(z17);
        m2.j("MicroMsg.Camera.CameraKit", sb6.toString(), null);
        vl0.i iVar2 = f0Var.f357097e;
        if (iVar2 != null) {
            iVar2.setLightTorch(z17);
        }
        return f0Var2;
    }
}
