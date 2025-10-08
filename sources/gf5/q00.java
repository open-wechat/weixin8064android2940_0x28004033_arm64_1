package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class q00 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public jx f243512d;

    /* renamed from: e */
    public oy f243513e;

    /* renamed from: f */
    public n10 f243514f;

    /* renamed from: g */
    public nx f243515g;

    /* renamed from: h */
    public int f243516h;

    /* renamed from: i */
    public fz f243517i;

    /* renamed from: m */
    public a20 f243518m;

    /* renamed from: n */
    public final boolean[] f243519n = new boolean[8];

    static {
        new q00();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public q00 parseFrom(byte[] bArr) {
        return (q00) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q00)) {
            return false;
        }
        q00 q00Var = (q00) fVar;
        return oy0.f.a(this.f243512d, q00Var.f243512d) && oy0.f.a(this.f243513e, q00Var.f243513e) && oy0.f.a(this.f243514f, q00Var.f243514f) && oy0.f.a(this.f243515g, q00Var.f243515g) && oy0.f.a(Integer.valueOf(this.f243516h), Integer.valueOf(q00Var.f243516h)) && oy0.f.a(this.f243517i, q00Var.f243517i) && oy0.f.a(this.f243518m, q00Var.f243518m);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new q00();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f243519n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jx jxVar = this.f243512d;
            if (jxVar != null && zArr[1]) {
                aVar.i(1, jxVar.computeSize());
                this.f243512d.writeFields(aVar);
            }
            oy oyVar = this.f243513e;
            if (oyVar != null && zArr[2]) {
                aVar.i(2, oyVar.computeSize());
                this.f243513e.writeFields(aVar);
            }
            n10 n10Var = this.f243514f;
            if (n10Var != null && zArr[3]) {
                aVar.i(3, n10Var.computeSize());
                this.f243514f.writeFields(aVar);
            }
            nx nxVar = this.f243515g;
            if (nxVar != null && zArr[4]) {
                aVar.i(4, nxVar.computeSize());
                this.f243515g.writeFields(aVar);
            }
            if (zArr[5]) {
                aVar.e(5, this.f243516h);
            }
            fz fzVar = this.f243517i;
            if (fzVar != null && zArr[6]) {
                aVar.i(6, fzVar.computeSize());
                this.f243517i.writeFields(aVar);
            }
            a20 a20Var = this.f243518m;
            if (a20Var != null && zArr[7]) {
                aVar.i(7, a20Var.computeSize());
                this.f243518m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jx jxVar2 = this.f243512d;
            if (jxVar2 != null && zArr[1]) {
                i17 = 0 + gl5.a.i(1, jxVar2.computeSize());
            }
            oy oyVar2 = this.f243513e;
            if (oyVar2 != null && zArr[2]) {
                i17 += gl5.a.i(2, oyVar2.computeSize());
            }
            n10 n10Var2 = this.f243514f;
            if (n10Var2 != null && zArr[3]) {
                i17 += gl5.a.i(3, n10Var2.computeSize());
            }
            nx nxVar2 = this.f243515g;
            if (nxVar2 != null && zArr[4]) {
                i17 += gl5.a.i(4, nxVar2.computeSize());
            }
            if (zArr[5]) {
                i17 += gl5.a.e(5, this.f243516h);
            }
            fz fzVar2 = this.f243517i;
            if (fzVar2 != null && zArr[6]) {
                i17 += gl5.a.i(6, fzVar2.computeSize());
            }
            a20 a20Var2 = this.f243518m;
            return (a20Var2 == null || !zArr[7]) ? i17 : i17 + gl5.a.i(7, a20Var2.computeSize());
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
                    jx jxVar3 = new jx();
                    if (bArr != null && bArr.length > 0) {
                        jxVar3.parseFrom(bArr);
                    }
                    this.f243512d = jxVar3;
                }
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    oy oyVar3 = new oy();
                    if (bArr2 != null && bArr2.length > 0) {
                        oyVar3.parseFrom(bArr2);
                    }
                    this.f243513e = oyVar3;
                }
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    n10 n10Var3 = new n10();
                    if (bArr3 != null && bArr3.length > 0) {
                        n10Var3.parseFrom(bArr3);
                    }
                    this.f243514f = n10Var3;
                }
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    nx nxVar3 = new nx();
                    if (bArr4 != null && bArr4.length > 0) {
                        nxVar3.parseFrom(bArr4);
                    }
                    this.f243515g = nxVar3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                this.f243516h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    fz fzVar3 = new fz();
                    if (bArr5 != null && bArr5.length > 0) {
                        fzVar3.parseFrom(bArr5);
                    }
                    this.f243517i = fzVar3;
                }
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    a20 a20Var3 = new a20();
                    if (bArr6 != null && bArr6.length > 0) {
                        a20Var3.parseFrom(bArr6);
                    }
                    this.f243518m = a20Var3;
                }
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
