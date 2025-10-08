package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class yd extends yf5 {

    /* renamed from: d */
    public int f415111d;

    /* renamed from: f */
    public int f415113f;

    /* renamed from: h */
    public com.tencent.mm.protobuf.g f415115h;

    /* renamed from: m */
    public String f415117m;

    /* renamed from: e */
    public final LinkedList f415112e = new LinkedList();

    /* renamed from: g */
    public final LinkedList f415114g = new LinkedList();

    /* renamed from: i */
    public final LinkedList f415116i = new LinkedList();

    static {
        new yd();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yd)) {
            return false;
        }
        yd ydVar = (yd) fVar;
        return oy0.f.a(this.BaseResponse, ydVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f415111d), Integer.valueOf(ydVar.f415111d)) && oy0.f.a(this.f415112e, ydVar.f415112e) && oy0.f.a(Integer.valueOf(this.f415113f), Integer.valueOf(ydVar.f415113f)) && oy0.f.a(this.f415114g, ydVar.f415114g) && oy0.f.a(this.f415115h, ydVar.f415115h) && oy0.f.a(this.f415116i, ydVar.f415116i) && oy0.f.a(this.f415117m, ydVar.f415117m);
    }

    @Override // wq4.yf5, wq4.mo3
    public kd getBaseResponse() {
        return this.BaseResponse;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new yd();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f415116i;
        LinkedList linkedList2 = this.f415114g;
        LinkedList linkedList3 = this.f415112e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f415111d);
            aVar.g(3, 1, linkedList3);
            aVar.e(4, this.f415113f);
            aVar.g(5, 8, linkedList2);
            com.tencent.mm.protobuf.g gVar = this.f415115h;
            if (gVar != null) {
                aVar.b(6, gVar);
            }
            aVar.g(7, 7, linkedList);
            String str = this.f415117m;
            if (str != null) {
                aVar.j(8, str);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f415111d) + gl5.a.g(3, 1, linkedList3) + gl5.a.e(4, this.f415113f) + gl5.a.g(5, 8, linkedList2);
            com.tencent.mm.protobuf.g gVar2 = this.f415115h;
            if (gVar2 != null) {
                i17 += gl5.a.b(6, gVar2);
            }
            int iG = i17 + gl5.a.g(7, 7, linkedList);
            String str2 = this.f415117m;
            return str2 != null ? iG + gl5.a.j(8, str2) : iG;
        }
        if (i16 == 2) {
            linkedList3.clear();
            linkedList2.clear();
            linkedList.clear();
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    this.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                this.f415111d = aVar3.g(iIntValue);
                return 0;
            case 3:
                linkedList3.add(aVar3.k(iIntValue));
                return 0;
            case 4:
                this.f415113f = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    af0 af0Var = new af0();
                    if (bArr2 != null && bArr2.length > 0) {
                        af0Var.parseFrom(bArr2);
                    }
                    linkedList2.add(af0Var);
                }
                return 0;
            case 6:
                this.f415115h = aVar3.d(iIntValue);
                return 0;
            case 7:
                linkedList.add(Boolean.valueOf(aVar3.c(iIntValue)));
                return 0;
            case 8:
                this.f415117m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (yd) super.parseFrom(bArr);
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(kd kdVar) {
        this.BaseResponse = kdVar;
        return this;
    }
}
