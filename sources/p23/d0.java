package p23;

import com.tencent.mm.plugin.magicbrush.e4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323799d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f323800e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(r0 r0Var, int i16) {
        super(0);
        this.f323799d = r0Var;
        this.f323800e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        r0 r0Var = this.f323799d;
        String str = r0Var.f323899t;
        StringBuilder sb6 = new StringBuilder("surface ");
        int i16 = this.f323800e;
        sb6.append(i16);
        sb6.append(" post destroy, has service?");
        sb6.append(r0Var.f323900u != null);
        m2.j(str, sb6.toString(), null);
        e4 e4Var = r0Var.f323900u;
        if (e4Var != null) {
            e4Var.lh(r0Var.f323881b, i16);
        }
        r0Var.x(new c0(r0Var, i16));
        return oh5.f0.f319900a;
    }
}
