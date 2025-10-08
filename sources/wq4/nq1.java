package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class nq1 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public rq0 f405913d;

    /* renamed from: e, reason: collision with root package name */
    public String f405914e;

    /* renamed from: f, reason: collision with root package name */
    public long f405915f;

    /* renamed from: g, reason: collision with root package name */
    public long f405916g;

    /* renamed from: h, reason: collision with root package name */
    public String f405917h;

    /* renamed from: i, reason: collision with root package name */
    public String f405918i;

    /* renamed from: m, reason: collision with root package name */
    public String f405919m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f405920n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f405921o;

    /* renamed from: p, reason: collision with root package name */
    public int f405922p;

    /* renamed from: q, reason: collision with root package name */
    public long f405923q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nq1)) {
            return false;
        }
        nq1 nq1Var = (nq1) fVar;
        return oy0.f.a(this.BaseRequest, nq1Var.BaseRequest) && oy0.f.a(this.f405913d, nq1Var.f405913d) && oy0.f.a(this.f405914e, nq1Var.f405914e) && oy0.f.a(Long.valueOf(this.f405915f), Long.valueOf(nq1Var.f405915f)) && oy0.f.a(Long.valueOf(this.f405916g), Long.valueOf(nq1Var.f405916g)) && oy0.f.a(this.f405917h, nq1Var.f405917h) && oy0.f.a(this.f405918i, nq1Var.f405918i) && oy0.f.a(this.f405919m, nq1Var.f405919m) && oy0.f.a(this.f405920n, nq1Var.f405920n) && oy0.f.a(this.f405921o, nq1Var.f405921o) && oy0.f.a(Integer.valueOf(this.f405922p), Integer.valueOf(nq1Var.f405922p)) && oy0.f.a(Long.valueOf(this.f405923q), Long.valueOf(nq1Var.f405923q));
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
            rq0 rq0Var = this.f405913d;
            if (rq0Var != null) {
                aVar.i(2, rq0Var.computeSize());
                this.f405913d.writeFields(aVar);
            }
            String str = this.f405914e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.h(4, this.f405915f);
            aVar.h(5, this.f405916g);
            String str2 = this.f405917h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f405918i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f405919m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            com.tencent.mm.protobuf.g gVar = this.f405920n;
            if (gVar != null) {
                aVar.b(9, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f405921o;
            if (gVar2 != null) {
                aVar.b(10, gVar2);
            }
            aVar.e(11, this.f405922p);
            aVar.h(12, this.f405923q);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            rq0 rq0Var2 = this.f405913d;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(2, rq0Var2.computeSize());
            }
            String str5 = this.f405914e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iH = i17 + gl5.a.h(4, this.f405915f) + gl5.a.h(5, this.f405916g);
            String str6 = this.f405917h;
            if (str6 != null) {
                iH += gl5.a.j(6, str6);
            }
            String str7 = this.f405918i;
            if (str7 != null) {
                iH += gl5.a.j(7, str7);
            }
            String str8 = this.f405919m;
            if (str8 != null) {
                iH += gl5.a.j(8, str8);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f405920n;
            if (gVar3 != null) {
                iH += gl5.a.b(9, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f405921o;
            if (gVar4 != null) {
                iH += gl5.a.b(10, gVar4);
            }
            return iH + gl5.a.e(11, this.f405922p) + gl5.a.h(12, this.f405923q);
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
        nq1 nq1Var = (nq1) objArr[1];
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
                    nq1Var.BaseRequest = jdVar3;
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
                    nq1Var.f405913d = rq0Var3;
                }
                return 0;
            case 3:
                nq1Var.f405914e = aVar3.k(iIntValue);
                return 0;
            case 4:
                nq1Var.f405915f = aVar3.i(iIntValue);
                return 0;
            case 5:
                nq1Var.f405916g = aVar3.i(iIntValue);
                return 0;
            case 6:
                nq1Var.f405917h = aVar3.k(iIntValue);
                return 0;
            case 7:
                nq1Var.f405918i = aVar3.k(iIntValue);
                return 0;
            case 8:
                nq1Var.f405919m = aVar3.k(iIntValue);
                return 0;
            case 9:
                nq1Var.f405920n = aVar3.d(iIntValue);
                return 0;
            case 10:
                nq1Var.f405921o = aVar3.d(iIntValue);
                return 0;
            case 11:
                nq1Var.f405922p = aVar3.g(iIntValue);
                return 0;
            case 12:
                nq1Var.f405923q = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
