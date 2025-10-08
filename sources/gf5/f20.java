package gf5;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class f20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public e20 f239807d;

    /* renamed from: e, reason: collision with root package name */
    public jx f239808e;

    /* renamed from: f, reason: collision with root package name */
    public a20 f239809f;

    /* renamed from: g, reason: collision with root package name */
    public int f239810g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f239811h;

    /* renamed from: i, reason: collision with root package name */
    public x00 f239812i;

    /* renamed from: m, reason: collision with root package name */
    public vw f239813m;

    /* renamed from: n, reason: collision with root package name */
    public ox f239814n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean[] f239815o = new boolean[10];

    static {
        new f20();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public f20 parseFrom(byte[] bArr) {
        return (f20) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f20)) {
            return false;
        }
        f20 f20Var = (f20) fVar;
        return oy0.f.a(this.f239807d, f20Var.f239807d) && oy0.f.a(this.f239808e, f20Var.f239808e) && oy0.f.a(this.f239809f, f20Var.f239809f) && oy0.f.a(Integer.valueOf(this.f239810g), Integer.valueOf(f20Var.f239810g)) && oy0.f.a(this.f239811h, f20Var.f239811h) && oy0.f.a(this.f239812i, f20Var.f239812i) && oy0.f.a(this.f239813m, f20Var.f239813m) && oy0.f.a(this.f239814n, f20Var.f239814n);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new f20();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f239815o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            e20 e20Var = this.f239807d;
            if (e20Var != null && zArr[1]) {
                aVar.e(1, e20Var.f239487d);
            }
            jx jxVar = this.f239808e;
            if (jxVar != null && zArr[2]) {
                aVar.i(2, jxVar.computeSize());
                this.f239808e.writeFields(aVar);
            }
            a20 a20Var = this.f239809f;
            if (a20Var != null && zArr[3]) {
                aVar.i(3, a20Var.computeSize());
                this.f239809f.writeFields(aVar);
            }
            if (zArr[5]) {
                aVar.e(5, this.f239810g);
            }
            com.tencent.mm.protobuf.g gVar = this.f239811h;
            if (gVar != null && zArr[6]) {
                aVar.b(6, gVar);
            }
            x00 x00Var = this.f239812i;
            if (x00Var != null && zArr[7]) {
                aVar.i(7, x00Var.computeSize());
                this.f239812i.writeFields(aVar);
            }
            vw vwVar = this.f239813m;
            if (vwVar != null && zArr[8]) {
                aVar.i(8, vwVar.computeSize());
                this.f239813m.writeFields(aVar);
            }
            ox oxVar = this.f239814n;
            if (oxVar != null && zArr[9]) {
                aVar.i(9, oxVar.computeSize());
                this.f239814n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            e20 e20Var2 = this.f239807d;
            if (e20Var2 != null && zArr[1]) {
                i17 = 0 + gl5.a.e(1, e20Var2.f239487d);
            }
            jx jxVar2 = this.f239808e;
            if (jxVar2 != null && zArr[2]) {
                i17 += gl5.a.i(2, jxVar2.computeSize());
            }
            a20 a20Var2 = this.f239809f;
            if (a20Var2 != null && zArr[3]) {
                i17 += gl5.a.i(3, a20Var2.computeSize());
            }
            if (zArr[5]) {
                i17 += gl5.a.e(5, this.f239810g);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f239811h;
            if (gVar2 != null && zArr[6]) {
                i17 += gl5.a.b(6, gVar2);
            }
            x00 x00Var2 = this.f239812i;
            if (x00Var2 != null && zArr[7]) {
                i17 += gl5.a.i(7, x00Var2.computeSize());
            }
            vw vwVar2 = this.f239813m;
            if (vwVar2 != null && zArr[8]) {
                i17 += gl5.a.i(8, vwVar2.computeSize());
            }
            ox oxVar2 = this.f239814n;
            return (oxVar2 == null || !zArr[9]) ? i17 : i17 + gl5.a.i(9, oxVar2.computeSize());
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
                int iG = aVar3.g(iIntValue);
                this.f239807d = iG != 0 ? iG != 1 ? iG != 2 ? iG != 3 ? iG != 4 ? null : e20.kCircleX : e20.kAudioDiscover : e20.kMusicDiscover : e20.kCategory : e20.kDefault;
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jx jxVar3 = new jx();
                    if (bArr != null && bArr.length > 0) {
                        jxVar3.parseFrom(bArr);
                    }
                    this.f239808e = jxVar3;
                }
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    a20 a20Var3 = new a20();
                    if (bArr2 != null && bArr2.length > 0) {
                        a20Var3.parseFrom(bArr2);
                    }
                    this.f239809f = a20Var3;
                }
                zArr[3] = true;
                return 0;
            case 4:
            default:
                return -1;
            case 5:
                this.f239810g = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f239811h = aVar3.d(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    x00 x00Var3 = new x00();
                    if (bArr3 != null && bArr3.length > 0) {
                        x00Var3.parseFrom(bArr3);
                    }
                    this.f239812i = x00Var3;
                }
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    vw vwVar3 = new vw();
                    if (bArr4 != null && bArr4.length > 0) {
                        vwVar3.parseFrom(bArr4);
                    }
                    this.f239813m = vwVar3;
                }
                zArr[8] = true;
                return 0;
            case 9:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    ox oxVar3 = new ox();
                    if (bArr5 != null && bArr5.length > 0) {
                        oxVar3.parseFrom(bArr5);
                    }
                    this.f239814n = oxVar3;
                }
                zArr[9] = true;
                return 0;
        }
    }
}
