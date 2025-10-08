package ls0;

import com.tencent.maas.MJMaasCore;

/* loaded from: classes6.dex */
public final class g4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final g4 f299613d = new g4();

    public g4() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJMaasCore.OnComplete it = (MJMaasCore.OnComplete) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasManager", "release maasCore", null);
        return g5.f299614a.q().s(it);
    }
}
