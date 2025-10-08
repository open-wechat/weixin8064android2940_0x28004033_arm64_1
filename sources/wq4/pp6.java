package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class pp6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f407558d;

    /* renamed from: e, reason: collision with root package name */
    public long f407559e;

    /* renamed from: f, reason: collision with root package name */
    public int f407560f;

    /* renamed from: g, reason: collision with root package name */
    public long f407561g;

    /* renamed from: h, reason: collision with root package name */
    public int f407562h;

    /* renamed from: i, reason: collision with root package name */
    public int f407563i;

    /* renamed from: m, reason: collision with root package name */
    public int f407564m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pp6)) {
            return false;
        }
        pp6 pp6Var = (pp6) fVar;
        return oy0.f.a(this.BaseRequest, pp6Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f407558d), Integer.valueOf(pp6Var.f407558d)) && oy0.f.a(Long.valueOf(this.f407559e), Long.valueOf(pp6Var.f407559e)) && oy0.f.a(Integer.valueOf(this.f407560f), Integer.valueOf(pp6Var.f407560f)) && oy0.f.a(Long.valueOf(this.f407561g), Long.valueOf(pp6Var.f407561g)) && oy0.f.a(Integer.valueOf(this.f407562h), Integer.valueOf(pp6Var.f407562h)) && oy0.f.a(Integer.valueOf(this.f407563i), Integer.valueOf(pp6Var.f407563i)) && oy0.f.a(Integer.valueOf(this.f407564m), Integer.valueOf(pp6Var.f407564m));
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
            aVar.e(2, this.f407558d);
            aVar.h(3, this.f407559e);
            aVar.e(4, this.f407560f);
            aVar.h(5, this.f407561g);
            aVar.e(6, this.f407562h);
            aVar.e(7, this.f407563i);
            aVar.e(8, this.f407564m);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            return (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f407558d) + gl5.a.h(3, this.f407559e) + gl5.a.e(4, this.f407560f) + gl5.a.h(5, this.f407561g) + gl5.a.e(6, this.f407562h) + gl5.a.e(7, this.f407563i) + gl5.a.e(8, this.f407564m);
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
        pp6 pp6Var = (pp6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    pp6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                pp6Var.f407558d = aVar3.g(iIntValue);
                return 0;
            case 3:
                pp6Var.f407559e = aVar3.i(iIntValue);
                return 0;
            case 4:
                pp6Var.f407560f = aVar3.g(iIntValue);
                return 0;
            case 5:
                pp6Var.f407561g = aVar3.i(iIntValue);
                return 0;
            case 6:
                pp6Var.f407562h = aVar3.g(iIntValue);
                return 0;
            case 7:
                pp6Var.f407563i = aVar3.g(iIntValue);
                return 0;
            case 8:
                pp6Var.f407564m = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
