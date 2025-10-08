package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class qe6 extends yf5 {

    /* renamed from: d */
    public int f408225d;

    /* renamed from: e */
    public ab f408226e;

    /* renamed from: f */
    public i1 f408227f;

    /* renamed from: g */
    public ji4 f408228g;

    /* renamed from: h */
    public zb f408229h;

    /* renamed from: i */
    public rn3 f408230i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qe6)) {
            return false;
        }
        qe6 qe6Var = (qe6) fVar;
        return oy0.f.a(this.BaseResponse, qe6Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f408225d), Integer.valueOf(qe6Var.f408225d)) && oy0.f.a(this.f408226e, qe6Var.f408226e) && oy0.f.a(this.f408227f, qe6Var.f408227f) && oy0.f.a(this.f408228g, qe6Var.f408228g) && oy0.f.a(this.f408229h, qe6Var.f408229h) && oy0.f.a(this.f408230i, qe6Var.f408230i);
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
            aVar.e(2, this.f408225d);
            ab abVar = this.f408226e;
            if (abVar != null) {
                aVar.i(3, abVar.computeSize());
                this.f408226e.writeFields(aVar);
            }
            i1 i1Var = this.f408227f;
            if (i1Var != null) {
                aVar.i(4, i1Var.computeSize());
                this.f408227f.writeFields(aVar);
            }
            ji4 ji4Var = this.f408228g;
            if (ji4Var != null) {
                aVar.i(5, ji4Var.computeSize());
                this.f408228g.writeFields(aVar);
            }
            zb zbVar = this.f408229h;
            if (zbVar != null) {
                aVar.i(6, zbVar.computeSize());
                this.f408229h.writeFields(aVar);
            }
            rn3 rn3Var = this.f408230i;
            if (rn3Var != null) {
                aVar.i(7, rn3Var.computeSize());
                this.f408230i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f408225d);
            ab abVar2 = this.f408226e;
            if (abVar2 != null) {
                i17 += gl5.a.i(3, abVar2.computeSize());
            }
            i1 i1Var2 = this.f408227f;
            if (i1Var2 != null) {
                i17 += gl5.a.i(4, i1Var2.computeSize());
            }
            ji4 ji4Var2 = this.f408228g;
            if (ji4Var2 != null) {
                i17 += gl5.a.i(5, ji4Var2.computeSize());
            }
            zb zbVar2 = this.f408229h;
            if (zbVar2 != null) {
                i17 += gl5.a.i(6, zbVar2.computeSize());
            }
            rn3 rn3Var2 = this.f408230i;
            return rn3Var2 != null ? i17 + gl5.a.i(7, rn3Var2.computeSize()) : i17;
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
        qe6 qe6Var = (qe6) objArr[1];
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
                    qe6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                qe6Var.f408225d = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    ab abVar3 = new ab();
                    if (bArr2 != null && bArr2.length > 0) {
                        abVar3.parseFrom(bArr2);
                    }
                    qe6Var.f408226e = abVar3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    i1 i1Var3 = new i1();
                    if (bArr3 != null && bArr3.length > 0) {
                        i1Var3.parseFrom(bArr3);
                    }
                    qe6Var.f408227f = i1Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    ji4 ji4Var3 = new ji4();
                    if (bArr4 != null && bArr4.length > 0) {
                        ji4Var3.parseFrom(bArr4);
                    }
                    qe6Var.f408228g = ji4Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    zb zbVar3 = new zb();
                    if (bArr5 != null && bArr5.length > 0) {
                        zbVar3.parseFrom(bArr5);
                    }
                    qe6Var.f408229h = zbVar3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    rn3 rn3Var3 = new rn3();
                    if (bArr6 != null && bArr6.length > 0) {
                        rn3Var3.parseFrom(bArr6);
                    }
                    qe6Var.f408230i = rn3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
