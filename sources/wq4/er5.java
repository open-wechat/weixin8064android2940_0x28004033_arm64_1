package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class er5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public nh5 f398443d;

    /* renamed from: e, reason: collision with root package name */
    public int f398444e;

    /* renamed from: f, reason: collision with root package name */
    public int f398445f;

    /* renamed from: g, reason: collision with root package name */
    public float f398446g;

    /* renamed from: h, reason: collision with root package name */
    public int f398447h;

    /* renamed from: i, reason: collision with root package name */
    public int f398448i;

    /* renamed from: m, reason: collision with root package name */
    public float f398449m;

    /* renamed from: n, reason: collision with root package name */
    public float f398450n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof er5)) {
            return false;
        }
        er5 er5Var = (er5) fVar;
        return oy0.f.a(this.BaseRequest, er5Var.BaseRequest) && oy0.f.a(this.f398443d, er5Var.f398443d) && oy0.f.a(Integer.valueOf(this.f398444e), Integer.valueOf(er5Var.f398444e)) && oy0.f.a(Integer.valueOf(this.f398445f), Integer.valueOf(er5Var.f398445f)) && oy0.f.a(Float.valueOf(this.f398446g), Float.valueOf(er5Var.f398446g)) && oy0.f.a(Integer.valueOf(this.f398447h), Integer.valueOf(er5Var.f398447h)) && oy0.f.a(Integer.valueOf(this.f398448i), Integer.valueOf(er5Var.f398448i)) && oy0.f.a(Float.valueOf(this.f398449m), Float.valueOf(er5Var.f398449m)) && oy0.f.a(Float.valueOf(this.f398450n), Float.valueOf(er5Var.f398450n));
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
            nh5 nh5Var = this.f398443d;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f398443d.writeFields(aVar);
            }
            aVar.e(3, this.f398444e);
            aVar.e(4, this.f398445f);
            aVar.d(5, this.f398446g);
            aVar.e(6, this.f398447h);
            aVar.e(7, this.f398448i);
            aVar.d(8, this.f398449m);
            aVar.d(9, this.f398450n);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            nh5 nh5Var2 = this.f398443d;
            if (nh5Var2 != null) {
                i17 += gl5.a.i(2, nh5Var2.computeSize());
            }
            return i17 + gl5.a.e(3, this.f398444e) + gl5.a.e(4, this.f398445f) + gl5.a.d(5, this.f398446g) + gl5.a.e(6, this.f398447h) + gl5.a.e(7, this.f398448i) + gl5.a.d(8, this.f398449m) + gl5.a.d(9, this.f398450n);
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
        er5 er5Var = (er5) objArr[1];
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
                    er5Var.BaseRequest = jdVar3;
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
                    er5Var.f398443d = nh5Var3;
                }
                return 0;
            case 3:
                er5Var.f398444e = aVar3.g(iIntValue);
                return 0;
            case 4:
                er5Var.f398445f = aVar3.g(iIntValue);
                return 0;
            case 5:
                er5Var.f398446g = aVar3.f(iIntValue);
                return 0;
            case 6:
                er5Var.f398447h = aVar3.g(iIntValue);
                return 0;
            case 7:
                er5Var.f398448i = aVar3.g(iIntValue);
                return 0;
            case 8:
                er5Var.f398449m = aVar3.f(iIntValue);
                return 0;
            case 9:
                er5Var.f398450n = aVar3.f(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
