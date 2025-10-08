package fe2;

import qb2.r8;
import wq4.ph1;

/* loaded from: classes3.dex */
public final class j5 implements rb2.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l5 f228125a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ us4.n f228126b;

    public j5(l5 l5Var, us4.n nVar) {
        this.f228125a = l5Var;
        this.f228126b = nVar;
    }

    @Override // rb2.j
    public void a(int i16, int i17, String str, ph1 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        l5 l5Var = this.f228125a;
        String str2 = l5Var.f228160f;
        StringBuilder sb6 = new StringBuilder("suspendPostCloseLinkMsg errCode:");
        sb6.append(i17);
        sb6.append(", errType:");
        sb6.append(i16);
        sb6.append(", errMsg:");
        sb6.append(str);
        sb6.append(", audienceMode:");
        sb6.append(((zd2.v0) l5Var.c(zd2.v0.class)).C3());
        sb6.append(", micType:");
        xd2.p pVarV3 = ((zd2.d4) l5Var.c(zd2.d4.class)).V3();
        sb6.append(pVarV3 != null ? Integer.valueOf(pVarV3.f422723e) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
        us4.n nVar = this.f228126b;
        if (i17 == 0 && i16 == 0) {
            if (nVar != null) {
                nVar.a(resp);
            }
        } else {
            r8.f334869a.a(false, i17, i16, ((zd2.x0) l5Var.c(zd2.x0.class)).f444317q.getLong(0));
            if (nVar != null) {
                nVar.a(null);
            }
        }
    }
}
