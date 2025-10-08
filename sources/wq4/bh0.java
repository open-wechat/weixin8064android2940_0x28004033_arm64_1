package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class bh0 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f395555d;

    /* renamed from: e, reason: collision with root package name */
    public long f395556e;

    /* renamed from: f, reason: collision with root package name */
    public int f395557f;

    /* renamed from: g, reason: collision with root package name */
    public int f395558g;

    /* renamed from: i, reason: collision with root package name */
    public int f395560i;

    /* renamed from: m, reason: collision with root package name */
    public int f395561m;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f395559h = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f395562n = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bh0)) {
            return false;
        }
        bh0 bh0Var = (bh0) fVar;
        return oy0.f.a(this.BaseResponse, bh0Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f395555d), Integer.valueOf(bh0Var.f395555d)) && oy0.f.a(Long.valueOf(this.f395556e), Long.valueOf(bh0Var.f395556e)) && oy0.f.a(Integer.valueOf(this.f395557f), Integer.valueOf(bh0Var.f395557f)) && oy0.f.a(Integer.valueOf(this.f395558g), Integer.valueOf(bh0Var.f395558g)) && oy0.f.a(this.f395559h, bh0Var.f395559h) && oy0.f.a(Integer.valueOf(this.f395560i), Integer.valueOf(bh0Var.f395560i)) && oy0.f.a(Integer.valueOf(this.f395561m), Integer.valueOf(bh0Var.f395561m)) && oy0.f.a(this.f395562n, bh0Var.f395562n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395562n;
        LinkedList linkedList2 = this.f395559h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f395555d);
            aVar.h(3, this.f395556e);
            aVar.e(4, this.f395557f);
            aVar.e(5, this.f395558g);
            aVar.g(6, 8, linkedList2);
            aVar.e(7, this.f395560i);
            aVar.e(8, this.f395561m);
            aVar.g(9, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f395555d) + gl5.a.h(3, this.f395556e) + gl5.a.e(4, this.f395557f) + gl5.a.e(5, this.f395558g) + gl5.a.g(6, 8, linkedList2) + gl5.a.e(7, this.f395560i) + gl5.a.e(8, this.f395561m) + gl5.a.g(9, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        bh0 bh0Var = (bh0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    bh0Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                bh0Var.f395555d = aVar3.g(iIntValue);
                return 0;
            case 3:
                bh0Var.f395556e = aVar3.i(iIntValue);
                return 0;
            case 4:
                bh0Var.f395557f = aVar3.g(iIntValue);
                return 0;
            case 5:
                bh0Var.f395558g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    f76 f76Var = new f76();
                    if (bArr3 != null && bArr3.length > 0) {
                        f76Var.parseFrom(bArr3);
                    }
                    bh0Var.f395559h.add(f76Var);
                }
                return 0;
            case 7:
                bh0Var.f395560i = aVar3.g(iIntValue);
                return 0;
            case 8:
                bh0Var.f395561m = aVar3.g(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    e76 e76Var = new e76();
                    if (bArr4 != null && bArr4.length > 0) {
                        e76Var.parseFrom(bArr4);
                    }
                    bh0Var.f395562n.add(e76Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
