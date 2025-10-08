package p23;

import com.tencent.mm.plugin.magicbrush.e4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323796d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f323797e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f323798f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(r0 r0Var, String str, String str2) {
        super(0);
        this.f323796d = r0Var;
        this.f323797e = str;
        this.f323798f = str2;
    }

    @Override // di5.a
    public Object invoke() {
        r0 r0Var = this.f323796d;
        if ((r0Var.f323893n & 1) != 0) {
            m2.s(r0Var.f323899t, "dispatch in wrong status " + r0Var.f323893n + " , discard event", null);
        } else {
            e4 e4Var = r0Var.f323900u;
            if (e4Var != null) {
                e4Var.N7(r0Var.f323881b, this.f323797e, this.f323798f);
            }
        }
        return oh5.f0.f319900a;
    }
}
