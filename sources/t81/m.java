package t81;

import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class m extends gi5.b {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f362304b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Object obj, u uVar) {
        super(obj);
        this.f362304b = uVar;
    }

    @Override // gi5.b
    public void b(ki5.v property, Object obj, Object obj2) {
        kotlin.jvm.internal.o.g(property, "property");
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
        m2.j("MicroMsg.VideoCast.AppBrandVideoCastHandler", "isForeground = " + zBooleanValue + ' ', null);
        u uVar = this.f362304b;
        if (zBooleanValue && !zBooleanValue2) {
            uVar.b().f();
        }
        if (zBooleanValue || zBooleanValue2) {
            return;
        }
        u81.c1 c1VarB = uVar.b();
        e4 e4Var = c1VarB.f371331p;
        if (e4Var.e()) {
            c1VarB.f371330o = false;
            e4Var.c(5000L, 5000L);
        }
    }
}
