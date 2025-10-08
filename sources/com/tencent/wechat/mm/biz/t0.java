package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class t0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public g2 f203488d = g2.f203191i;

    /* renamed from: e */
    public y1 f203489e = y1.f203649e;

    /* renamed from: f */
    public s0 f203490f = s0.f203472i;

    /* renamed from: g */
    public e2 f203491g = e2.f203137m;

    /* renamed from: h */
    public d2 f203492h = d2.f203112d;

    /* renamed from: i */
    public j0 f203493i = j0.f203251g;

    /* renamed from: m */
    public boolean f203494m = false;

    /* renamed from: n */
    public int f203495n = 0;

    static {
        new t0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public t0 parseFrom(byte[] bArr) {
        return (t0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) fVar;
        return oy0.f.a(this.f203488d, t0Var.f203488d) && oy0.f.a(this.f203489e, t0Var.f203489e) && oy0.f.a(this.f203490f, t0Var.f203490f) && oy0.f.a(this.f203491g, t0Var.f203491g) && oy0.f.a(this.f203492h, t0Var.f203492h) && oy0.f.a(this.f203493i, t0Var.f203493i) && oy0.f.a(Boolean.valueOf(this.f203494m), Boolean.valueOf(t0Var.f203494m)) && oy0.f.a(Integer.valueOf(this.f203495n), Integer.valueOf(t0Var.f203495n));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new t0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            g2 g2Var = this.f203488d;
            if (g2Var != null) {
                aVar.i(1, g2Var.computeSize());
                this.f203488d.writeFields(aVar);
            }
            y1 y1Var = this.f203489e;
            if (y1Var != null) {
                aVar.i(2, y1Var.computeSize());
                this.f203489e.writeFields(aVar);
            }
            s0 s0Var = this.f203490f;
            if (s0Var != null) {
                aVar.i(3, s0Var.computeSize());
                this.f203490f.writeFields(aVar);
            }
            e2 e2Var = this.f203491g;
            if (e2Var != null) {
                aVar.i(4, e2Var.computeSize());
                this.f203491g.writeFields(aVar);
            }
            d2 d2Var = this.f203492h;
            if (d2Var != null) {
                aVar.i(5, d2Var.computeSize());
                this.f203492h.writeFields(aVar);
            }
            j0 j0Var = this.f203493i;
            if (j0Var != null) {
                aVar.i(6, j0Var.computeSize());
                this.f203493i.writeFields(aVar);
            }
            aVar.a(900, this.f203494m);
            aVar.e(901, this.f203495n);
            return 0;
        }
        if (i16 == 1) {
            g2 g2Var2 = this.f203488d;
            int i17 = g2Var2 != null ? 0 + gl5.a.i(1, g2Var2.computeSize()) : 0;
            y1 y1Var2 = this.f203489e;
            if (y1Var2 != null) {
                i17 += gl5.a.i(2, y1Var2.computeSize());
            }
            s0 s0Var2 = this.f203490f;
            if (s0Var2 != null) {
                i17 += gl5.a.i(3, s0Var2.computeSize());
            }
            e2 e2Var2 = this.f203491g;
            if (e2Var2 != null) {
                i17 += gl5.a.i(4, e2Var2.computeSize());
            }
            d2 d2Var2 = this.f203492h;
            if (d2Var2 != null) {
                i17 += gl5.a.i(5, d2Var2.computeSize());
            }
            j0 j0Var2 = this.f203493i;
            if (j0Var2 != null) {
                i17 += gl5.a.i(6, j0Var2.computeSize());
            }
            return i17 + gl5.a.a(900, this.f203494m) + gl5.a.e(901, this.f203495n);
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
        if (iIntValue == 900) {
            this.f203494m = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 901) {
            this.f203495n = aVar3.g(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    g2 g2Var3 = new g2();
                    if (bArr != null && bArr.length > 0) {
                        g2Var3.parseFrom(bArr);
                    }
                    this.f203488d = g2Var3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    y1 y1Var3 = new y1();
                    if (bArr2 != null && bArr2.length > 0) {
                        y1Var3.parseFrom(bArr2);
                    }
                    this.f203489e = y1Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    s0 s0Var3 = new s0();
                    if (bArr3 != null && bArr3.length > 0) {
                        s0Var3.parseFrom(bArr3);
                    }
                    this.f203490f = s0Var3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    e2 e2Var3 = new e2();
                    if (bArr4 != null && bArr4.length > 0) {
                        e2Var3.parseFrom(bArr4);
                    }
                    this.f203491g = e2Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    d2 d2Var3 = new d2();
                    if (bArr5 != null && bArr5.length > 0) {
                        d2Var3.parseFrom(bArr5);
                    }
                    this.f203492h = d2Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    j0 j0Var3 = new j0();
                    if (bArr6 != null && bArr6.length > 0) {
                        j0Var3.parseFrom(bArr6);
                    }
                    this.f203493i = j0Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
