package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class vs2 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f412782d;

    /* renamed from: e, reason: collision with root package name */
    public rq0 f412783e;

    /* renamed from: f, reason: collision with root package name */
    public int f412784f;

    /* renamed from: g, reason: collision with root package name */
    public int f412785g;

    /* renamed from: h, reason: collision with root package name */
    public String f412786h;

    /* renamed from: i, reason: collision with root package name */
    public int f412787i;

    /* renamed from: m, reason: collision with root package name */
    public String f412788m;

    /* renamed from: n, reason: collision with root package name */
    public String f412789n;

    /* renamed from: o, reason: collision with root package name */
    public long f412790o;

    /* renamed from: p, reason: collision with root package name */
    public bt2 f412791p;

    /* renamed from: q, reason: collision with root package name */
    public int f412792q;

    /* renamed from: r, reason: collision with root package name */
    public String f412793r;

    public com.tencent.mm.modelbase.i b() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 9037;
        lVar.f66576c = "/cgi-bin/micromsg-bin/finderuserpageheader";
        lVar.f66574a = this;
        lVar.f66575b = new ws2();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVarAa = ((q42.e) ((pp2.b5) bv4.n0.c(pp2.b5.class))).aa();
        iVarAa.k(oVarA);
        return iVarAa;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vs2)) {
            return false;
        }
        vs2 vs2Var = (vs2) fVar;
        return oy0.f.a(this.BaseRequest, vs2Var.BaseRequest) && oy0.f.a(this.f412782d, vs2Var.f412782d) && oy0.f.a(this.f412783e, vs2Var.f412783e) && oy0.f.a(Integer.valueOf(this.f412784f), Integer.valueOf(vs2Var.f412784f)) && oy0.f.a(Integer.valueOf(this.f412785g), Integer.valueOf(vs2Var.f412785g)) && oy0.f.a(this.f412786h, vs2Var.f412786h) && oy0.f.a(Integer.valueOf(this.f412787i), Integer.valueOf(vs2Var.f412787i)) && oy0.f.a(this.f412788m, vs2Var.f412788m) && oy0.f.a(this.f412789n, vs2Var.f412789n) && oy0.f.a(Long.valueOf(this.f412790o), Long.valueOf(vs2Var.f412790o)) && oy0.f.a(this.f412791p, vs2Var.f412791p) && oy0.f.a(Integer.valueOf(this.f412792q), Integer.valueOf(vs2Var.f412792q)) && oy0.f.a(this.f412793r, vs2Var.f412793r);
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
            String str = this.f412782d;
            if (str != null) {
                aVar.j(2, str);
            }
            rq0 rq0Var = this.f412783e;
            if (rq0Var != null) {
                aVar.i(3, rq0Var.computeSize());
                this.f412783e.writeFields(aVar);
            }
            aVar.e(4, this.f412784f);
            aVar.e(5, this.f412785g);
            String str2 = this.f412786h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.e(7, this.f412787i);
            String str3 = this.f412788m;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            String str4 = this.f412789n;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            aVar.h(10, this.f412790o);
            bt2 bt2Var = this.f412791p;
            if (bt2Var != null) {
                aVar.i(11, bt2Var.computeSize());
                this.f412791p.writeFields(aVar);
            }
            aVar.e(12, this.f412792q);
            String str5 = this.f412793r;
            if (str5 == null) {
                return 0;
            }
            aVar.j(13, str5);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str6 = this.f412782d;
            if (str6 != null) {
                i17 += gl5.a.j(2, str6);
            }
            rq0 rq0Var2 = this.f412783e;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(3, rq0Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(4, this.f412784f) + gl5.a.e(5, this.f412785g);
            String str7 = this.f412786h;
            if (str7 != null) {
                iE += gl5.a.j(6, str7);
            }
            int iE2 = iE + gl5.a.e(7, this.f412787i);
            String str8 = this.f412788m;
            if (str8 != null) {
                iE2 += gl5.a.j(8, str8);
            }
            String str9 = this.f412789n;
            if (str9 != null) {
                iE2 += gl5.a.j(9, str9);
            }
            int iH = iE2 + gl5.a.h(10, this.f412790o);
            bt2 bt2Var2 = this.f412791p;
            if (bt2Var2 != null) {
                iH += gl5.a.i(11, bt2Var2.computeSize());
            }
            int iE3 = iH + gl5.a.e(12, this.f412792q);
            String str10 = this.f412793r;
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
        vs2 vs2Var = (vs2) objArr[1];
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
                    vs2Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                vs2Var.f412782d = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    rq0 rq0Var3 = new rq0();
                    if (bArr2 != null && bArr2.length > 0) {
                        rq0Var3.parseFrom(bArr2);
                    }
                    vs2Var.f412783e = rq0Var3;
                }
                return 0;
            case 4:
                vs2Var.f412784f = aVar3.g(iIntValue);
                return 0;
            case 5:
                vs2Var.f412785g = aVar3.g(iIntValue);
                return 0;
            case 6:
                vs2Var.f412786h = aVar3.k(iIntValue);
                return 0;
            case 7:
                vs2Var.f412787i = aVar3.g(iIntValue);
                return 0;
            case 8:
                vs2Var.f412788m = aVar3.k(iIntValue);
                return 0;
            case 9:
                vs2Var.f412789n = aVar3.k(iIntValue);
                return 0;
            case 10:
                vs2Var.f412790o = aVar3.i(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    bt2 bt2Var3 = new bt2();
                    if (bArr3 != null && bArr3.length > 0) {
                        bt2Var3.parseFrom(bArr3);
                    }
                    vs2Var.f412791p = bt2Var3;
                }
                return 0;
            case 12:
                vs2Var.f412792q = aVar3.g(iIntValue);
                return 0;
            case 13:
                vs2Var.f412793r = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
