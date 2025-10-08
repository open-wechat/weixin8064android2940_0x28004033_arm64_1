package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class hj extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f400818d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f400819e;

    /* renamed from: f, reason: collision with root package name */
    public int f400820f;

    /* renamed from: g, reason: collision with root package name */
    public int f400821g;

    /* renamed from: h, reason: collision with root package name */
    public int f400822h;

    /* renamed from: i, reason: collision with root package name */
    public int f400823i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hj)) {
            return false;
        }
        hj hjVar = (hj) fVar;
        return oy0.f.a(this.BaseResponse, hjVar.BaseResponse) && oy0.f.a(this.f400818d, hjVar.f400818d) && oy0.f.a(this.f400819e, hjVar.f400819e) && oy0.f.a(Integer.valueOf(this.f400820f), Integer.valueOf(hjVar.f400820f)) && oy0.f.a(Integer.valueOf(this.f400821g), Integer.valueOf(hjVar.f400821g)) && oy0.f.a(Integer.valueOf(this.f400822h), Integer.valueOf(hjVar.f400822h)) && oy0.f.a(Integer.valueOf(this.f400823i), Integer.valueOf(hjVar.f400823i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f400818d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f400819e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            aVar.e(4, this.f400820f);
            aVar.e(5, this.f400821g);
            aVar.e(7, this.f400822h);
            aVar.e(8, this.f400823i);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
            com.tencent.mm.protobuf.g gVar2 = this.f400819e;
            if (gVar2 != null) {
                i17 += gl5.a.b(3, gVar2);
            }
            return i17 + gl5.a.e(4, this.f400820f) + gl5.a.e(5, this.f400821g) + gl5.a.e(7, this.f400822h) + gl5.a.e(8, this.f400823i);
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
        hj hjVar = (hj) objArr[1];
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
                    hjVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    cj cjVar = new cj();
                    if (bArr3 != null && bArr3.length > 0) {
                        cjVar.parseFrom(bArr3);
                    }
                    hjVar.f400818d.add(cjVar);
                }
                return 0;
            case 3:
                hjVar.f400819e = aVar3.d(iIntValue);
                return 0;
            case 4:
                hjVar.f400820f = aVar3.g(iIntValue);
                return 0;
            case 5:
                hjVar.f400821g = aVar3.g(iIntValue);
                return 0;
            case 6:
            default:
                return -1;
            case 7:
                hjVar.f400822h = aVar3.g(iIntValue);
                return 0;
            case 8:
                hjVar.f400823i = aVar3.g(iIntValue);
                return 0;
        }
    }
}
