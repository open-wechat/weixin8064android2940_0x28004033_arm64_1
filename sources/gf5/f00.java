package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class f00 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f239784d;

    /* renamed from: e */
    public int f239785e;

    /* renamed from: f */
    public c00 f239786f;

    /* renamed from: g */
    public b00 f239787g;

    /* renamed from: h */
    public dz f239788h;

    /* renamed from: i */
    public e00 f239789i;

    /* renamed from: m */
    public zz f239790m;

    /* renamed from: n */
    public a00 f239791n;

    /* renamed from: o */
    public final boolean[] f239792o = new boolean[9];

    static {
        new f00();
    }

    public e00 b() {
        return this.f239792o[6] ? this.f239789i : new e00();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c */
    public f00 parseFrom(byte[] bArr) {
        return (f00) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f00)) {
            return false;
        }
        f00 f00Var = (f00) fVar;
        return oy0.f.a(this.f239784d, f00Var.f239784d) && oy0.f.a(Integer.valueOf(this.f239785e), Integer.valueOf(f00Var.f239785e)) && oy0.f.a(this.f239786f, f00Var.f239786f) && oy0.f.a(this.f239787g, f00Var.f239787g) && oy0.f.a(this.f239788h, f00Var.f239788h) && oy0.f.a(this.f239789i, f00Var.f239789i) && oy0.f.a(this.f239790m, f00Var.f239790m) && oy0.f.a(this.f239791n, f00Var.f239791n);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new f00();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f239792o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239784d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f239785e);
            }
            c00 c00Var = this.f239786f;
            if (c00Var != null && zArr[3]) {
                aVar.i(3, c00Var.computeSize());
                this.f239786f.writeFields(aVar);
            }
            b00 b00Var = this.f239787g;
            if (b00Var != null && zArr[4]) {
                aVar.i(4, b00Var.computeSize());
                this.f239787g.writeFields(aVar);
            }
            dz dzVar = this.f239788h;
            if (dzVar != null && zArr[5]) {
                aVar.i(5, dzVar.computeSize());
                this.f239788h.writeFields(aVar);
            }
            e00 e00Var = this.f239789i;
            if (e00Var != null && zArr[6]) {
                aVar.i(6, e00Var.computeSize());
                this.f239789i.writeFields(aVar);
            }
            zz zzVar = this.f239790m;
            if (zzVar != null && zArr[7]) {
                aVar.i(7, zzVar.computeSize());
                this.f239790m.writeFields(aVar);
            }
            a00 a00Var = this.f239791n;
            if (a00Var != null && zArr[8]) {
                aVar.i(8, a00Var.computeSize());
                this.f239791n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f239784d;
            if (str2 != null && zArr[1]) {
                i17 = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                i17 += gl5.a.e(2, this.f239785e);
            }
            c00 c00Var2 = this.f239786f;
            if (c00Var2 != null && zArr[3]) {
                i17 += gl5.a.i(3, c00Var2.computeSize());
            }
            b00 b00Var2 = this.f239787g;
            if (b00Var2 != null && zArr[4]) {
                i17 += gl5.a.i(4, b00Var2.computeSize());
            }
            dz dzVar2 = this.f239788h;
            if (dzVar2 != null && zArr[5]) {
                i17 += gl5.a.i(5, dzVar2.computeSize());
            }
            e00 e00Var2 = this.f239789i;
            if (e00Var2 != null && zArr[6]) {
                i17 += gl5.a.i(6, e00Var2.computeSize());
            }
            zz zzVar2 = this.f239790m;
            if (zzVar2 != null && zArr[7]) {
                i17 += gl5.a.i(7, zzVar2.computeSize());
            }
            a00 a00Var2 = this.f239791n;
            return (a00Var2 == null || !zArr[8]) ? i17 : i17 + gl5.a.i(8, a00Var2.computeSize());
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
                this.f239784d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f239785e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    c00 c00Var3 = new c00();
                    if (bArr != null && bArr.length > 0) {
                        c00Var3.parseFrom(bArr);
                    }
                    this.f239786f = c00Var3;
                }
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    b00 b00Var3 = new b00();
                    if (bArr2 != null && bArr2.length > 0) {
                        b00Var3.parseFrom(bArr2);
                    }
                    this.f239787g = b00Var3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    dz dzVar3 = new dz();
                    if (bArr3 != null && bArr3.length > 0) {
                        dzVar3.parseFrom(bArr3);
                    }
                    this.f239788h = dzVar3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    e00 e00Var3 = new e00();
                    if (bArr4 != null && bArr4.length > 0) {
                        e00Var3.parseFrom(bArr4);
                    }
                    this.f239789i = e00Var3;
                }
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    zz zzVar3 = new zz();
                    if (bArr5 != null && bArr5.length > 0) {
                        zzVar3.parseFrom(bArr5);
                    }
                    this.f239790m = zzVar3;
                }
                zArr[7] = true;
                return 0;
            case 8:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    a00 a00Var3 = new a00();
                    if (bArr6 != null && bArr6.length > 0) {
                        a00Var3.parseFrom(bArr6);
                    }
                    this.f239791n = a00Var3;
                }
                zArr[8] = true;
                return 0;
            default:
                return -1;
        }
    }
}
