package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class c55 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f396174d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f396175e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f396176f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f396177g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public int f396178h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c55)) {
            return false;
        }
        c55 c55Var = (c55) fVar;
        return oy0.f.a(this.BaseResponse, c55Var.BaseResponse) && oy0.f.a(Boolean.valueOf(this.f396174d), Boolean.valueOf(c55Var.f396174d)) && oy0.f.a(this.f396175e, c55Var.f396175e) && oy0.f.a(this.f396176f, c55Var.f396176f) && oy0.f.a(this.f396177g, c55Var.f396177g) && oy0.f.a(Integer.valueOf(this.f396178h), Integer.valueOf(c55Var.f396178h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f396177g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.a(2, this.f396174d);
            com.tencent.mm.protobuf.g gVar = this.f396175e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f396176f;
            if (gVar2 != null) {
                aVar.b(4, gVar2);
            }
            aVar.g(5, 8, linkedList);
            aVar.e(6, this.f396178h);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.a(2, this.f396174d);
            com.tencent.mm.protobuf.g gVar3 = this.f396175e;
            if (gVar3 != null) {
                i17 += gl5.a.b(3, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f396176f;
            if (gVar4 != null) {
                i17 += gl5.a.b(4, gVar4);
            }
            return i17 + gl5.a.g(5, 8, linkedList) + gl5.a.e(6, this.f396178h);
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
        c55 c55Var = (c55) objArr[1];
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
                    c55Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                c55Var.f396174d = aVar3.c(iIntValue);
                return 0;
            case 3:
                c55Var.f396175e = aVar3.d(iIntValue);
                return 0;
            case 4:
                c55Var.f396176f = aVar3.d(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    va vaVar = new va();
                    if (bArr3 != null && bArr3.length > 0) {
                        vaVar.parseFrom(bArr3);
                    }
                    c55Var.f396177g.add(vaVar);
                }
                return 0;
            case 6:
                c55Var.f396178h = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
