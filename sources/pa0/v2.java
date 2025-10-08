package pa0;

import urgen.ur_0025.UR_42A9;
import wq4.b64;

/* loaded from: classes9.dex */
public final class v2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z2 f326088a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f326089b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Boolean f326090c;

    public v2(z2 z2Var, boolean z16, Boolean bool) {
        this.f326088a = z2Var;
        this.f326089b = z16;
        this.f326090c = bool;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        z2 z2Var = this.f326088a;
        b64 b64VarYa = z2Var.ya();
        Boolean boolValueOf = b64VarYa != null ? Boolean.valueOf(b64VarYa.f395341g) : null;
        boolean z16 = this.f326089b;
        if (kotlin.jvm.internal.o.b(boolValueOf, Boolean.valueOf(z16))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingEntryConfigService", "setEnableSqQualityInWwan callback errType: " + fVar.f66520a + ", errCode: " + fVar.f66521b, null);
            if (fVar.f66520a == 0 && fVar.f66521b == 0) {
                z2Var.aa();
                int i16 = b94.p.f13484d;
                b94.o oVar = (b94.o) UR_42A9.UR_1332();
                if (oVar != null) {
                    UR_42A9.UR_2FE9(((b94.p) oVar).getCppPointer(), z16);
                }
            } else {
                b64 b64VarYa2 = z2Var.ya();
                if (b64VarYa2 != null) {
                    b64VarYa2.f395341g = this.f326090c.booleanValue();
                }
                z2Var.aa();
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TingEntryConfigService", "setEnableSqQualityInWwan callback state change: cur:" + boolValueOf + ", target: " + z16, null);
        }
        return oh5.f0.f319900a;
    }
}
