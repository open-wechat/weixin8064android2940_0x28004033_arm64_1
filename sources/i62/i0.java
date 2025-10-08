package i62;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import wq4.kd;
import wq4.oh5;
import wq4.p32;
import wq4.q32;
import wq4.rq0;

/* loaded from: classes.dex */
public final class i0 extends qp2.j {

    /* renamed from: t */
    public final int f267326t;

    /* renamed from: u */
    public final String f267327u;

    /* renamed from: v */
    public final h0 f267328v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(String finderUserName, int i16, Integer num, Long l16, h0 h0Var) {
        super(null, null, 3, null);
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        this.f267326t = i16;
        this.f267327u = "Finder.CgiFinderLiveSwitchIdentity";
        this.f267328v = h0Var;
        p32 p32Var = new p32();
        p32Var.set(3, finderUserName);
        p32Var.set(2, Integer.valueOf(i16));
        p32Var.set(1, i4.f235504a.a(4163));
        p32Var.set(4, Integer.valueOf(num != null ? num.intValue() : 0));
        p32Var.set(5, Long.valueOf(l16 != null ? l16.longValue() : 0L));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = p32Var;
        q32 q32Var = new q32();
        q32Var.set(0, new kd());
        kd kdVar = (kd) q32Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = q32Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderliveswitchidentity";
        lVar.f66577d = 4163;
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("init finder_username:");
        sb6.append(p32Var.getString(3));
        sb6.append(",target_alias_role:");
        sb6.append(p32Var.getInteger(2));
        sb6.append(",live_identity:");
        rq0 rq0Var = (rq0) p32Var.getCustom(1);
        sb6.append(rq0Var != null ? Integer.valueOf(rq0Var.getInteger(6)) : null);
        m2.j("Finder.CgiFinderLiveSwitchIdentity", sb6.toString(), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        q32 resp = (q32) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        String str2 = "[onCgiEnd] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread();
        String str3 = this.f267327u;
        m2.j(str3, str2, null);
        h0 h0Var = this.f267328v;
        if (i16 != 0 || i17 != 0) {
            if (h0Var != null) {
                h0Var.a(i16, i17, str);
            }
        } else {
            m2.j(str3, "set finder live alias role:" + this.f267326t, null);
            if (h0Var != null) {
                h0Var.b(resp);
            }
        }
    }

    public /* synthetic */ i0(String str, int i16, Integer num, Long l16, h0 h0Var, int i17, kotlin.jvm.internal.i iVar) {
        this(str, i16, (i17 & 4) != 0 ? null : num, (i17 & 8) != 0 ? null : l16, h0Var);
    }
}
