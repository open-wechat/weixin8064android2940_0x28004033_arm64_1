package pa0;

import wq4.b64;

/* loaded from: classes9.dex */
public final class w2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z2 f326096a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f326097b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Boolean f326098c;

    public w2(z2 z2Var, boolean z16, Boolean bool) {
        this.f326096a = z2Var;
        this.f326097b = z16;
        this.f326098c = bool;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        z2 z2Var = this.f326096a;
        b64 b64VarYa = z2Var.ya();
        Boolean boolValueOf = b64VarYa != null ? Boolean.valueOf(b64VarYa.f395338d) : null;
        boolean z16 = this.f326097b;
        if (kotlin.jvm.internal.o.b(boolValueOf, Boolean.valueOf(z16))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingEntryConfigService", "setMusicRecommendState callback errType: " + fVar.f66520a + ", errCode: " + fVar.f66521b, null);
            int i16 = fVar.f66520a;
            Boolean bool = this.f326098c;
            if (i16 == 0 && fVar.f66521b == 0) {
                z2Var.aa();
                z2Var.Ta(bool, z16);
            } else {
                b64 b64VarYa2 = z2Var.ya();
                if (b64VarYa2 != null) {
                    b64VarYa2.f395338d = bool.booleanValue();
                }
                z2Var.aa();
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TingEntryConfigService", "setMusicRecommendState callback state change: cur:" + boolValueOf + ", target: " + z16, null);
        }
        return oh5.f0.f319900a;
    }
}
