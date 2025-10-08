package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class es2 extends df5 {

    /* renamed from: d */
    public rq0 f398457d;

    /* renamed from: e */
    public long f398458e;

    /* renamed from: f */
    public String f398459f;

    /* renamed from: g */
    public String f398460g;

    /* renamed from: h */
    public String f398461h;

    /* renamed from: i */
    public long f398462i;

    /* renamed from: m */
    public int f398463m;

    /* renamed from: n */
    public int f398464n;

    /* renamed from: o */
    public String f398465o;

    /* renamed from: p */
    public com.tencent.mm.protobuf.g f398466p;

    /* renamed from: q */
    public int f398467q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof es2)) {
            return false;
        }
        es2 es2Var = (es2) fVar;
        return oy0.f.a(this.BaseRequest, es2Var.BaseRequest) && oy0.f.a(this.f398457d, es2Var.f398457d) && oy0.f.a(Long.valueOf(this.f398458e), Long.valueOf(es2Var.f398458e)) && oy0.f.a(this.f398459f, es2Var.f398459f) && oy0.f.a(this.f398460g, es2Var.f398460g) && oy0.f.a(this.f398461h, es2Var.f398461h) && oy0.f.a(Long.valueOf(this.f398462i), Long.valueOf(es2Var.f398462i)) && oy0.f.a(Integer.valueOf(this.f398463m), Integer.valueOf(es2Var.f398463m)) && oy0.f.a(Integer.valueOf(this.f398464n), Integer.valueOf(es2Var.f398464n)) && oy0.f.a(this.f398465o, es2Var.f398465o) && oy0.f.a(this.f398466p, es2Var.f398466p) && oy0.f.a(Integer.valueOf(this.f398467q), Integer.valueOf(es2Var.f398467q));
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
            rq0 rq0Var = this.f398457d;
            if (rq0Var != null) {
                aVar.i(2, rq0Var.computeSize());
                this.f398457d.writeFields(aVar);
            }
            aVar.h(3, this.f398458e);
            String str = this.f398459f;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f398460g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f398461h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            aVar.h(7, this.f398462i);
            aVar.e(8, this.f398463m);
            aVar.e(9, this.f398464n);
            String str4 = this.f398465o;
            if (str4 != null) {
                aVar.j(10, str4);
            }
            com.tencent.mm.protobuf.g gVar = this.f398466p;
            if (gVar != null) {
                aVar.b(100, gVar);
            }
            aVar.e(101, this.f398467q);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            rq0 rq0Var2 = this.f398457d;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(2, rq0Var2.computeSize());
            }
            int iH = i17 + gl5.a.h(3, this.f398458e);
            String str5 = this.f398459f;
            if (str5 != null) {
                iH += gl5.a.j(4, str5);
            }
            String str6 = this.f398460g;
            if (str6 != null) {
                iH += gl5.a.j(5, str6);
            }
            String str7 = this.f398461h;
            if (str7 != null) {
                iH += gl5.a.j(6, str7);
            }
            int iH2 = iH + gl5.a.h(7, this.f398462i) + gl5.a.e(8, this.f398463m) + gl5.a.e(9, this.f398464n);
            String str8 = this.f398465o;
            if (str8 != null) {
                iH2 += gl5.a.j(10, str8);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f398466p;
            if (gVar2 != null) {
                iH2 += gl5.a.b(100, gVar2);
            }
            return iH2 + gl5.a.e(101, this.f398467q);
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
        es2 es2Var = (es2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 100) {
            es2Var.f398466p = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 101) {
            es2Var.f398467q = aVar3.g(iIntValue);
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
                    es2Var.BaseRequest = jdVar3;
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
                    es2Var.f398457d = rq0Var3;
                }
                return 0;
            case 3:
                es2Var.f398458e = aVar3.i(iIntValue);
                return 0;
            case 4:
                es2Var.f398459f = aVar3.k(iIntValue);
                return 0;
            case 5:
                es2Var.f398460g = aVar3.k(iIntValue);
                return 0;
            case 6:
                es2Var.f398461h = aVar3.k(iIntValue);
                return 0;
            case 7:
                es2Var.f398462i = aVar3.i(iIntValue);
                return 0;
            case 8:
                es2Var.f398463m = aVar3.g(iIntValue);
                return 0;
            case 9:
                es2Var.f398464n = aVar3.g(iIntValue);
                return 0;
            case 10:
                es2Var.f398465o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
