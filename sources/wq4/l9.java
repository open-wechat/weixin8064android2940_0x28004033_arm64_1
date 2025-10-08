package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class l9 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f403853d;

    /* renamed from: e, reason: collision with root package name */
    public int f403854e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f403855f;

    /* renamed from: g, reason: collision with root package name */
    public q9 f403856g;

    /* renamed from: h, reason: collision with root package name */
    public m9 f403857h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l9)) {
            return false;
        }
        l9 l9Var = (l9) fVar;
        return oy0.f.a(this.BaseResponse, l9Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f403853d), Integer.valueOf(l9Var.f403853d)) && oy0.f.a(Integer.valueOf(this.f403854e), Integer.valueOf(l9Var.f403854e)) && oy0.f.a(this.f403855f, l9Var.f403855f) && oy0.f.a(this.f403856g, l9Var.f403856g) && oy0.f.a(this.f403857h, l9Var.f403857h);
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
            aVar.e(2, this.f403853d);
            aVar.e(3, this.f403854e);
            com.tencent.mm.protobuf.g gVar = this.f403855f;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            q9 q9Var = this.f403856g;
            if (q9Var != null) {
                aVar.i(5, q9Var.computeSize());
                this.f403856g.writeFields(aVar);
            }
            m9 m9Var = this.f403857h;
            if (m9Var != null) {
                aVar.i(6, m9Var.computeSize());
                this.f403857h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f403853d) + gl5.a.e(3, this.f403854e);
            com.tencent.mm.protobuf.g gVar2 = this.f403855f;
            if (gVar2 != null) {
                i17 += gl5.a.b(4, gVar2);
            }
            q9 q9Var2 = this.f403856g;
            if (q9Var2 != null) {
                i17 += gl5.a.i(5, q9Var2.computeSize());
            }
            m9 m9Var2 = this.f403857h;
            return m9Var2 != null ? i17 + gl5.a.i(6, m9Var2.computeSize()) : i17;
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
        l9 l9Var = (l9) objArr[1];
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
                    l9Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                l9Var.f403853d = aVar3.g(iIntValue);
                return 0;
            case 3:
                l9Var.f403854e = aVar3.g(iIntValue);
                return 0;
            case 4:
                l9Var.f403855f = aVar3.d(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    q9 q9Var3 = new q9();
                    if (bArr2 != null && bArr2.length > 0) {
                        q9Var3.parseFrom(bArr2);
                    }
                    l9Var.f403856g = q9Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    m9 m9Var3 = new m9();
                    if (bArr3 != null && bArr3.length > 0) {
                        m9Var3.parseFrom(bArr3);
                    }
                    l9Var.f403857h = m9Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
