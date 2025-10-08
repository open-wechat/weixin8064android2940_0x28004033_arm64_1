package gf5;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class l7 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public c f241884d;

    /* renamed from: e */
    public w0 f241885e;

    /* renamed from: f */
    public r70 f241886f;

    /* renamed from: g */
    public q70 f241887g;

    /* renamed from: h */
    public s70 f241888h;

    /* renamed from: i */
    public final boolean[] f241889i = new boolean[6];

    static {
        new l7();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public l7 parseFrom(byte[] bArr) {
        return (l7) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l7)) {
            return false;
        }
        l7 l7Var = (l7) fVar;
        return oy0.f.a(this.f241884d, l7Var.f241884d) && oy0.f.a(this.f241885e, l7Var.f241885e) && oy0.f.a(this.f241886f, l7Var.f241886f) && oy0.f.a(this.f241887g, l7Var.f241887g) && oy0.f.a(this.f241888h, l7Var.f241888h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new l7();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241889i;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            c cVar = this.f241884d;
            if (cVar != null && zArr[1]) {
                aVar.i(1, cVar.computeSize());
                this.f241884d.writeFields(aVar);
            }
            w0 w0Var = this.f241885e;
            if (w0Var != null && zArr[2]) {
                aVar.i(2, w0Var.computeSize());
                this.f241885e.writeFields(aVar);
            }
            r70 r70Var = this.f241886f;
            if (r70Var != null && zArr[3]) {
                aVar.i(3, r70Var.computeSize());
                this.f241886f.writeFields(aVar);
            }
            q70 q70Var = this.f241887g;
            if (q70Var != null && zArr[4]) {
                aVar.i(4, q70Var.computeSize());
                this.f241887g.writeFields(aVar);
            }
            s70 s70Var = this.f241888h;
            if (s70Var != null && zArr[5]) {
                aVar.i(5, s70Var.computeSize());
                this.f241888h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            c cVar2 = this.f241884d;
            if (cVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, cVar2.computeSize());
            }
            w0 w0Var2 = this.f241885e;
            if (w0Var2 != null && zArr[2]) {
                i17 += gl5.a.i(2, w0Var2.computeSize());
            }
            r70 r70Var2 = this.f241886f;
            if (r70Var2 != null && zArr[3]) {
                i17 += gl5.a.i(3, r70Var2.computeSize());
            }
            q70 q70Var2 = this.f241887g;
            if (q70Var2 != null && zArr[4]) {
                i17 += gl5.a.i(4, q70Var2.computeSize());
            }
            s70 s70Var2 = this.f241888h;
            return (s70Var2 == null || !zArr[5]) ? i17 : i17 + gl5.a.i(5, s70Var2.computeSize());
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                c cVar3 = new c();
                if (bArr != null && bArr.length > 0) {
                    cVar3.parseFrom(bArr);
                }
                this.f241884d = cVar3;
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                w0 w0Var3 = new w0();
                if (bArr2 != null && bArr2.length > 0) {
                    w0Var3.parseFrom(bArr2);
                }
                this.f241885e = w0Var3;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                r70 r70Var3 = new r70();
                if (bArr3 != null && bArr3.length > 0) {
                    r70Var3.parseFrom(bArr3);
                }
                this.f241886f = r70Var3;
            }
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ4 = aVar3.j(iIntValue);
            int size4 = linkedListJ4.size();
            for (int i27 = 0; i27 < size4; i27++) {
                byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                q70 q70Var3 = new q70();
                if (bArr4 != null && bArr4.length > 0) {
                    q70Var3.parseFrom(bArr4);
                }
                this.f241887g = q70Var3;
            }
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ5 = aVar3.j(iIntValue);
        int size5 = linkedListJ5.size();
        for (int i28 = 0; i28 < size5; i28++) {
            byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
            s70 s70Var3 = new s70();
            if (bArr5 != null && bArr5.length > 0) {
                s70Var3.parseFrom(bArr5);
            }
            this.f241888h = s70Var3;
        }
        zArr[5] = true;
        return 0;
    }
}
