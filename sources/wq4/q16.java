package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class q16 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f407922d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f407923e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public long f407924f;

    /* renamed from: g, reason: collision with root package name */
    public int f407925g;

    /* renamed from: h, reason: collision with root package name */
    public int f407926h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q16)) {
            return false;
        }
        q16 q16Var = (q16) fVar;
        return oy0.f.a(this.BaseResponse, q16Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f407922d), Integer.valueOf(q16Var.f407922d)) && oy0.f.a(this.f407923e, q16Var.f407923e) && oy0.f.a(Long.valueOf(this.f407924f), Long.valueOf(q16Var.f407924f)) && oy0.f.a(Integer.valueOf(this.f407925g), Integer.valueOf(q16Var.f407925g)) && oy0.f.a(Integer.valueOf(this.f407926h), Integer.valueOf(q16Var.f407926h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407923e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f407922d);
            aVar.g(3, 8, linkedList);
            aVar.h(4, this.f407924f);
            aVar.e(5, this.f407925g);
            aVar.e(6, this.f407926h);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f407922d) + gl5.a.g(3, 8, linkedList) + gl5.a.h(4, this.f407924f) + gl5.a.e(5, this.f407925g) + gl5.a.e(6, this.f407926h);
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
        q16 q16Var = (q16) objArr[1];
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
                    q16Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                q16Var.f407922d = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    d26 d26Var = new d26();
                    if (bArr3 != null && bArr3.length > 0) {
                        d26Var.parseFrom(bArr3);
                    }
                    q16Var.f407923e.add(d26Var);
                }
                return 0;
            case 4:
                q16Var.f407924f = aVar3.i(iIntValue);
                return 0;
            case 5:
                q16Var.f407925g = aVar3.g(iIntValue);
                return 0;
            case 6:
                q16Var.f407926h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
