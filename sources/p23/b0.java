package p23;

import android.view.Surface;
import com.tencent.mm.plugin.magicbrush.e4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323788d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f323789e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f323790f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f323791g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Surface f323792h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(r0 r0Var, int i16, int i17, int i18, Surface surface) {
        super(0);
        this.f323788d = r0Var;
        this.f323789e = i16;
        this.f323790f = i17;
        this.f323791g = i18;
        this.f323792h = surface;
    }

    @Override // di5.a
    public Object invoke() {
        r0 r0Var = this.f323788d;
        String str = r0Var.f323899t;
        StringBuilder sb6 = new StringBuilder("surface ");
        int i16 = this.f323789e;
        sb6.append(i16);
        sb6.append(" post create, size = (");
        sb6.append(this.f323790f);
        sb6.append(", ");
        sb6.append(this.f323791g);
        sb6.append("), has service?");
        sb6.append(r0Var.f323900u != null);
        m2.j(str, sb6.toString(), null);
        e4 e4Var = r0Var.f323900u;
        if (e4Var != null) {
            e4Var.k3(r0Var.f323881b, this.f323789e, this.f323792h, this.f323790f, this.f323791g);
        }
        r0Var.x(new a0(r0Var, i16));
        return oh5.f0.f319900a;
    }
}
