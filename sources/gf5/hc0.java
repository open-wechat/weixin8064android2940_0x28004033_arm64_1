package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class hc0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public kb0 f240665d;

    /* renamed from: e */
    public kb0 f240666e;

    /* renamed from: f */
    public hb0 f240667f;

    /* renamed from: g */
    public dc0 f240668g;

    /* renamed from: h */
    public nx f240669h;

    /* renamed from: i */
    public wc0 f240670i;

    /* renamed from: m */
    public final boolean[] f240671m = new boolean[7];

    static {
        new hc0();
    }

    public kb0 b() {
        return this.f240671m[1] ? this.f240665d : new kb0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c */
    public hc0 parseFrom(byte[] bArr) {
        return (hc0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hc0)) {
            return false;
        }
        hc0 hc0Var = (hc0) fVar;
        return oy0.f.a(this.f240665d, hc0Var.f240665d) && oy0.f.a(this.f240666e, hc0Var.f240666e) && oy0.f.a(this.f240667f, hc0Var.f240667f) && oy0.f.a(this.f240668g, hc0Var.f240668g) && oy0.f.a(this.f240669h, hc0Var.f240669h) && oy0.f.a(this.f240670i, hc0Var.f240670i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new hc0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240671m;
        int i17 = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kb0 kb0Var = this.f240665d;
            if (kb0Var != null && zArr[1]) {
                aVar.i(1, kb0Var.computeSize());
                this.f240665d.writeFields(aVar);
            }
            kb0 kb0Var2 = this.f240666e;
            if (kb0Var2 != null && zArr[2]) {
                aVar.i(2, kb0Var2.computeSize());
                this.f240666e.writeFields(aVar);
            }
            hb0 hb0Var = this.f240667f;
            if (hb0Var != null && zArr[3]) {
                aVar.i(3, hb0Var.computeSize());
                this.f240667f.writeFields(aVar);
            }
            dc0 dc0Var = this.f240668g;
            if (dc0Var != null && zArr[4]) {
                aVar.i(4, dc0Var.computeSize());
                this.f240668g.writeFields(aVar);
            }
            nx nxVar = this.f240669h;
            if (nxVar != null && zArr[5]) {
                aVar.i(5, nxVar.computeSize());
                this.f240669h.writeFields(aVar);
            }
            wc0 wc0Var = this.f240670i;
            if (wc0Var != null && zArr[6]) {
                aVar.i(6, wc0Var.computeSize());
                this.f240670i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kb0 kb0Var3 = this.f240665d;
            if (kb0Var3 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, kb0Var3.computeSize());
            }
            kb0 kb0Var4 = this.f240666e;
            if (kb0Var4 != null && zArr[2]) {
                i17 += gl5.a.i(2, kb0Var4.computeSize());
            }
            hb0 hb0Var2 = this.f240667f;
            if (hb0Var2 != null && zArr[3]) {
                i17 += gl5.a.i(3, hb0Var2.computeSize());
            }
            dc0 dc0Var2 = this.f240668g;
            if (dc0Var2 != null && zArr[4]) {
                i17 += gl5.a.i(4, dc0Var2.computeSize());
            }
            nx nxVar2 = this.f240669h;
            if (nxVar2 != null && zArr[5]) {
                i17 += gl5.a.i(5, nxVar2.computeSize());
            }
            wc0 wc0Var2 = this.f240670i;
            return (wc0Var2 == null || !zArr[6]) ? i17 : i17 + gl5.a.i(6, wc0Var2.computeSize());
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
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kb0 kb0Var5 = new kb0();
                    if (bArr != null && bArr.length > 0) {
                        kb0Var5.parseFrom(bArr);
                    }
                    this.f240665d = kb0Var5;
                }
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    kb0 kb0Var6 = new kb0();
                    if (bArr2 != null && bArr2.length > 0) {
                        kb0Var6.parseFrom(bArr2);
                    }
                    this.f240666e = kb0Var6;
                }
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    hb0 hb0Var3 = new hb0();
                    if (bArr3 != null && bArr3.length > 0) {
                        hb0Var3.parseFrom(bArr3);
                    }
                    this.f240667f = hb0Var3;
                }
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    dc0 dc0Var3 = new dc0();
                    if (bArr4 != null && bArr4.length > 0) {
                        dc0Var3.parseFrom(bArr4);
                    }
                    this.f240668g = dc0Var3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    nx nxVar3 = new nx();
                    if (bArr5 != null && bArr5.length > 0) {
                        nxVar3.parseFrom(bArr5);
                    }
                    this.f240669h = nxVar3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    wc0 wc0Var3 = new wc0();
                    if (bArr6 != null && bArr6.length > 0) {
                        wc0Var3.parseFrom(bArr6);
                    }
                    this.f240670i = wc0Var3;
                }
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
