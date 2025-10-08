package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class xe3 extends yf5 {

    /* renamed from: d */
    public int f414239d;

    /* renamed from: e */
    public final LinkedList f414240e = new LinkedList();

    /* renamed from: f */
    public long f414241f;

    static {
        new xe3();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public xe3 parseFrom(byte[] bArr) {
        return (xe3) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xe3)) {
            return false;
        }
        xe3 xe3Var = (xe3) fVar;
        return oy0.f.a(this.BaseResponse, xe3Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f414239d), Integer.valueOf(xe3Var.f414239d)) && oy0.f.a(this.f414240e, xe3Var.f414240e) && oy0.f.a(Long.valueOf(this.f414241f), Long.valueOf(xe3Var.f414241f));
    }

    @Override // wq4.yf5, wq4.mo3
    public kd getBaseResponse() {
        return this.BaseResponse;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new xe3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f414240e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f414239d);
            aVar.g(3, 8, linkedList);
            aVar.h(4, this.f414241f);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            return (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f414239d) + gl5.a.g(3, 8, linkedList) + gl5.a.h(4, this.f414241f);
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
        if (iIntValue == 2) {
            this.f414239d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            this.f414241f = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            fg0 fg0Var = new fg0();
            if (bArr2 != null && bArr2.length > 0) {
                fg0Var.parseFrom(bArr2);
            }
            linkedList.add(fg0Var);
        }
        return 0;
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(kd kdVar) {
        this.BaseResponse = kdVar;
        return this;
    }
}
