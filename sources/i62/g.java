package i62;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import g32.i4;
import nt0.kc;
import qb2.nc;
import wq4.bo2;
import wq4.cz3;
import wq4.hx3;
import wq4.jy2;
import wq4.kd;
import wq4.lm2;
import wq4.mm2;
import wq4.na4;
import wq4.oh5;
import wq4.ox2;
import wq4.oy3;
import zd2.z0;

/* loaded from: classes3.dex */
public final class g extends qp2.j {

    /* renamed from: x */
    public static final /* synthetic */ int f267317x = 0;

    /* renamed from: t */
    public final String f267318t;

    /* renamed from: u */
    public final f f267319u;

    /* renamed from: v */
    public final int f267320v;

    /* renamed from: w */
    public final na4 f267321w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(long j16, long j17, int i16, String finderUserName, int i17, na4 na4Var, ox2 ox2Var, oy3 oy3Var, cz3 cz3Var, long j18, f fVar, bo2 bo2Var, int i18, kotlin.jvm.internal.i iVar) {
        String str;
        na4 na4Var2;
        ox2 ox2Var2;
        jy2 jy2Var;
        jy2 jy2Var2;
        byte[] bArr;
        super(null, null, 3, null);
        int i19 = (i18 & 16) != 0 ? 0 : i17;
        na4 na4Var3 = (i18 & 32) != 0 ? null : na4Var;
        ox2 ox2Var3 = (i18 & 64) != 0 ? null : ox2Var;
        oy3 oy3Var2 = (i18 & 128) != 0 ? null : oy3Var;
        cz3 cz3Var2 = (i18 & 256) != 0 ? null : cz3Var;
        long j19 = (i18 & 512) != 0 ? -1L : j18;
        bo2 bo2Var2 = (i18 & 2048) != 0 ? null : bo2Var;
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        this.f267318t = "Finder.CgiFinderLiveAnchorStatus";
        this.f267319u = fVar;
        lm2 lm2Var = new lm2();
        this.f267320v = i16;
        this.f267321w = na4Var3;
        lm2Var.set(2, Long.valueOf(j16));
        lm2Var.set(4, Long.valueOf(j17));
        lm2Var.set(5, finderUserName);
        lm2Var.set(1, i4.f235504a.a(6443));
        lm2Var.set(6, Integer.valueOf(i19));
        lm2Var.set(10, bo2Var2);
        hx3 hx3Var = new hx3();
        hx3Var.f401123e = i16;
        hx3Var.f401122d = kc.c();
        if (na4Var3 != null) {
            hx3Var.f401125g = na4Var3;
            str = "Finder.CgiFinderLiveAnchorStatus";
            lm2Var.set(9, Long.valueOf(2 | lm2Var.getLong(9)));
        } else {
            str = "Finder.CgiFinderLiveAnchorStatus";
        }
        if (ox2Var3 != null) {
            hx3Var.f401124f = ox2Var3;
            na4Var2 = na4Var3;
            lm2Var.set(9, Long.valueOf(1 | lm2Var.getLong(9)));
        } else {
            na4Var2 = na4Var3;
        }
        if (oy3Var2 != null) {
            hx3Var.f401126h = oy3Var2;
            lm2Var.set(9, Long.valueOf(lm2Var.getLong(9) | 4));
        }
        if (cz3Var2 != null) {
            hx3Var.f401128m = cz3Var2;
            ox2Var2 = ox2Var3;
            lm2Var.set(9, Long.valueOf(8 | lm2Var.getLong(9)));
        } else {
            ox2Var2 = ox2Var3;
        }
        lm2Var.set(3, com.tencent.mm.protobuf.g.b(hx3Var.toByteArray()));
        lm2Var.set(8, Long.valueOf(j19));
        z0 z0Var = (z0) nc.f334681a.i(z0.class);
        if (z0Var != null && (bArr = z0Var.f444375v) != null) {
            lm2Var.set(11, new com.tencent.mm.protobuf.g(bArr, 0, bArr.length));
        }
        String str2 = str;
        m2.j(str2, "opFlag:".concat(ah0.v.t(j19)), null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = lm2Var;
        mm2 mm2Var = new mm2();
        mm2Var.set(0, new kd());
        kd kdVar = (kd) mm2Var.getCustom(0);
        if (kdVar != null) {
            kdVar.f403045e = new oh5();
        }
        lVar.f66575b = mm2Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/findersetanchorstatus";
        lVar.f66577d = 6443;
        k(lVar.a());
        StringBuilder sb6 = new StringBuilder("init ");
        sb6.append(lm2Var.getLong(2));
        sb6.append(',');
        sb6.append(lm2Var.getString(5));
        sb6.append(',');
        sb6.append(i16);
        sb6.append(',');
        sb6.append(na4Var2 != null ? Long.valueOf(na4Var2.f405535d) : null);
        sb6.append(",LiveLotterySetting:[");
        sb6.append(oy3Var2 != null ? Integer.valueOf(oy3Var2.f406886e) : null);
        sb6.append(',');
        sb6.append(oy3Var2 != null ? Long.valueOf(oy3Var2.f406885d) : null);
        sb6.append("],GameTeamSetting:[");
        ox2 ox2Var4 = ox2Var2;
        sb6.append((ox2Var2 == null || (jy2Var2 = ox2Var4.f406868e) == null) ? null : Integer.valueOf(jy2Var2.getInteger(1)));
        sb6.append(',');
        sb6.append((ox2Var4 == null || (jy2Var = ox2Var4.f406868e) == null) ? null : Integer.valueOf(jy2Var.getInteger(0)));
        sb6.append(',');
        sb6.append(ox2Var4 != null ? Integer.valueOf(ox2Var4.f406867d) : null);
        sb6.append("]\uff0cReplaySetting:[");
        sb6.append(cz3Var2 != null ? Boolean.valueOf(cz3Var2.getBoolean(0)) : null);
        sb6.append(',');
        sb6.append(cz3Var2 != null ? Boolean.valueOf(cz3Var2.getBoolean(1)) : null);
        sb6.append(',');
        sb6.append(cz3Var2 != null ? Boolean.valueOf(cz3Var2.getBoolean(2)) : null);
        sb6.append(',');
        sb6.append(cz3Var2 != null ? Boolean.valueOf(cz3Var2.getBoolean(3)) : null);
        sb6.append(']');
        m2.j(str2, sb6.toString(), null);
    }

    @Override // qp2.j
    public void z(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        mm2 resp = (mm2) fVar;
        kotlin.jvm.internal.o.g(resp, "resp");
        m2.j(this.f267318t, "[onCgiBack] errType=" + i16 + " errCode=" + i17 + " errMsg=" + str + " thread=" + Thread.currentThread(), null);
        int i18 = this.f267320v;
        f fVar2 = this.f267319u;
        if (i16 != 0 || i17 != 0) {
            if (fVar2 != null) {
                fVar2.d(i16, i17, str, i18);
            }
            if (fVar2 != null) {
                fVar2.a(i16, i17, str, this.f267320v, resp);
                return;
            }
            return;
        }
        na4 na4Var = this.f267321w;
        if (fVar2 != null) {
            fVar2.b(i18, na4Var != null ? na4Var.f405535d : 0L);
        }
        if (fVar2 != null) {
            fVar2.c(i18, na4Var != null ? na4Var.f405535d : 0L, resp);
        }
    }
}
