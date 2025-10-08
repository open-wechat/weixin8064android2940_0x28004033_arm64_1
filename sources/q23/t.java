package q23;

import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.sdk.platformtools.z1;

/* loaded from: classes8.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f332647d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(b1 b1Var) {
        super(0);
        this.f332647d = b1Var;
    }

    @Override // di5.a
    public Object invoke() {
        boolean zBooleanValue;
        z1 z1Var = com.tencent.mm.sdk.platformtools.z.f182636u;
        Object obj = z1Var.f182639a.get("ENABLE_DEVTOOLS");
        boolean z16 = false;
        if (obj == null) {
            zBooleanValue = false;
        } else {
            try {
                zBooleanValue = ((Boolean) obj).booleanValue();
            } catch (ClassCastException e16) {
                z1Var.b("ENABLE_DEVTOOLS", obj, "Boolean", Boolean.FALSE, e16);
            }
        }
        if (zBooleanValue) {
            MBBuildConfig mBBuildConfig = this.f332647d.f332561i;
            if (mBBuildConfig == null) {
                kotlin.jvm.internal.o.o("config");
                throw null;
            }
            if (mBBuildConfig.f139131h) {
                z16 = true;
            }
        }
        return Boolean.valueOf(z16);
    }
}
