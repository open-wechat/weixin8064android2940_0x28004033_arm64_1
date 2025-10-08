package om0;

import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r0 f320839d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(r0 r0Var) {
        super(0);
        this.f320839d = r0Var;
    }

    @Override // di5.a
    public Object invoke() {
        r0 r0Var = this.f320839d;
        im0.g gVar = r0Var.B;
        if (gVar != null) {
            gVar.e();
        }
        x3.i(new w(r0Var), 1000L);
        return oh5.f0.f319900a;
    }
}
