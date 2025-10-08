package vv2;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class l1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public g0 f386572d;

    /* renamed from: e */
    public h3 f386573e;

    /* renamed from: f */
    public n4 f386574f;

    /* renamed from: g */
    public boolean f386575g;

    /* renamed from: h */
    public v2 f386576h;

    /* renamed from: i */
    public m f386577i;

    /* renamed from: m */
    public e0 f386578m;

    /* renamed from: n */
    public t f386579n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l1)) {
            return false;
        }
        l1 l1Var = (l1) fVar;
        return oy0.f.a(this.f386572d, l1Var.f386572d) && oy0.f.a(this.f386573e, l1Var.f386573e) && oy0.f.a(this.f386574f, l1Var.f386574f) && oy0.f.a(Boolean.valueOf(this.f386575g), Boolean.valueOf(l1Var.f386575g)) && oy0.f.a(this.f386576h, l1Var.f386576h) && oy0.f.a(this.f386577i, l1Var.f386577i) && oy0.f.a(this.f386578m, l1Var.f386578m) && oy0.f.a(this.f386579n, l1Var.f386579n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            g0 g0Var = this.f386572d;
            if (g0Var != null) {
                aVar.i(1, g0Var.computeSize());
                this.f386572d.writeFields(aVar);
            }
            h3 h3Var = this.f386573e;
            if (h3Var != null) {
                aVar.i(2, h3Var.computeSize());
                this.f386573e.writeFields(aVar);
            }
            n4 n4Var = this.f386574f;
            if (n4Var != null) {
                aVar.i(3, n4Var.computeSize());
                this.f386574f.writeFields(aVar);
            }
            aVar.a(4, this.f386575g);
            v2 v2Var = this.f386576h;
            if (v2Var != null) {
                aVar.i(5, v2Var.computeSize());
                this.f386576h.writeFields(aVar);
            }
            m mVar = this.f386577i;
            if (mVar != null) {
                aVar.i(6, mVar.computeSize());
                this.f386577i.writeFields(aVar);
            }
            e0 e0Var = this.f386578m;
            if (e0Var != null) {
                aVar.i(7, e0Var.computeSize());
                this.f386578m.writeFields(aVar);
            }
            t tVar = this.f386579n;
            if (tVar != null) {
                aVar.i(8, tVar.computeSize());
                this.f386579n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            g0 g0Var2 = this.f386572d;
            int i17 = g0Var2 != null ? 0 + gl5.a.i(1, g0Var2.computeSize()) : 0;
            h3 h3Var2 = this.f386573e;
            if (h3Var2 != null) {
                i17 += gl5.a.i(2, h3Var2.computeSize());
            }
            n4 n4Var2 = this.f386574f;
            if (n4Var2 != null) {
                i17 += gl5.a.i(3, n4Var2.computeSize());
            }
            int iA = i17 + gl5.a.a(4, this.f386575g);
            v2 v2Var2 = this.f386576h;
            if (v2Var2 != null) {
                iA += gl5.a.i(5, v2Var2.computeSize());
            }
            m mVar2 = this.f386577i;
            if (mVar2 != null) {
                iA += gl5.a.i(6, mVar2.computeSize());
            }
            e0 e0Var2 = this.f386578m;
            if (e0Var2 != null) {
                iA += gl5.a.i(7, e0Var2.computeSize());
            }
            t tVar2 = this.f386579n;
            return tVar2 != null ? iA + gl5.a.i(8, tVar2.computeSize()) : iA;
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
        l1 l1Var = (l1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    g0 g0Var3 = new g0();
                    if (bArr != null && bArr.length > 0) {
                        g0Var3.parseFrom(bArr);
                    }
                    l1Var.f386572d = g0Var3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    h3 h3Var3 = new h3();
                    if (bArr2 != null && bArr2.length > 0) {
                        h3Var3.parseFrom(bArr2);
                    }
                    l1Var.f386573e = h3Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    n4 n4Var3 = new n4();
                    if (bArr3 != null && bArr3.length > 0) {
                        n4Var3.parseFrom(bArr3);
                    }
                    l1Var.f386574f = n4Var3;
                }
                return 0;
            case 4:
                l1Var.f386575g = aVar3.c(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    v2 v2Var3 = new v2();
                    if (bArr4 != null && bArr4.length > 0) {
                        v2Var3.parseFrom(bArr4);
                    }
                    l1Var.f386576h = v2Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    m mVar3 = new m();
                    if (bArr5 != null && bArr5.length > 0) {
                        mVar3.parseFrom(bArr5);
                    }
                    l1Var.f386577i = mVar3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    e0 e0Var3 = new e0();
                    if (bArr6 != null && bArr6.length > 0) {
                        e0Var3.parseFrom(bArr6);
                    }
                    l1Var.f386578m = e0Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    t tVar3 = new t();
                    if (bArr7 != null && bArr7.length > 0) {
                        tVar3.parseFrom(bArr7);
                    }
                    l1Var.f386579n = tVar3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
