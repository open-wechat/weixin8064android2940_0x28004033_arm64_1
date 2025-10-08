package gf5;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class t70 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f244546d;

    /* renamed from: e */
    public z70 f244547e;

    /* renamed from: f */
    public a80 f244548f;

    /* renamed from: g */
    public y70 f244549g;

    /* renamed from: h */
    public b80 f244550h;

    /* renamed from: i */
    public final boolean[] f244551i = new boolean[7];

    static {
        new t70();
    }

    public b80 b() {
        return this.f244551i[6] ? this.f244550h : new b80();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c */
    public t70 parseFrom(byte[] bArr) {
        return (t70) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t70)) {
            return false;
        }
        t70 t70Var = (t70) fVar;
        return oy0.f.a(Integer.valueOf(this.f244546d), Integer.valueOf(t70Var.f244546d)) && oy0.f.a(this.f244547e, t70Var.f244547e) && oy0.f.a(this.f244548f, t70Var.f244548f) && oy0.f.a(this.f244549g, t70Var.f244549g) && oy0.f.a(this.f244550h, t70Var.f244550h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new t70();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244551i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f244546d);
            }
            z70 z70Var = this.f244547e;
            if (z70Var != null && zArr[2]) {
                aVar.i(2, z70Var.computeSize());
                this.f244547e.writeFields(aVar);
            }
            a80 a80Var = this.f244548f;
            if (a80Var != null && zArr[4]) {
                aVar.i(4, a80Var.computeSize());
                this.f244548f.writeFields(aVar);
            }
            y70 y70Var = this.f244549g;
            if (y70Var != null && zArr[5]) {
                aVar.i(5, y70Var.computeSize());
                this.f244549g.writeFields(aVar);
            }
            b80 b80Var = this.f244550h;
            if (b80Var != null && zArr[6]) {
                aVar.i(6, b80Var.computeSize());
                this.f244550h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f244546d) : 0;
            z70 z70Var2 = this.f244547e;
            if (z70Var2 != null && zArr[2]) {
                iE += gl5.a.i(2, z70Var2.computeSize());
            }
            a80 a80Var2 = this.f244548f;
            if (a80Var2 != null && zArr[4]) {
                iE += gl5.a.i(4, a80Var2.computeSize());
            }
            y70 y70Var2 = this.f244549g;
            if (y70Var2 != null && zArr[5]) {
                iE += gl5.a.i(5, y70Var2.computeSize());
            }
            b80 b80Var2 = this.f244550h;
            return (b80Var2 == null || !zArr[6]) ? iE : iE + gl5.a.i(6, b80Var2.computeSize());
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
            this.f244546d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                z70 z70Var3 = new z70();
                if (bArr != null && bArr.length > 0) {
                    z70Var3.parseFrom(bArr);
                }
                this.f244547e = z70Var3;
            }
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                a80 a80Var3 = new a80();
                if (bArr2 != null && bArr2.length > 0) {
                    a80Var3.parseFrom(bArr2);
                }
                this.f244548f = a80Var3;
            }
            zArr[4] = true;
            return 0;
        }
        if (iIntValue == 5) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i19 = 0; i19 < size3; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                y70 y70Var3 = new y70();
                if (bArr3 != null && bArr3.length > 0) {
                    y70Var3.parseFrom(bArr3);
                }
                this.f244549g = y70Var3;
            }
            zArr[5] = true;
            return 0;
        }
        if (iIntValue != 6) {
            return -1;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i26 = 0; i26 < size4; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
            b80 b80Var3 = new b80();
            if (bArr4 != null && bArr4.length > 0) {
                b80Var3.parseFrom(bArr4);
            }
            this.f244550h = b80Var3;
        }
        zArr[6] = true;
        return 0;
    }
}
