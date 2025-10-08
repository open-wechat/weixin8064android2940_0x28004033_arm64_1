package sh1;

import java.util.Iterator;

/* loaded from: classes7.dex */
public final class i4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k4 f356262d;

    /* renamed from: e */
    public final /* synthetic */ jh1.j0 f356263e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.g f356264f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.q0 f356265g;

    /* renamed from: h */
    public final /* synthetic */ jh1.i0 f356266h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4(k4 k4Var, jh1.j0 j0Var, com.tencent.wechat.aff.affroam.g gVar, com.tencent.wechat.aff.affroam.q0 q0Var, jh1.i0 i0Var) {
        super(0);
        this.f356262d = k4Var;
        this.f356263e = j0Var;
        this.f356264f = gVar;
        this.f356265g = q0Var;
        this.f356266h = i0Var;
    }

    @Override // di5.a
    public Object invoke() {
        jh1.j0 j0Var;
        k4 k4Var = this.f356262d;
        Iterator it = k4Var.f356291e.iterator();
        int i16 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            j0Var = this.f356263e;
            if (!zHasNext) {
                i16 = -1;
                break;
            }
            if (((com.tencent.wechat.aff.affroam.g) it.next()).f202440d == j0Var.a()) {
                break;
            }
            i16++;
        }
        StringBuilder sb6 = new StringBuilder("pkgId=");
        sb6.append(j0Var.a());
        sb6.append(", position = ");
        sb6.append(i16);
        sb6.append(", newPkg=");
        com.tencent.wechat.aff.affroam.g gVar = this.f356264f;
        sb6.append(gVar != null ? Integer.valueOf(gVar.hashCode()) : null);
        sb6.append(", state=");
        com.tencent.wechat.aff.affroam.q0 q0Var = this.f356265g;
        sb6.append(q0Var);
        sb6.append(", error=");
        jh1.i0 i0Var = this.f356266h;
        sb6.append(i0Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SelectPackageUI", sb6.toString(), null);
        if (i16 != -1) {
            if (gVar != null) {
                k4Var.f356291e.set(i16, gVar);
            }
            k4Var.notifyItemChanged(i16, ph5.c0.i(0, q0Var, i0Var, j0Var));
        }
        return oh5.f0.f319900a;
    }
}
