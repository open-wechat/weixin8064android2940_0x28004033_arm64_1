package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class oh3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f406564d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f406565e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f406566f;

    /* renamed from: g, reason: collision with root package name */
    public int f406567g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f406568h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oh3)) {
            return false;
        }
        oh3 oh3Var = (oh3) fVar;
        return oy0.f.a(this.BaseResponse, oh3Var.BaseResponse) && oy0.f.a(this.f406564d, oh3Var.f406564d) && oy0.f.a(Boolean.valueOf(this.f406565e), Boolean.valueOf(oh3Var.f406565e)) && oy0.f.a(this.f406566f, oh3Var.f406566f) && oy0.f.a(Integer.valueOf(this.f406567g), Integer.valueOf(oh3Var.f406567g)) && oy0.f.a(this.f406568h, oh3Var.f406568h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar = this.f406564d;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.a(3, this.f406565e);
            com.tencent.mm.protobuf.g gVar2 = this.f406566f;
            if (gVar2 != null) {
                aVar.b(4, gVar2);
            }
            aVar.e(5, this.f406567g);
            com.tencent.mm.protobuf.g gVar3 = this.f406568h;
            if (gVar3 != null) {
                aVar.b(6, gVar3);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar4 = this.f406564d;
            if (gVar4 != null) {
                i17 += gl5.a.b(2, gVar4);
            }
            int iA = i17 + gl5.a.a(3, this.f406565e);
            com.tencent.mm.protobuf.g gVar5 = this.f406566f;
            if (gVar5 != null) {
                iA += gl5.a.b(4, gVar5);
            }
            int iE = iA + gl5.a.e(5, this.f406567g);
            com.tencent.mm.protobuf.g gVar6 = this.f406568h;
            return gVar6 != null ? iE + gl5.a.b(6, gVar6) : iE;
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
        oh3 oh3Var = (oh3) objArr[1];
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
                    oh3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                oh3Var.f406564d = aVar3.d(iIntValue);
                return 0;
            case 3:
                oh3Var.f406565e = aVar3.c(iIntValue);
                return 0;
            case 4:
                oh3Var.f406566f = aVar3.d(iIntValue);
                return 0;
            case 5:
                oh3Var.f406567g = aVar3.g(iIntValue);
                return 0;
            case 6:
                oh3Var.f406568h = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
