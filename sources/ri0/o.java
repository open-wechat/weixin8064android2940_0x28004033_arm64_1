package ri0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f346208d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f346209e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(j0 j0Var, boolean z16) {
        super(0);
        this.f346208d = j0Var;
        this.f346209e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        j1 j1Var = this.f346208d.f346182p;
        if (j1Var != null) {
            StringBuilder sb6 = new StringBuilder("renderBlendToScreen from ");
            sb6.append(j1Var.f346194z);
            sb6.append(" to ");
            boolean z16 = this.f346209e;
            sb6.append(z16);
            m2.j("MicroMsg.LiveTexEditRenderer", sb6.toString(), null);
            j1Var.f346194z = z16;
        }
        return oh5.f0.f319900a;
    }
}
