package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class m2 extends com.tencent.mm.protobuf.f {

    /* renamed from: p, reason: collision with root package name */
    public static final m2 f242155p = new m2();

    /* renamed from: d, reason: collision with root package name */
    public t1 f242156d;

    /* renamed from: e, reason: collision with root package name */
    public w1 f242157e;

    /* renamed from: f, reason: collision with root package name */
    public v1 f242158f;

    /* renamed from: g, reason: collision with root package name */
    public k2 f242159g;

    /* renamed from: h, reason: collision with root package name */
    public j2 f242160h;

    /* renamed from: i, reason: collision with root package name */
    public d2 f242161i;

    /* renamed from: m, reason: collision with root package name */
    public s1 f242162m;

    /* renamed from: n, reason: collision with root package name */
    public h2 f242163n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f242164o = new boolean[9];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m2)) {
            return false;
        }
        m2 m2Var = (m2) fVar;
        return oy0.f.a(this.f242156d, m2Var.f242156d) && oy0.f.a(this.f242157e, m2Var.f242157e) && oy0.f.a(this.f242158f, m2Var.f242158f) && oy0.f.a(this.f242159g, m2Var.f242159g) && oy0.f.a(this.f242160h, m2Var.f242160h) && oy0.f.a(this.f242161i, m2Var.f242161i) && oy0.f.a(this.f242162m, m2Var.f242162m) && oy0.f.a(this.f242163n, m2Var.f242163n);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new m2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f242164o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            t1 t1Var = this.f242156d;
            if (t1Var != null && zArr[1]) {
                aVar.i(1, t1Var.computeSize());
                this.f242156d.writeFields(aVar);
            }
            w1 w1Var = this.f242157e;
            if (w1Var != null && zArr[2]) {
                aVar.i(2, w1Var.computeSize());
                this.f242157e.writeFields(aVar);
            }
            v1 v1Var = this.f242158f;
            if (v1Var != null && zArr[3]) {
                aVar.i(3, v1Var.computeSize());
                this.f242158f.writeFields(aVar);
            }
            k2 k2Var = this.f242159g;
            if (k2Var != null && zArr[4]) {
                aVar.i(4, k2Var.computeSize());
                this.f242159g.writeFields(aVar);
            }
            j2 j2Var = this.f242160h;
            if (j2Var != null && zArr[5]) {
                aVar.i(5, j2Var.computeSize());
                this.f242160h.writeFields(aVar);
            }
            d2 d2Var = this.f242161i;
            if (d2Var != null && zArr[6]) {
                aVar.i(6, d2Var.computeSize());
                this.f242161i.writeFields(aVar);
            }
            s1 s1Var = this.f242162m;
            if (s1Var != null && zArr[7]) {
                aVar.i(7, s1Var.computeSize());
                this.f242162m.writeFields(aVar);
            }
            h2 h2Var = this.f242163n;
            if (h2Var != null && zArr[8]) {
                aVar.i(8, h2Var.computeSize());
                this.f242163n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            t1 t1Var2 = this.f242156d;
            if (t1Var2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, t1Var2.computeSize());
            }
            w1 w1Var2 = this.f242157e;
            if (w1Var2 != null && zArr[2]) {
                i17 += gl5.a.i(2, w1Var2.computeSize());
            }
            v1 v1Var2 = this.f242158f;
            if (v1Var2 != null && zArr[3]) {
                i17 += gl5.a.i(3, v1Var2.computeSize());
            }
            k2 k2Var2 = this.f242159g;
            if (k2Var2 != null && zArr[4]) {
                i17 += gl5.a.i(4, k2Var2.computeSize());
            }
            j2 j2Var2 = this.f242160h;
            if (j2Var2 != null && zArr[5]) {
                i17 += gl5.a.i(5, j2Var2.computeSize());
            }
            d2 d2Var2 = this.f242161i;
            if (d2Var2 != null && zArr[6]) {
                i17 += gl5.a.i(6, d2Var2.computeSize());
            }
            s1 s1Var2 = this.f242162m;
            if (s1Var2 != null && zArr[7]) {
                i17 += gl5.a.i(7, s1Var2.computeSize());
            }
            h2 h2Var2 = this.f242163n;
            return (h2Var2 == null || !zArr[8]) ? i17 : i17 + gl5.a.i(8, h2Var2.computeSize());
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
                    t1 t1Var3 = new t1();
                    if (bArr != null && bArr.length > 0) {
                        t1Var3.parseFrom(bArr);
                    }
                    this.f242156d = t1Var3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    w1 w1Var3 = new w1();
                    if (bArr2 != null && bArr2.length > 0) {
                        w1Var3.parseFrom(bArr2);
                    }
                    this.f242157e = w1Var3;
                }
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    v1 v1Var3 = new v1();
                    if (bArr3 != null && bArr3.length > 0) {
                        v1Var3.parseFrom(bArr3);
                    }
                    this.f242158f = v1Var3;
                }
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    k2 k2Var3 = new k2();
                    if (bArr4 != null && bArr4.length > 0) {
                        k2Var3.parseFrom(bArr4);
                    }
                    this.f242159g = k2Var3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    j2 j2Var3 = new j2();
                    if (bArr5 != null && bArr5.length > 0) {
                        j2Var3.parseFrom(bArr5);
                    }
                    this.f242160h = j2Var3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    d2 d2Var3 = new d2();
                    if (bArr6 != null && bArr6.length > 0) {
                        d2Var3.parseFrom(bArr6);
                    }
                    this.f242161i = d2Var3;
                }
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    s1 s1Var3 = new s1();
                    if (bArr7 != null && bArr7.length > 0) {
                        s1Var3.parseFrom(bArr7);
                    }
                    this.f242162m = s1Var3;
                }
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    h2 h2Var3 = new h2();
                    if (bArr8 != null && bArr8.length > 0) {
                        h2Var3.parseFrom(bArr8);
                    }
                    this.f242163n = h2Var3;
                }
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (m2) super.parseFrom(bArr);
    }
}
