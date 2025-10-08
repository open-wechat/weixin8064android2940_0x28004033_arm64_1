package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class fq1 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public rq0 f399282d;

    /* renamed from: e, reason: collision with root package name */
    public String f399283e;

    /* renamed from: f, reason: collision with root package name */
    public long f399284f;

    /* renamed from: g, reason: collision with root package name */
    public long f399285g;

    /* renamed from: h, reason: collision with root package name */
    public String f399286h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f399287i;

    /* renamed from: m, reason: collision with root package name */
    public int f399288m;

    /* renamed from: n, reason: collision with root package name */
    public int f399289n;

    /* renamed from: o, reason: collision with root package name */
    public sq1 f399290o;

    /* renamed from: p, reason: collision with root package name */
    public hq1 f399291p;

    /* renamed from: q, reason: collision with root package name */
    public xq1 f399292q;

    public com.tencent.mm.modelbase.i b() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 20600;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivektvmodsonglist";
        lVar.f66574a = this;
        lVar.f66575b = new gq1();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVarAa = ((q42.e) ((pp2.b5) bv4.n0.c(pp2.b5.class))).aa();
        iVarAa.k(oVarA);
        return iVarAa;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fq1)) {
            return false;
        }
        fq1 fq1Var = (fq1) fVar;
        return oy0.f.a(this.BaseRequest, fq1Var.BaseRequest) && oy0.f.a(this.f399282d, fq1Var.f399282d) && oy0.f.a(this.f399283e, fq1Var.f399283e) && oy0.f.a(Long.valueOf(this.f399284f), Long.valueOf(fq1Var.f399284f)) && oy0.f.a(Long.valueOf(this.f399285g), Long.valueOf(fq1Var.f399285g)) && oy0.f.a(this.f399286h, fq1Var.f399286h) && oy0.f.a(this.f399287i, fq1Var.f399287i) && oy0.f.a(Integer.valueOf(this.f399288m), Integer.valueOf(fq1Var.f399288m)) && oy0.f.a(Integer.valueOf(this.f399289n), Integer.valueOf(fq1Var.f399289n)) && oy0.f.a(this.f399290o, fq1Var.f399290o) && oy0.f.a(this.f399291p, fq1Var.f399291p) && oy0.f.a(this.f399292q, fq1Var.f399292q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            rq0 rq0Var = this.f399282d;
            if (rq0Var != null) {
                aVar.i(2, rq0Var.computeSize());
                this.f399282d.writeFields(aVar);
            }
            String str = this.f399283e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.h(4, this.f399284f);
            aVar.h(5, this.f399285g);
            String str2 = this.f399286h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f399287i;
            if (gVar != null) {
                aVar.b(7, gVar);
            }
            aVar.e(8, this.f399288m);
            aVar.e(9, this.f399289n);
            sq1 sq1Var = this.f399290o;
            if (sq1Var != null) {
                aVar.i(10, sq1Var.computeSize());
                this.f399290o.writeFields(aVar);
            }
            hq1 hq1Var = this.f399291p;
            if (hq1Var != null) {
                aVar.i(11, hq1Var.computeSize());
                this.f399291p.writeFields(aVar);
            }
            xq1 xq1Var = this.f399292q;
            if (xq1Var != null) {
                aVar.i(12, xq1Var.computeSize());
                this.f399292q.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            rq0 rq0Var2 = this.f399282d;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(2, rq0Var2.computeSize());
            }
            String str3 = this.f399283e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            int iH = i17 + gl5.a.h(4, this.f399284f) + gl5.a.h(5, this.f399285g);
            String str4 = this.f399286h;
            if (str4 != null) {
                iH += gl5.a.j(6, str4);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f399287i;
            if (gVar2 != null) {
                iH += gl5.a.b(7, gVar2);
            }
            int iE = iH + gl5.a.e(8, this.f399288m) + gl5.a.e(9, this.f399289n);
            sq1 sq1Var2 = this.f399290o;
            if (sq1Var2 != null) {
                iE += gl5.a.i(10, sq1Var2.computeSize());
            }
            hq1 hq1Var2 = this.f399291p;
            if (hq1Var2 != null) {
                iE += gl5.a.i(11, hq1Var2.computeSize());
            }
            xq1 xq1Var2 = this.f399292q;
            return xq1Var2 != null ? iE + gl5.a.i(12, xq1Var2.computeSize()) : iE;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!super.populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        fq1 fq1Var = (fq1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    fq1Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    rq0 rq0Var3 = new rq0();
                    if (bArr2 != null && bArr2.length > 0) {
                        rq0Var3.parseFrom(bArr2);
                    }
                    fq1Var.f399282d = rq0Var3;
                }
                return 0;
            case 3:
                fq1Var.f399283e = aVar3.k(iIntValue);
                return 0;
            case 4:
                fq1Var.f399284f = aVar3.i(iIntValue);
                return 0;
            case 5:
                fq1Var.f399285g = aVar3.i(iIntValue);
                return 0;
            case 6:
                fq1Var.f399286h = aVar3.k(iIntValue);
                return 0;
            case 7:
                fq1Var.f399287i = aVar3.d(iIntValue);
                return 0;
            case 8:
                fq1Var.f399288m = aVar3.g(iIntValue);
                return 0;
            case 9:
                fq1Var.f399289n = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    sq1 sq1Var3 = new sq1();
                    if (bArr3 != null && bArr3.length > 0) {
                        sq1Var3.parseFrom(bArr3);
                    }
                    fq1Var.f399290o = sq1Var3;
                }
                return 0;
            case 11:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    hq1 hq1Var3 = new hq1();
                    if (bArr4 != null && bArr4.length > 0) {
                        hq1Var3.parseFrom(bArr4);
                    }
                    fq1Var.f399291p = hq1Var3;
                }
                return 0;
            case 12:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    xq1 xq1Var3 = new xq1();
                    if (bArr5 != null && bArr5.length > 0) {
                        xq1Var3.parseFrom(bArr5);
                    }
                    fq1Var.f399292q = xq1Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
