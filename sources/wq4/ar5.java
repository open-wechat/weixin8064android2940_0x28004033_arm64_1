package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class ar5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public nh5 f395045d;

    /* renamed from: e, reason: collision with root package name */
    public int f395046e;

    /* renamed from: f, reason: collision with root package name */
    public int f395047f;

    /* renamed from: g, reason: collision with root package name */
    public float f395048g;

    /* renamed from: h, reason: collision with root package name */
    public int f395049h;

    /* renamed from: i, reason: collision with root package name */
    public int f395050i;

    /* renamed from: m, reason: collision with root package name */
    public float f395051m;

    /* renamed from: n, reason: collision with root package name */
    public float f395052n;

    /* renamed from: o, reason: collision with root package name */
    public int f395053o;

    /* renamed from: p, reason: collision with root package name */
    public int f395054p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ar5)) {
            return false;
        }
        ar5 ar5Var = (ar5) fVar;
        return oy0.f.a(this.BaseRequest, ar5Var.BaseRequest) && oy0.f.a(this.f395045d, ar5Var.f395045d) && oy0.f.a(Integer.valueOf(this.f395046e), Integer.valueOf(ar5Var.f395046e)) && oy0.f.a(Integer.valueOf(this.f395047f), Integer.valueOf(ar5Var.f395047f)) && oy0.f.a(Float.valueOf(this.f395048g), Float.valueOf(ar5Var.f395048g)) && oy0.f.a(Integer.valueOf(this.f395049h), Integer.valueOf(ar5Var.f395049h)) && oy0.f.a(Integer.valueOf(this.f395050i), Integer.valueOf(ar5Var.f395050i)) && oy0.f.a(Float.valueOf(this.f395051m), Float.valueOf(ar5Var.f395051m)) && oy0.f.a(Float.valueOf(this.f395052n), Float.valueOf(ar5Var.f395052n)) && oy0.f.a(Integer.valueOf(this.f395053o), Integer.valueOf(ar5Var.f395053o)) && oy0.f.a(Integer.valueOf(this.f395054p), Integer.valueOf(ar5Var.f395054p));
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
            nh5 nh5Var = this.f395045d;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f395045d.writeFields(aVar);
            }
            aVar.e(3, this.f395046e);
            aVar.e(4, this.f395047f);
            aVar.d(5, this.f395048g);
            aVar.e(6, this.f395049h);
            aVar.e(7, this.f395050i);
            aVar.d(8, this.f395051m);
            aVar.d(9, this.f395052n);
            aVar.e(10, this.f395053o);
            aVar.e(11, this.f395054p);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            nh5 nh5Var2 = this.f395045d;
            if (nh5Var2 != null) {
                i17 += gl5.a.i(2, nh5Var2.computeSize());
            }
            return i17 + gl5.a.e(3, this.f395046e) + gl5.a.e(4, this.f395047f) + gl5.a.d(5, this.f395048g) + gl5.a.e(6, this.f395049h) + gl5.a.e(7, this.f395050i) + gl5.a.d(8, this.f395051m) + gl5.a.d(9, this.f395052n) + gl5.a.e(10, this.f395053o) + gl5.a.e(11, this.f395054p);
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
        ar5 ar5Var = (ar5) objArr[1];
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
                    ar5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var3 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var3.b(bArr2);
                    }
                    ar5Var.f395045d = nh5Var3;
                }
                return 0;
            case 3:
                ar5Var.f395046e = aVar3.g(iIntValue);
                return 0;
            case 4:
                ar5Var.f395047f = aVar3.g(iIntValue);
                return 0;
            case 5:
                ar5Var.f395048g = aVar3.f(iIntValue);
                return 0;
            case 6:
                ar5Var.f395049h = aVar3.g(iIntValue);
                return 0;
            case 7:
                ar5Var.f395050i = aVar3.g(iIntValue);
                return 0;
            case 8:
                ar5Var.f395051m = aVar3.f(iIntValue);
                return 0;
            case 9:
                ar5Var.f395052n = aVar3.f(iIntValue);
                return 0;
            case 10:
                ar5Var.f395053o = aVar3.g(iIntValue);
                return 0;
            case 11:
                ar5Var.f395054p = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
