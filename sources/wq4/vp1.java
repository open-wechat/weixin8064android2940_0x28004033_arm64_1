package wq4;

import java.util.LinkedList;

/* loaded from: classes3.dex */
public class vp1 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public rq0 f412717d;

    /* renamed from: e, reason: collision with root package name */
    public String f412718e;

    /* renamed from: f, reason: collision with root package name */
    public long f412719f;

    /* renamed from: g, reason: collision with root package name */
    public long f412720g;

    /* renamed from: h, reason: collision with root package name */
    public String f412721h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f412722i;

    /* renamed from: m, reason: collision with root package name */
    public int f412723m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f412724n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vp1)) {
            return false;
        }
        vp1 vp1Var = (vp1) fVar;
        return oy0.f.a(this.BaseRequest, vp1Var.BaseRequest) && oy0.f.a(this.f412717d, vp1Var.f412717d) && oy0.f.a(this.f412718e, vp1Var.f412718e) && oy0.f.a(Long.valueOf(this.f412719f), Long.valueOf(vp1Var.f412719f)) && oy0.f.a(Long.valueOf(this.f412720g), Long.valueOf(vp1Var.f412720g)) && oy0.f.a(this.f412721h, vp1Var.f412721h) && oy0.f.a(this.f412722i, vp1Var.f412722i) && oy0.f.a(Integer.valueOf(this.f412723m), Integer.valueOf(vp1Var.f412723m)) && oy0.f.a(this.f412724n, vp1Var.f412724n);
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
            rq0 rq0Var = this.f412717d;
            if (rq0Var != null) {
                aVar.i(2, rq0Var.computeSize());
                this.f412717d.writeFields(aVar);
            }
            String str = this.f412718e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.h(4, this.f412719f);
            aVar.h(5, this.f412720g);
            String str2 = this.f412721h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f412722i;
            if (gVar != null) {
                aVar.b(7, gVar);
            }
            aVar.e(8, this.f412723m);
            com.tencent.mm.protobuf.g gVar2 = this.f412724n;
            if (gVar2 != null) {
                aVar.b(9, gVar2);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            rq0 rq0Var2 = this.f412717d;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(2, rq0Var2.computeSize());
            }
            String str3 = this.f412718e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            int iH = i17 + gl5.a.h(4, this.f412719f) + gl5.a.h(5, this.f412720g);
            String str4 = this.f412721h;
            if (str4 != null) {
                iH += gl5.a.j(6, str4);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f412722i;
            if (gVar3 != null) {
                iH += gl5.a.b(7, gVar3);
            }
            int iE = iH + gl5.a.e(8, this.f412723m);
            com.tencent.mm.protobuf.g gVar4 = this.f412724n;
            return gVar4 != null ? iE + gl5.a.b(9, gVar4) : iE;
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
        vp1 vp1Var = (vp1) objArr[1];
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
                    vp1Var.BaseRequest = jdVar3;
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
                    vp1Var.f412717d = rq0Var3;
                }
                return 0;
            case 3:
                vp1Var.f412718e = aVar3.k(iIntValue);
                return 0;
            case 4:
                vp1Var.f412719f = aVar3.i(iIntValue);
                return 0;
            case 5:
                vp1Var.f412720g = aVar3.i(iIntValue);
                return 0;
            case 6:
                vp1Var.f412721h = aVar3.k(iIntValue);
                return 0;
            case 7:
                vp1Var.f412722i = aVar3.d(iIntValue);
                return 0;
            case 8:
                vp1Var.f412723m = aVar3.g(iIntValue);
                return 0;
            case 9:
                vp1Var.f412724n = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
