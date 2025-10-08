package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class cs2 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public rq0 f396728d;

    /* renamed from: e, reason: collision with root package name */
    public String f396729e;

    /* renamed from: f, reason: collision with root package name */
    public String f396730f;

    /* renamed from: g, reason: collision with root package name */
    public long f396731g;

    /* renamed from: h, reason: collision with root package name */
    public long f396732h;

    /* renamed from: i, reason: collision with root package name */
    public long f396733i;

    /* renamed from: m, reason: collision with root package name */
    public long f396734m;

    /* renamed from: n, reason: collision with root package name */
    public int f396735n;

    /* renamed from: o, reason: collision with root package name */
    public int f396736o;

    /* renamed from: p, reason: collision with root package name */
    public int f396737p;

    /* renamed from: q, reason: collision with root package name */
    public String f396738q;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f396739r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cs2)) {
            return false;
        }
        cs2 cs2Var = (cs2) fVar;
        return oy0.f.a(this.BaseRequest, cs2Var.BaseRequest) && oy0.f.a(this.f396728d, cs2Var.f396728d) && oy0.f.a(this.f396729e, cs2Var.f396729e) && oy0.f.a(this.f396730f, cs2Var.f396730f) && oy0.f.a(Long.valueOf(this.f396731g), Long.valueOf(cs2Var.f396731g)) && oy0.f.a(Long.valueOf(this.f396732h), Long.valueOf(cs2Var.f396732h)) && oy0.f.a(Long.valueOf(this.f396733i), Long.valueOf(cs2Var.f396733i)) && oy0.f.a(Long.valueOf(this.f396734m), Long.valueOf(cs2Var.f396734m)) && oy0.f.a(Integer.valueOf(this.f396735n), Integer.valueOf(cs2Var.f396735n)) && oy0.f.a(Integer.valueOf(this.f396736o), Integer.valueOf(cs2Var.f396736o)) && oy0.f.a(Integer.valueOf(this.f396737p), Integer.valueOf(cs2Var.f396737p)) && oy0.f.a(this.f396738q, cs2Var.f396738q) && oy0.f.a(this.f396739r, cs2Var.f396739r);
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
            rq0 rq0Var = this.f396728d;
            if (rq0Var != null) {
                aVar.i(2, rq0Var.computeSize());
                this.f396728d.writeFields(aVar);
            }
            String str = this.f396729e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f396730f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.h(5, this.f396731g);
            aVar.h(6, this.f396732h);
            aVar.h(7, this.f396733i);
            aVar.h(8, this.f396734m);
            aVar.e(9, this.f396735n);
            aVar.e(10, this.f396736o);
            aVar.e(11, this.f396737p);
            String str3 = this.f396738q;
            if (str3 != null) {
                aVar.j(12, str3);
            }
            com.tencent.mm.protobuf.g gVar = this.f396739r;
            if (gVar == null) {
                return 0;
            }
            aVar.b(100, gVar);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            rq0 rq0Var2 = this.f396728d;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(2, rq0Var2.computeSize());
            }
            String str4 = this.f396729e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f396730f;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            int iH = i17 + gl5.a.h(5, this.f396731g) + gl5.a.h(6, this.f396732h) + gl5.a.h(7, this.f396733i) + gl5.a.h(8, this.f396734m) + gl5.a.e(9, this.f396735n) + gl5.a.e(10, this.f396736o) + gl5.a.e(11, this.f396737p);
            String str6 = this.f396738q;
            if (str6 != null) {
                iH += gl5.a.j(12, str6);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f396739r;
            return gVar2 != null ? iH + gl5.a.b(100, gVar2) : iH;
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
        cs2 cs2Var = (cs2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 100) {
            cs2Var.f396739r = aVar3.d(iIntValue);
            return 0;
        }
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
                    cs2Var.BaseRequest = jdVar3;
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
                    cs2Var.f396728d = rq0Var3;
                }
                return 0;
            case 3:
                cs2Var.f396729e = aVar3.k(iIntValue);
                return 0;
            case 4:
                cs2Var.f396730f = aVar3.k(iIntValue);
                return 0;
            case 5:
                cs2Var.f396731g = aVar3.i(iIntValue);
                return 0;
            case 6:
                cs2Var.f396732h = aVar3.i(iIntValue);
                return 0;
            case 7:
                cs2Var.f396733i = aVar3.i(iIntValue);
                return 0;
            case 8:
                cs2Var.f396734m = aVar3.i(iIntValue);
                return 0;
            case 9:
                cs2Var.f396735n = aVar3.g(iIntValue);
                return 0;
            case 10:
                cs2Var.f396736o = aVar3.g(iIntValue);
                return 0;
            case 11:
                cs2Var.f396737p = aVar3.g(iIntValue);
                return 0;
            case 12:
                cs2Var.f396738q = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
