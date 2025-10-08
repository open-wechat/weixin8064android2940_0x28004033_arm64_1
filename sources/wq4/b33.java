package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class b33 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f395265d;

    /* renamed from: e, reason: collision with root package name */
    public String f395266e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f395267f;

    /* renamed from: g, reason: collision with root package name */
    public int f395268g;

    /* renamed from: h, reason: collision with root package name */
    public int f395269h;

    /* renamed from: i, reason: collision with root package name */
    public qr f395270i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f395271m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b33)) {
            return false;
        }
        b33 b33Var = (b33) fVar;
        return oy0.f.a(this.BaseResponse, b33Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f395265d), Integer.valueOf(b33Var.f395265d)) && oy0.f.a(this.f395266e, b33Var.f395266e) && oy0.f.a(Boolean.valueOf(this.f395267f), Boolean.valueOf(b33Var.f395267f)) && oy0.f.a(Integer.valueOf(this.f395268g), Integer.valueOf(b33Var.f395268g)) && oy0.f.a(Integer.valueOf(this.f395269h), Integer.valueOf(b33Var.f395269h)) && oy0.f.a(this.f395270i, b33Var.f395270i) && oy0.f.a(Boolean.valueOf(this.f395271m), Boolean.valueOf(b33Var.f395271m));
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
            aVar.e(2, this.f395265d);
            String str = this.f395266e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.a(4, this.f395267f);
            aVar.e(5, this.f395268g);
            aVar.e(6, this.f395269h);
            qr qrVar = this.f395270i;
            if (qrVar != null) {
                aVar.i(7, qrVar.computeSize());
                this.f395270i.writeFields(aVar);
            }
            aVar.a(8, this.f395271m);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f395265d);
            String str2 = this.f395266e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            int iA = i17 + gl5.a.a(4, this.f395267f) + gl5.a.e(5, this.f395268g) + gl5.a.e(6, this.f395269h);
            qr qrVar2 = this.f395270i;
            if (qrVar2 != null) {
                iA += gl5.a.i(7, qrVar2.computeSize());
            }
            return iA + gl5.a.a(8, this.f395271m);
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
        b33 b33Var = (b33) objArr[1];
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
                    b33Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                b33Var.f395265d = aVar3.g(iIntValue);
                return 0;
            case 3:
                b33Var.f395266e = aVar3.k(iIntValue);
                return 0;
            case 4:
                b33Var.f395267f = aVar3.c(iIntValue);
                return 0;
            case 5:
                b33Var.f395268g = aVar3.g(iIntValue);
                return 0;
            case 6:
                b33Var.f395269h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    qr qrVar3 = new qr();
                    if (bArr2 != null && bArr2.length > 0) {
                        qrVar3.parseFrom(bArr2);
                    }
                    b33Var.f395270i = qrVar3;
                }
                return 0;
            case 8:
                b33Var.f395271m = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
