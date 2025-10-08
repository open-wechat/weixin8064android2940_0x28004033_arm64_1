package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class f95 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f398890d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public String f398891e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f398892f;

    /* renamed from: g, reason: collision with root package name */
    public long f398893g;

    static {
        new f95();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f95)) {
            return false;
        }
        f95 f95Var = (f95) fVar;
        return oy0.f.a(this.BaseResponse, f95Var.BaseResponse) && oy0.f.a(this.f398890d, f95Var.f398890d) && oy0.f.a(this.f398891e, f95Var.f398891e) && oy0.f.a(this.f398892f, f95Var.f398892f) && oy0.f.a(Long.valueOf(this.f398893g), Long.valueOf(f95Var.f398893g));
    }

    @Override // wq4.yf5, wq4.mo3
    public kd getBaseResponse() {
        return this.BaseResponse;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new f95();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398890d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            String str = this.f398891e;
            if (str != null) {
                aVar.j(3, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f398892f;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            aVar.h(5, this.f398893g);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
            String str2 = this.f398891e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f398892f;
            if (gVar2 != null) {
                i17 += gl5.a.b(4, gVar2);
            }
            return i17 + gl5.a.h(5, this.f398893g);
        }
        if (i16 == 2) {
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
        if (iIntValue == 1) {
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
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f398891e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 4) {
                this.f398892f = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            this.f398893g = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            x85 x85Var = new x85();
            if (bArr2 != null && bArr2.length > 0) {
                x85Var.parseFrom(bArr2);
            }
            linkedList.add(x85Var);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (f95) super.parseFrom(bArr);
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(kd kdVar) {
        this.BaseResponse = kdVar;
        return this;
    }
}
