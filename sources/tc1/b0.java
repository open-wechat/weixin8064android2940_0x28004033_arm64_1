package tc1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f363488d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(y0 y0Var) {
        super(0);
        this.f363488d = y0Var;
    }

    @Override // di5.a
    public Object invoke() {
        u0 u0Var = (u0) this.f363488d;
        int y16 = ((int) u0Var.f363569g.getY()) + u0Var.f363569g.getMeasuredHeight();
        m2.j("MicroMsg.AppBrandUserInfoRevokePage", "invoke#measuredHeightResolver, titleHeight: " + y16, null);
        return Integer.valueOf(y16);
    }
}
