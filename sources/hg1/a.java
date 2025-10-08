package hg1;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes14.dex */
public class a extends i {

    /* renamed from: u */
    public final qg1.y f261304u;

    /* renamed from: v */
    public final qg1.z f261305v;

    /* renamed from: w */
    public final int f261306w;

    /* renamed from: x */
    public final String f261307x;

    /* renamed from: y */
    public final byte[] f261308y;

    /* renamed from: z */
    public final String f261309z;

    public a(String str, String str2, byte[] bArr, String str3, int i16, int i17, boolean z16) {
        qg1.y yVar = new qg1.y();
        this.f261304u = yVar;
        this.f261305v = new qg1.z();
        Integer numValueOf = Integer.valueOf(i17);
        boolean z17 = x8.f182599a;
        m2.j("MicroMsg.BackupAuthScene", "BackupAuthScene init, backupType[%d], stack:%s", numValueOf, new c4());
        yVar.f336877f = new com.tencent.mm.protobuf.g(rj.p.c(str.getBytes(), bArr));
        yVar.f336875d = 0;
        yVar.f336876e = str3;
        yVar.f336878g = i16;
        yVar.f336879h = z16 ? 1 : 0;
        this.f261307x = str2;
        this.f261309z = str3;
        this.f261308y = bArr;
        this.f261306w = i17;
    }

    @Override // hg1.i
    public com.tencent.mm.protobuf.f R() {
        return this.f261304u;
    }

    @Override // hg1.i
    public com.tencent.mm.protobuf.f S() {
        return this.f261305v;
    }

    @Override // hg1.i
    public void U(int i16) {
        qg1.z zVar = this.f261305v;
        int i17 = zVar.f336883e;
        if (i17 != 0) {
            m2.e("MicroMsg.BackupAuthScene", "onSceneEnd errType[%d]", Integer.valueOf(i17));
            N(4, zVar.f336883e, "onSceneEnd status failed");
            zf1.r.a(zf1.n.f444566h, zf1.p.f444582g, "OnHandShake: status fail");
            return;
        }
        String str = zVar.f336884f;
        String str2 = this.f261309z;
        if (!str2.equals(str)) {
            m2.e("MicroMsg.BackupAuthScene", "onSceneEnd not the same id", null);
            zf1.r.a(zf1.n.f444566h, zf1.p.f444582g, "OnHandShake: wrong id");
            N(4, -1, "onSceneEnd not the same id");
            return;
        }
        byte[] bArr = zVar.f336885g.f181696a;
        byte[] bArr2 = this.f261308y;
        String str3 = new String(rj.p.b(bArr, bArr2));
        int length = str3.length();
        String str4 = this.f261307x;
        boolean zEquals = length != str4.length() ? false : str3.equals(str4);
        Boolean boolValueOf = Boolean.valueOf(zEquals);
        qg1.y yVar = this.f261304u;
        m2.j("MicroMsg.BackupAuthScene", "onSceneEnd check ok result[%b], req supportExt:%s, resp supportExt:%s", boolValueOf, Integer.valueOf(yVar.f336880i), Integer.valueOf(zVar.f336888m));
        if (!zEquals) {
            m2.e("MicroMsg.BackupAuthScene", "onSceneEnd check ok failed", null);
            zf1.r.a(zf1.n.f444566h, zf1.p.f444582g, "OnHandShake: wrong ok");
            N(4, -3, "onSceneEnd check ok failed");
            return;
        }
        N(0, 0, "onSceneEnd auth success");
        boolean z16 = (zVar.f336888m & 32) != 0 || (yVar.f336880i & 32) == 0;
        int i18 = this.f261306w;
        if (!z16 && i18 == 1) {
            fg1.c.i().j().getClass();
        }
        if (i18 != 22 || zVar.f336886h >= 3) {
            yVar.f336877f = new com.tencent.mm.protobuf.g(rj.p.c(str4.getBytes(), bArr2));
            yVar.f336875d = 1;
            yVar.f336876e = str2;
            try {
                m2.j("MicroMsg.BackupAuthScene", "directSendAuthOk", null);
                i.X(yVar.toByteArray(), 1, i16);
            } catch (Exception e16) {
                m2.n("MicroMsg.BackupAuthScene", e16, "directSendAuthOk req to bur err.", new Object[0]);
            }
        }
    }

    public void g0(boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, boolean z27) {
        qg1.y yVar = this.f261304u;
        if (z16) {
            yVar.f336880i |= 1;
        }
        if (z17) {
            yVar.f336880i |= 2;
        }
        if (z18) {
            yVar.f336880i |= 4;
        }
        if (z19) {
            yVar.f336880i |= 8;
        }
        if (z26) {
            yVar.f336880i |= 16;
        }
        if (z27) {
            yVar.f336880i |= 32;
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1;
    }
}
