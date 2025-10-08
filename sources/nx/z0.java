package nx;

import com.tencent.mm.sdk.platformtools.m2;
import nt0.y7;
import ox.h2;

/* loaded from: classes.dex */
public final class z0 implements y7 {

    /* renamed from: a */
    public static final z0 f315002a = new z0();

    @Override // nt0.y7
    public final void a(String str, boolean z16) {
        m2.j("MicroMsg.MMEcsUserInfoService", "hy: got " + str + " contact " + z16, null);
        bv4.m mVarC = bv4.n0.c(h2.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        h2.a8((h2) mVarC, "EcsUserInfoErrReport", 1, null, 4, null);
    }
}
