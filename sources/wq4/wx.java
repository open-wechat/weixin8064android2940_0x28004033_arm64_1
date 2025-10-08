package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class wx extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f413800d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f413801e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f413802f;

    /* renamed from: g, reason: collision with root package name */
    public String f413803g;

    /* renamed from: h, reason: collision with root package name */
    public tx f413804h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wx)) {
            return false;
        }
        wx wxVar = (wx) fVar;
        return oy0.f.a(this.BaseResponse, wxVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f413800d), Integer.valueOf(wxVar.f413800d)) && oy0.f.a(this.f413801e, wxVar.f413801e) && oy0.f.a(this.f413802f, wxVar.f413802f) && oy0.f.a(this.f413803g, wxVar.f413803g) && oy0.f.a(this.f413804h, wxVar.f413804h);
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
            aVar.e(2, this.f413800d);
            com.tencent.mm.protobuf.g gVar = this.f413801e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f413802f;
            if (gVar2 != null) {
                aVar.b(4, gVar2);
            }
            String str = this.f413803g;
            if (str != null) {
                aVar.j(5, str);
            }
            tx txVar = this.f413804h;
            if (txVar != null) {
                aVar.i(6, txVar.computeSize());
                this.f413804h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f413800d);
            com.tencent.mm.protobuf.g gVar3 = this.f413801e;
            if (gVar3 != null) {
                i17 += gl5.a.b(3, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f413802f;
            if (gVar4 != null) {
                i17 += gl5.a.b(4, gVar4);
            }
            String str2 = this.f413803g;
            if (str2 != null) {
                i17 += gl5.a.j(5, str2);
            }
            tx txVar2 = this.f413804h;
            return txVar2 != null ? i17 + gl5.a.i(6, txVar2.computeSize()) : i17;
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
        wx wxVar = (wx) objArr[1];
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
                    wxVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                wxVar.f413800d = aVar3.g(iIntValue);
                return 0;
            case 3:
                wxVar.f413801e = aVar3.d(iIntValue);
                return 0;
            case 4:
                wxVar.f413802f = aVar3.d(iIntValue);
                return 0;
            case 5:
                wxVar.f413803g = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    tx txVar3 = new tx();
                    if (bArr2 != null && bArr2.length > 0) {
                        txVar3.parseFrom(bArr2);
                    }
                    wxVar.f413804h = txVar3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
