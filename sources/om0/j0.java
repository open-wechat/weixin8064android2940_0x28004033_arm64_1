package om0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f320725d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(r0 r0Var) {
        super(0);
        this.f320725d = r0Var;
    }

    @Override // di5.a
    public Object invoke() {
        jm0.w wVar;
        m2.j(this.f320725d.f320795t, "onDecodeEnd, encodeFrameCount:" + this.f320725d.Y + ", drawFrameCount:" + this.f320725d.Z, null);
        this.f320725d.f320775e0 = true;
        r0 r0Var = this.f320725d;
        if (r0Var.f320787l && (wVar = r0Var.D) != null) {
            wVar.d();
        }
        r0.e(this.f320725d);
        return oh5.f0.f319900a;
    }
}
