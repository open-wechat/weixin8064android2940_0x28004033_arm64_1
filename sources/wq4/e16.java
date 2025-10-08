package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class e16 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f397840d;

    /* renamed from: e */
    public float f397841e;

    /* renamed from: f */
    public re0 f397842f;

    /* renamed from: g */
    public ue0 f397843g;

    /* renamed from: h */
    public qe0 f397844h;

    /* renamed from: i */
    public oe0 f397845i;

    /* renamed from: m */
    public g16 f397846m;

    /* renamed from: n */
    public int f397847n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e16)) {
            return false;
        }
        e16 e16Var = (e16) fVar;
        return oy0.f.a(Integer.valueOf(this.f397840d), Integer.valueOf(e16Var.f397840d)) && oy0.f.a(Float.valueOf(this.f397841e), Float.valueOf(e16Var.f397841e)) && oy0.f.a(this.f397842f, e16Var.f397842f) && oy0.f.a(this.f397843g, e16Var.f397843g) && oy0.f.a(this.f397844h, e16Var.f397844h) && oy0.f.a(this.f397845i, e16Var.f397845i) && oy0.f.a(this.f397846m, e16Var.f397846m) && oy0.f.a(Integer.valueOf(this.f397847n), Integer.valueOf(e16Var.f397847n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f397840d);
            aVar.d(2, this.f397841e);
            re0 re0Var = this.f397842f;
            if (re0Var != null) {
                aVar.i(3, re0Var.computeSize());
                this.f397842f.writeFields(aVar);
            }
            ue0 ue0Var = this.f397843g;
            if (ue0Var != null) {
                aVar.i(4, ue0Var.computeSize());
                this.f397843g.writeFields(aVar);
            }
            qe0 qe0Var = this.f397844h;
            if (qe0Var != null) {
                aVar.i(5, qe0Var.computeSize());
                this.f397844h.writeFields(aVar);
            }
            oe0 oe0Var = this.f397845i;
            if (oe0Var != null) {
                aVar.i(6, oe0Var.computeSize());
                this.f397845i.writeFields(aVar);
            }
            g16 g16Var = this.f397846m;
            if (g16Var != null) {
                aVar.i(7, g16Var.computeSize());
                this.f397846m.writeFields(aVar);
            }
            aVar.e(8, this.f397847n);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f397840d) + 0 + gl5.a.d(2, this.f397841e);
            re0 re0Var2 = this.f397842f;
            if (re0Var2 != null) {
                iE += gl5.a.i(3, re0Var2.computeSize());
            }
            ue0 ue0Var2 = this.f397843g;
            if (ue0Var2 != null) {
                iE += gl5.a.i(4, ue0Var2.computeSize());
            }
            qe0 qe0Var2 = this.f397844h;
            if (qe0Var2 != null) {
                iE += gl5.a.i(5, qe0Var2.computeSize());
            }
            oe0 oe0Var2 = this.f397845i;
            if (oe0Var2 != null) {
                iE += gl5.a.i(6, oe0Var2.computeSize());
            }
            g16 g16Var2 = this.f397846m;
            if (g16Var2 != null) {
                iE += gl5.a.i(7, g16Var2.computeSize());
            }
            return iE + gl5.a.e(8, this.f397847n);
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
        e16 e16Var = (e16) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                e16Var.f397840d = aVar3.g(iIntValue);
                return 0;
            case 2:
                e16Var.f397841e = aVar3.f(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    re0 re0Var3 = new re0();
                    if (bArr != null && bArr.length > 0) {
                        re0Var3.parseFrom(bArr);
                    }
                    e16Var.f397842f = re0Var3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    ue0 ue0Var3 = new ue0();
                    if (bArr2 != null && bArr2.length > 0) {
                        ue0Var3.parseFrom(bArr2);
                    }
                    e16Var.f397843g = ue0Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    qe0 qe0Var3 = new qe0();
                    if (bArr3 != null && bArr3.length > 0) {
                        qe0Var3.parseFrom(bArr3);
                    }
                    e16Var.f397844h = qe0Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    oe0 oe0Var3 = new oe0();
                    if (bArr4 != null && bArr4.length > 0) {
                        oe0Var3.parseFrom(bArr4);
                    }
                    e16Var.f397845i = oe0Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    g16 g16Var3 = new g16();
                    if (bArr5 != null && bArr5.length > 0) {
                        g16Var3.parseFrom(bArr5);
                    }
                    e16Var.f397846m = g16Var3;
                }
                return 0;
            case 8:
                e16Var.f397847n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
