package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class zq5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f416339d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f416340e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f416341f;

    /* renamed from: g, reason: collision with root package name */
    public int f416342g;

    /* renamed from: h, reason: collision with root package name */
    public int f416343h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zq5)) {
            return false;
        }
        zq5 zq5Var = (zq5) fVar;
        return oy0.f.a(this.BaseResponse, zq5Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f416339d), Integer.valueOf(zq5Var.f416339d)) && oy0.f.a(this.f416340e, zq5Var.f416340e) && oy0.f.a(this.f416341f, zq5Var.f416341f) && oy0.f.a(Integer.valueOf(this.f416342g), Integer.valueOf(zq5Var.f416342g)) && oy0.f.a(Integer.valueOf(this.f416343h), Integer.valueOf(zq5Var.f416343h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f416340e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f416339d);
            aVar.g(3, 8, linkedList);
            String str = this.f416341f;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f416342g);
            aVar.e(6, this.f416343h);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f416339d) + gl5.a.g(3, 8, linkedList);
            String str2 = this.f416341f;
            if (str2 != null) {
                i17 += gl5.a.j(4, str2);
            }
            return i17 + gl5.a.e(5, this.f416342g) + gl5.a.e(6, this.f416343h);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        zq5 zq5Var = (zq5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    zq5Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                zq5Var.f416339d = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    xq5 xq5Var = new xq5();
                    if (bArr3 != null && bArr3.length > 0) {
                        xq5Var.parseFrom(bArr3);
                    }
                    zq5Var.f416340e.add(xq5Var);
                }
                return 0;
            case 4:
                zq5Var.f416341f = aVar3.k(iIntValue);
                return 0;
            case 5:
                zq5Var.f416342g = aVar3.g(iIntValue);
                return 0;
            case 6:
                zq5Var.f416343h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
