package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class bm5 extends df5 {

    /* renamed from: d */
    public g8 f395723d;

    /* renamed from: e */
    public String f395724e;

    /* renamed from: f */
    public int f395725f;

    /* renamed from: g */
    public String f395726g;

    /* renamed from: h */
    public int f395727h;

    /* renamed from: i */
    public String f395728i;

    /* renamed from: m */
    public String f395729m;

    /* renamed from: n */
    public int f395730n;

    /* renamed from: o */
    public int f395731o;

    /* renamed from: p */
    public int f395732p;

    /* renamed from: q */
    public int f395733q;

    /* renamed from: r */
    public String f395734r;

    public com.tencent.mm.modelbase.i b() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 222;
        lVar.f66576c = "/cgi-bin/micromsg-bin/sendappmsg";
        lVar.f66574a = this;
        lVar.f66575b = new cm5();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
        iVar.k(oVarA);
        return iVar;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bm5)) {
            return false;
        }
        bm5 bm5Var = (bm5) fVar;
        return oy0.f.a(this.BaseRequest, bm5Var.BaseRequest) && oy0.f.a(this.f395723d, bm5Var.f395723d) && oy0.f.a(this.f395724e, bm5Var.f395724e) && oy0.f.a(Integer.valueOf(this.f395725f), Integer.valueOf(bm5Var.f395725f)) && oy0.f.a(this.f395726g, bm5Var.f395726g) && oy0.f.a(Integer.valueOf(this.f395727h), Integer.valueOf(bm5Var.f395727h)) && oy0.f.a(this.f395728i, bm5Var.f395728i) && oy0.f.a(this.f395729m, bm5Var.f395729m) && oy0.f.a(Integer.valueOf(this.f395730n), Integer.valueOf(bm5Var.f395730n)) && oy0.f.a(Integer.valueOf(this.f395731o), Integer.valueOf(bm5Var.f395731o)) && oy0.f.a(Integer.valueOf(this.f395732p), Integer.valueOf(bm5Var.f395732p)) && oy0.f.a(Integer.valueOf(this.f395733q), Integer.valueOf(bm5Var.f395733q)) && oy0.f.a(this.f395734r, bm5Var.f395734r);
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
            g8 g8Var = this.f395723d;
            if (g8Var != null) {
                aVar.i(2, g8Var.computeSize());
                this.f395723d.writeFields(aVar);
            }
            String str = this.f395724e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f395725f);
            String str2 = this.f395726g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f395727h);
            String str3 = this.f395728i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f395729m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            aVar.e(9, this.f395730n);
            aVar.e(10, this.f395731o);
            aVar.e(11, this.f395732p);
            aVar.e(12, this.f395733q);
            String str5 = this.f395734r;
            if (str5 == null) {
                return 0;
            }
            aVar.j(13, str5);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            g8 g8Var2 = this.f395723d;
            if (g8Var2 != null) {
                i17 += gl5.a.i(2, g8Var2.computeSize());
            }
            String str6 = this.f395724e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            int iE = i17 + gl5.a.e(4, this.f395725f);
            String str7 = this.f395726g;
            if (str7 != null) {
                iE += gl5.a.j(5, str7);
            }
            int iE2 = iE + gl5.a.e(6, this.f395727h);
            String str8 = this.f395728i;
            if (str8 != null) {
                iE2 += gl5.a.j(7, str8);
            }
            String str9 = this.f395729m;
            if (str9 != null) {
                iE2 += gl5.a.j(8, str9);
            }
            int iE3 = iE2 + gl5.a.e(9, this.f395730n) + gl5.a.e(10, this.f395731o) + gl5.a.e(11, this.f395732p) + gl5.a.e(12, this.f395733q);
            String str10 = this.f395734r;
            return str10 != null ? iE3 + gl5.a.j(13, str10) : iE3;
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
        bm5 bm5Var = (bm5) objArr[1];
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
                    bm5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    g8 g8Var3 = new g8();
                    if (bArr2 != null && bArr2.length > 0) {
                        g8Var3.parseFrom(bArr2);
                    }
                    bm5Var.f395723d = g8Var3;
                }
                return 0;
            case 3:
                bm5Var.f395724e = aVar3.k(iIntValue);
                return 0;
            case 4:
                bm5Var.f395725f = aVar3.g(iIntValue);
                return 0;
            case 5:
                bm5Var.f395726g = aVar3.k(iIntValue);
                return 0;
            case 6:
                bm5Var.f395727h = aVar3.g(iIntValue);
                return 0;
            case 7:
                bm5Var.f395728i = aVar3.k(iIntValue);
                return 0;
            case 8:
                bm5Var.f395729m = aVar3.k(iIntValue);
                return 0;
            case 9:
                bm5Var.f395730n = aVar3.g(iIntValue);
                return 0;
            case 10:
                bm5Var.f395731o = aVar3.g(iIntValue);
                return 0;
            case 11:
                bm5Var.f395732p = aVar3.g(iIntValue);
                return 0;
            case 12:
                bm5Var.f395733q = aVar3.g(iIntValue);
                return 0;
            case 13:
                bm5Var.f395734r = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
