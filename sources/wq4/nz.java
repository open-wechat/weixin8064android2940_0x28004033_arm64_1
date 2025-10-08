package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class nz extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f406138d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f406139e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f406140f;

    /* renamed from: g, reason: collision with root package name */
    public int f406141g;

    /* renamed from: h, reason: collision with root package name */
    public int f406142h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f406143i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nz)) {
            return false;
        }
        nz nzVar = (nz) fVar;
        return oy0.f.a(this.BaseResponse, nzVar.BaseResponse) && oy0.f.a(this.f406138d, nzVar.f406138d) && oy0.f.a(this.f406139e, nzVar.f406139e) && oy0.f.a(this.f406140f, nzVar.f406140f) && oy0.f.a(Integer.valueOf(this.f406141g), Integer.valueOf(nzVar.f406141g)) && oy0.f.a(Integer.valueOf(this.f406142h), Integer.valueOf(nzVar.f406142h)) && oy0.f.a(this.f406143i, nzVar.f406143i);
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
            com.tencent.mm.protobuf.g gVar = this.f406138d;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f406139e;
            if (gVar2 != null) {
                aVar.b(3, gVar2);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f406140f;
            if (gVar3 != null) {
                aVar.b(4, gVar3);
            }
            aVar.e(5, this.f406141g);
            aVar.e(6, this.f406142h);
            com.tencent.mm.protobuf.g gVar4 = this.f406143i;
            if (gVar4 != null) {
                aVar.b(7, gVar4);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar5 = this.f406138d;
            if (gVar5 != null) {
                i17 += gl5.a.b(2, gVar5);
            }
            com.tencent.mm.protobuf.g gVar6 = this.f406139e;
            if (gVar6 != null) {
                i17 += gl5.a.b(3, gVar6);
            }
            com.tencent.mm.protobuf.g gVar7 = this.f406140f;
            if (gVar7 != null) {
                i17 += gl5.a.b(4, gVar7);
            }
            int iE = i17 + gl5.a.e(5, this.f406141g) + gl5.a.e(6, this.f406142h);
            com.tencent.mm.protobuf.g gVar8 = this.f406143i;
            return gVar8 != null ? iE + gl5.a.b(7, gVar8) : iE;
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
        nz nzVar = (nz) objArr[1];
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
                    nzVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                nzVar.f406138d = aVar3.d(iIntValue);
                return 0;
            case 3:
                nzVar.f406139e = aVar3.d(iIntValue);
                return 0;
            case 4:
                nzVar.f406140f = aVar3.d(iIntValue);
                return 0;
            case 5:
                nzVar.f406141g = aVar3.g(iIntValue);
                return 0;
            case 6:
                nzVar.f406142h = aVar3.g(iIntValue);
                return 0;
            case 7:
                nzVar.f406143i = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
