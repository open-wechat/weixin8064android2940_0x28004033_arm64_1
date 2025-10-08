package ls0;

import com.tencent.maas.material.MJMaterialManager;

/* loaded from: classes6.dex */
public final class i5 implements zj0.r0 {

    /* renamed from: a, reason: collision with root package name */
    public final MJMaterialManager f299686a;

    /* renamed from: b, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f299687b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f299688c;

    /* renamed from: d, reason: collision with root package name */
    public kotlinx.coroutines.q2 f299689d;

    public i5(MJMaterialManager materialManager) {
        kotlin.jvm.internal.o.g(materialManager, "materialManager");
        this.f299686a = materialManager;
        this.f299687b = kotlinx.coroutines.y0.a(kotlinx.coroutines.p1.f293216c.plus(kotlinx.coroutines.r3.a(null, 1, null)));
    }

    public final boolean a() {
        kotlinx.coroutines.q2 q2Var = this.f299689d;
        if (!(q2Var != null && q2Var.a()) && !this.f299688c) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MaasMaterialManager", "loadMaterialPack when call is release", null);
        return true;
    }
}
