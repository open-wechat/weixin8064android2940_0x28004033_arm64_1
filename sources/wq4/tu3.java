package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class tu3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f411059d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public int f411060e;

    /* renamed from: f, reason: collision with root package name */
    public int f411061f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f411062g;

    static {
        new tu3();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tu3)) {
            return false;
        }
        tu3 tu3Var = (tu3) fVar;
        return oy0.f.a(this.BaseResponse, tu3Var.BaseResponse) && oy0.f.a(this.f411059d, tu3Var.f411059d) && oy0.f.a(Integer.valueOf(this.f411060e), Integer.valueOf(tu3Var.f411060e)) && oy0.f.a(Integer.valueOf(this.f411061f), Integer.valueOf(tu3Var.f411061f)) && oy0.f.a(Boolean.valueOf(this.f411062g), Boolean.valueOf(tu3Var.f411062g));
    }

    @Override // wq4.yf5, wq4.mo3
    public kd getBaseResponse() {
        return this.BaseResponse;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new tu3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f411059d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            aVar.e(3, this.f411060e);
            aVar.e(4, this.f411061f);
            aVar.a(5, this.f411062g);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList) + gl5.a.e(3, this.f411060e) + gl5.a.e(4, this.f411061f) + gl5.a.a(5, this.f411062g);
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
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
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
                this.f411060e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue == 4) {
                this.f411061f = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            this.f411062g = aVar3.c(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            pu3 pu3Var = new pu3();
            if (bArr2 != null && bArr2.length > 0) {
                pu3Var.parseFrom(bArr2);
            }
            linkedList.add(pu3Var);
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (tu3) super.parseFrom(bArr);
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(kd kdVar) {
        this.BaseResponse = kdVar;
        return this;
    }
}
