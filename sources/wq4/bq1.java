package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class bq1 extends df5 {

    /* renamed from: d */
    public rq0 f395817d;

    /* renamed from: e */
    public String f395818e;

    /* renamed from: f */
    public long f395819f;

    /* renamed from: g */
    public long f395820g;

    /* renamed from: h */
    public String f395821h;

    /* renamed from: i */
    public com.tencent.mm.protobuf.g f395822i;

    /* renamed from: m */
    public int f395823m;

    /* renamed from: n */
    public String f395824n;

    public com.tencent.mm.modelbase.i b() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 18826;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderlivektvgetsongplayinfo";
        lVar.f66574a = this;
        lVar.f66575b = new cq1();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVarAa = ((q42.e) ((pp2.b5) bv4.n0.c(pp2.b5.class))).aa();
        iVarAa.k(oVarA);
        return iVarAa;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bq1)) {
            return false;
        }
        bq1 bq1Var = (bq1) fVar;
        return oy0.f.a(this.BaseRequest, bq1Var.BaseRequest) && oy0.f.a(this.f395817d, bq1Var.f395817d) && oy0.f.a(this.f395818e, bq1Var.f395818e) && oy0.f.a(Long.valueOf(this.f395819f), Long.valueOf(bq1Var.f395819f)) && oy0.f.a(Long.valueOf(this.f395820g), Long.valueOf(bq1Var.f395820g)) && oy0.f.a(this.f395821h, bq1Var.f395821h) && oy0.f.a(this.f395822i, bq1Var.f395822i) && oy0.f.a(Integer.valueOf(this.f395823m), Integer.valueOf(bq1Var.f395823m)) && oy0.f.a(this.f395824n, bq1Var.f395824n);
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
            rq0 rq0Var = this.f395817d;
            if (rq0Var != null) {
                aVar.i(2, rq0Var.computeSize());
                this.f395817d.writeFields(aVar);
            }
            String str = this.f395818e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.h(4, this.f395819f);
            aVar.h(5, this.f395820g);
            String str2 = this.f395821h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f395822i;
            if (gVar != null) {
                aVar.b(7, gVar);
            }
            aVar.e(8, this.f395823m);
            String str3 = this.f395824n;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            rq0 rq0Var2 = this.f395817d;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(2, rq0Var2.computeSize());
            }
            String str4 = this.f395818e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            int iH = i17 + gl5.a.h(4, this.f395819f) + gl5.a.h(5, this.f395820g);
            String str5 = this.f395821h;
            if (str5 != null) {
                iH += gl5.a.j(6, str5);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f395822i;
            if (gVar2 != null) {
                iH += gl5.a.b(7, gVar2);
            }
            int iE = iH + gl5.a.e(8, this.f395823m);
            String str6 = this.f395824n;
            return str6 != null ? iE + gl5.a.j(9, str6) : iE;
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
        bq1 bq1Var = (bq1) objArr[1];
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
                    bq1Var.BaseRequest = jdVar3;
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
                    bq1Var.f395817d = rq0Var3;
                }
                return 0;
            case 3:
                bq1Var.f395818e = aVar3.k(iIntValue);
                return 0;
            case 4:
                bq1Var.f395819f = aVar3.i(iIntValue);
                return 0;
            case 5:
                bq1Var.f395820g = aVar3.i(iIntValue);
                return 0;
            case 6:
                bq1Var.f395821h = aVar3.k(iIntValue);
                return 0;
            case 7:
                bq1Var.f395822i = aVar3.d(iIntValue);
                return 0;
            case 8:
                bq1Var.f395823m = aVar3.g(iIntValue);
                return 0;
            case 9:
                bq1Var.f395824n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
