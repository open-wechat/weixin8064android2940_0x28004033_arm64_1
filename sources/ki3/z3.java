package ki3;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class z3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a4 f290343d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f290344e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3(a4 a4Var, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f290343d = a4Var;
        this.f290344e = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z3(this.f290343d, this.f290344e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        z3 z3Var = (z3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        z3Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        c cVar = this.f290344e ? c.f289970d : c.f289971e;
        a4 a4Var = this.f290343d;
        a4Var.f289944f = cVar;
        a4Var.f289942d.s(cVar == c.f289970d ? R.raw.icons_filled_camera_flash_on : R.raw.icons_filled_camera_flash_off, R.color.BW_100_Alpha_0_9);
        return oh5.f0.f319900a;
    }
}
