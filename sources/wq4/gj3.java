package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class gj3 extends yf5 {

    /* renamed from: d */
    public p17 f399968d;

    /* renamed from: e */
    public q17 f399969e;

    /* renamed from: f */
    public n17 f399970f;

    /* renamed from: g */
    public r37 f399971g;

    /* renamed from: h */
    public t37 f399972h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gj3)) {
            return false;
        }
        gj3 gj3Var = (gj3) fVar;
        return oy0.f.a(this.BaseResponse, gj3Var.BaseResponse) && oy0.f.a(this.f399968d, gj3Var.f399968d) && oy0.f.a(this.f399969e, gj3Var.f399969e) && oy0.f.a(this.f399970f, gj3Var.f399970f) && oy0.f.a(this.f399971g, gj3Var.f399971g) && oy0.f.a(this.f399972h, gj3Var.f399972h);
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
            p17 p17Var = this.f399968d;
            if (p17Var != null) {
                aVar.i(2, p17Var.computeSize());
                this.f399968d.writeFields(aVar);
            }
            q17 q17Var = this.f399969e;
            if (q17Var != null) {
                aVar.i(3, q17Var.computeSize());
                this.f399969e.writeFields(aVar);
            }
            n17 n17Var = this.f399970f;
            if (n17Var != null) {
                aVar.i(4, n17Var.computeSize());
                this.f399970f.writeFields(aVar);
            }
            r37 r37Var = this.f399971g;
            if (r37Var != null) {
                aVar.i(5, r37Var.computeSize());
                this.f399971g.writeFields(aVar);
            }
            t37 t37Var = this.f399972h;
            if (t37Var != null) {
                aVar.i(6, t37Var.computeSize());
                this.f399972h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            p17 p17Var2 = this.f399968d;
            if (p17Var2 != null) {
                i17 += gl5.a.i(2, p17Var2.computeSize());
            }
            q17 q17Var2 = this.f399969e;
            if (q17Var2 != null) {
                i17 += gl5.a.i(3, q17Var2.computeSize());
            }
            n17 n17Var2 = this.f399970f;
            if (n17Var2 != null) {
                i17 += gl5.a.i(4, n17Var2.computeSize());
            }
            r37 r37Var2 = this.f399971g;
            if (r37Var2 != null) {
                i17 += gl5.a.i(5, r37Var2.computeSize());
            }
            t37 t37Var2 = this.f399972h;
            return t37Var2 != null ? i17 + gl5.a.i(6, t37Var2.computeSize()) : i17;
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
        gj3 gj3Var = (gj3) objArr[1];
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
                    gj3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    p17 p17Var3 = new p17();
                    if (bArr2 != null && bArr2.length > 0) {
                        p17Var3.parseFrom(bArr2);
                    }
                    gj3Var.f399968d = p17Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    q17 q17Var3 = new q17();
                    if (bArr3 != null && bArr3.length > 0) {
                        q17Var3.parseFrom(bArr3);
                    }
                    gj3Var.f399969e = q17Var3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    n17 n17Var3 = new n17();
                    if (bArr4 != null && bArr4.length > 0) {
                        n17Var3.parseFrom(bArr4);
                    }
                    gj3Var.f399970f = n17Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    r37 r37Var3 = new r37();
                    if (bArr5 != null && bArr5.length > 0) {
                        r37Var3.parseFrom(bArr5);
                    }
                    gj3Var.f399971g = r37Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    t37 t37Var3 = new t37();
                    if (bArr6 != null && bArr6.length > 0) {
                        t37Var3.parseFrom(bArr6);
                    }
                    gj3Var.f399972h = t37Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
