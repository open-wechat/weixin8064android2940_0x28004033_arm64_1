package qz0;

import nt0.ub;

/* loaded from: classes7.dex */
public class c4 implements gr.e {

    /* renamed from: d */
    public final /* synthetic */ h4 f340986d;

    public c4(h4 h4Var) {
        this.f340986d = h4Var;
    }

    @Override // gr.e
    public void a(boolean z16, boolean z17, String str, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MobileFriendAdapter", "cpan ok:%b hasSendVerify:%b  username:%s gitemId:%s", Boolean.valueOf(z16), Boolean.valueOf(z17), str, str2);
        ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
        rz0.a aVarH = nz0.k.aa().h(str2);
        if (aVarH == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MobileFriendAdapter", "cpan mobile friend is null. qq:%s", str2);
            return;
        }
        if (z16) {
            aVarH.f350853h = str;
            aVarH.f350860o = 2;
            aVarH.f350864s = 2;
            ((nz0.i) ((yz0.e) bv4.n0.c(yz0.e.class))).getClass();
            nz0.k.aa().i(str2, aVarH);
            this.f340986d.q();
            ub.d().a(26, new Object[0]);
        }
    }
}
