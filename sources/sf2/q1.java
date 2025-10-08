package sf2;

import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes2.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final q1 f355532d = new q1();

    public q1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        a20 a20Var = a20.f118939a;
        boolean z17 = true;
        if (((Number) ((o32.g) ((oh5.n) a20.f119230t6).getValue()).p()).intValue() != 1) {
            if (((Boolean) a20Var.G().p()).booleanValue()) {
                z16 = true;
            } else {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                z16 = false;
            }
            if (!z16 && !vs4.c.a()) {
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                z17 = false;
            }
            if (!z17) {
                return null;
            }
        }
        return new e32.a();
    }
}
