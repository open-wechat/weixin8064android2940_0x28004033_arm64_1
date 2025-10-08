package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class fb6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f398960d;

    /* renamed from: e, reason: collision with root package name */
    public int f398961e;

    /* renamed from: f, reason: collision with root package name */
    public int f398962f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f398963g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fb6)) {
            return false;
        }
        fb6 fb6Var = (fb6) fVar;
        return oy0.f.a(this.BaseResponse, fb6Var.BaseResponse) && oy0.f.a(this.f398960d, fb6Var.f398960d) && oy0.f.a(Integer.valueOf(this.f398961e), Integer.valueOf(fb6Var.f398961e)) && oy0.f.a(Integer.valueOf(this.f398962f), Integer.valueOf(fb6Var.f398962f)) && oy0.f.a(Boolean.valueOf(this.f398963g), Boolean.valueOf(fb6Var.f398963g));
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
            com.tencent.mm.protobuf.g gVar = this.f398960d;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.e(3, this.f398961e);
            aVar.e(4, this.f398962f);
            aVar.a(5, this.f398963g);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f398960d;
            if (gVar2 != null) {
                i17 += gl5.a.b(2, gVar2);
            }
            return i17 + gl5.a.e(3, this.f398961e) + gl5.a.e(4, this.f398962f) + gl5.a.a(5, this.f398963g);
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
        fb6 fb6Var = (fb6) objArr[1];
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
                fb6Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            fb6Var.f398960d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            fb6Var.f398961e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            fb6Var.f398962f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        fb6Var.f398963g = aVar3.c(iIntValue);
        return 0;
    }
}
