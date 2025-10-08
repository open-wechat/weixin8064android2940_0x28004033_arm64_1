package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class x13 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public long f413910d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f413911e;

    /* renamed from: f, reason: collision with root package name */
    public ji4 f413912f;

    /* renamed from: g, reason: collision with root package name */
    public fh f413913g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f413914h;

    /* renamed from: i, reason: collision with root package name */
    public float f413915i = 0.5f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x13)) {
            return false;
        }
        x13 x13Var = (x13) fVar;
        return oy0.f.a(this.BaseResponse, x13Var.BaseResponse) && oy0.f.a(Long.valueOf(this.f413910d), Long.valueOf(x13Var.f413910d)) && oy0.f.a(this.f413911e, x13Var.f413911e) && oy0.f.a(this.f413912f, x13Var.f413912f) && oy0.f.a(this.f413913g, x13Var.f413913g) && oy0.f.a(this.f413914h, x13Var.f413914h) && oy0.f.a(Float.valueOf(this.f413915i), Float.valueOf(x13Var.f413915i));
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
            aVar.h(2, this.f413910d);
            com.tencent.mm.protobuf.g gVar = this.f413911e;
            if (gVar != null) {
                aVar.b(3, gVar);
            }
            ji4 ji4Var = this.f413912f;
            if (ji4Var != null) {
                aVar.i(4, ji4Var.computeSize());
                this.f413912f.writeFields(aVar);
            }
            fh fhVar = this.f413913g;
            if (fhVar != null) {
                aVar.i(5, fhVar.computeSize());
                this.f413913g.writeFields(aVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f413914h;
            if (gVar2 != null) {
                aVar.b(6, gVar2);
            }
            aVar.d(7, this.f413915i);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.h(2, this.f413910d);
            com.tencent.mm.protobuf.g gVar3 = this.f413911e;
            if (gVar3 != null) {
                i17 += gl5.a.b(3, gVar3);
            }
            ji4 ji4Var2 = this.f413912f;
            if (ji4Var2 != null) {
                i17 += gl5.a.i(4, ji4Var2.computeSize());
            }
            fh fhVar2 = this.f413913g;
            if (fhVar2 != null) {
                i17 += gl5.a.i(5, fhVar2.computeSize());
            }
            com.tencent.mm.protobuf.g gVar4 = this.f413914h;
            if (gVar4 != null) {
                i17 += gl5.a.b(6, gVar4);
            }
            return i17 + gl5.a.d(7, this.f413915i);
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
        x13 x13Var = (x13) objArr[1];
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
                    x13Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                x13Var.f413910d = aVar3.i(iIntValue);
                return 0;
            case 3:
                x13Var.f413911e = aVar3.d(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    ji4 ji4Var3 = new ji4();
                    if (bArr2 != null && bArr2.length > 0) {
                        ji4Var3.parseFrom(bArr2);
                    }
                    x13Var.f413912f = ji4Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    fh fhVar3 = new fh();
                    if (bArr3 != null && bArr3.length > 0) {
                        fhVar3.parseFrom(bArr3);
                    }
                    x13Var.f413913g = fhVar3;
                }
                return 0;
            case 6:
                x13Var.f413914h = aVar3.d(iIntValue);
                return 0;
            case 7:
                x13Var.f413915i = aVar3.f(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
