package p23;

import com.tencent.mm.plugin.magicbrush.e4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class e0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323804d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f323805e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f323806f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f323807g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(r0 r0Var, int i16, int i17, int i18) {
        super(0);
        this.f323804d = r0Var;
        this.f323805e = i16;
        this.f323806f = i17;
        this.f323807g = i18;
    }

    @Override // di5.a
    public Object invoke() {
        r0 r0Var = this.f323804d;
        String str = r0Var.f323899t;
        StringBuilder sb6 = new StringBuilder("surface ");
        int i16 = this.f323805e;
        sb6.append(i16);
        sb6.append(" post update, size = (");
        int i17 = this.f323806f;
        sb6.append(i17);
        sb6.append(", ");
        int i18 = this.f323807g;
        sb6.append(i18);
        sb6.append("), has service?");
        sb6.append(r0Var.f323900u != null);
        m2.j(str, sb6.toString(), null);
        e4 e4Var = r0Var.f323900u;
        if (e4Var != null) {
            e4Var.u7(r0Var.f323881b, i16, i17, i18);
        }
        return oh5.f0.f319900a;
    }
}
