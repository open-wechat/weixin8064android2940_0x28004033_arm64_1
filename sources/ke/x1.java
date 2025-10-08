package ke;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.skyline.SkylineRuntime;

/* loaded from: classes8.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f288722d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f288723e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z1 f288724f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(float f16, float f17, z1 z1Var) {
        super(0);
        this.f288722d = f16;
        this.f288723e = f17;
        this.f288724f = z1Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("updateViewport, waitForDone run view size[");
        float f16 = this.f288722d;
        sb6.append(f16);
        sb6.append(" x ");
        float f17 = this.f288723e;
        sb6.append(f17);
        sb6.append(']');
        m2.j("SkylineView", sb6.toString(), null);
        z1 z1Var = this.f288724f;
        SkylineRuntime skylineRuntime = z1Var.f288747e;
        if (skylineRuntime != null) {
            skylineRuntime.updateWindowViewport(z1Var.f288746d, f16, f17);
            return oh5.f0.f319900a;
        }
        kotlin.jvm.internal.o.o("mSkylineRuntime");
        throw null;
    }
}
