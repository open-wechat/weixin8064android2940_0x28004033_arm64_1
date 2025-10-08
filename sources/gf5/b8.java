package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class b8 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f238511d;

    /* renamed from: e, reason: collision with root package name */
    public e8 f238512e;

    /* renamed from: f, reason: collision with root package name */
    public ct f238513f;

    /* renamed from: g, reason: collision with root package name */
    public mo f238514g;

    /* renamed from: h, reason: collision with root package name */
    public e8 f238515h;

    /* renamed from: i, reason: collision with root package name */
    public dp f238516i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f238517m = new boolean[7];

    static {
        new b8();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public b8 parseFrom(byte[] bArr) {
        return (b8) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b8)) {
            return false;
        }
        b8 b8Var = (b8) fVar;
        return oy0.f.a(Integer.valueOf(this.f238511d), Integer.valueOf(b8Var.f238511d)) && oy0.f.a(this.f238512e, b8Var.f238512e) && oy0.f.a(this.f238513f, b8Var.f238513f) && oy0.f.a(this.f238514g, b8Var.f238514g) && oy0.f.a(this.f238515h, b8Var.f238515h) && oy0.f.a(this.f238516i, b8Var.f238516i);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new b8();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238517m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f238511d);
            }
            e8 e8Var = this.f238512e;
            if (e8Var != null && zArr[2]) {
                aVar.i(2, e8Var.computeSize());
                this.f238512e.writeFields(aVar);
            }
            ct ctVar = this.f238513f;
            if (ctVar != null && zArr[3]) {
                aVar.i(3, ctVar.computeSize());
                this.f238513f.writeFields(aVar);
            }
            mo moVar = this.f238514g;
            if (moVar != null && zArr[4]) {
                aVar.i(4, moVar.computeSize());
                this.f238514g.writeFields(aVar);
            }
            e8 e8Var2 = this.f238515h;
            if (e8Var2 != null && zArr[5]) {
                aVar.i(5, e8Var2.computeSize());
                this.f238515h.writeFields(aVar);
            }
            dp dpVar = this.f238516i;
            if (dpVar != null && zArr[6]) {
                aVar.i(6, dpVar.computeSize());
                this.f238516i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f238511d) : 0;
            e8 e8Var3 = this.f238512e;
            if (e8Var3 != null && zArr[2]) {
                iE += gl5.a.i(2, e8Var3.computeSize());
            }
            ct ctVar2 = this.f238513f;
            if (ctVar2 != null && zArr[3]) {
                iE += gl5.a.i(3, ctVar2.computeSize());
            }
            mo moVar2 = this.f238514g;
            if (moVar2 != null && zArr[4]) {
                iE += gl5.a.i(4, moVar2.computeSize());
            }
            e8 e8Var4 = this.f238515h;
            if (e8Var4 != null && zArr[5]) {
                iE += gl5.a.i(5, e8Var4.computeSize());
            }
            dp dpVar2 = this.f238516i;
            return (dpVar2 == null || !zArr[6]) ? iE : iE + gl5.a.i(6, dpVar2.computeSize());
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
                this.f238511d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    e8 e8Var5 = new e8();
                    if (bArr != null && bArr.length > 0) {
                        e8Var5.parseFrom(bArr);
                    }
                    this.f238512e = e8Var5;
                }
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    ct ctVar3 = new ct();
                    if (bArr2 != null && bArr2.length > 0) {
                        ctVar3.parseFrom(bArr2);
                    }
                    this.f238513f = ctVar3;
                }
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    mo moVar3 = new mo();
                    if (bArr3 != null && bArr3.length > 0) {
                        moVar3.parseFrom(bArr3);
                    }
                    this.f238514g = moVar3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    e8 e8Var6 = new e8();
                    if (bArr4 != null && bArr4.length > 0) {
                        e8Var6.parseFrom(bArr4);
                    }
                    this.f238515h = e8Var6;
                }
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    dp dpVar3 = new dp();
                    if (bArr5 != null && bArr5.length > 0) {
                        dpVar3.parseFrom(bArr5);
                    }
                    this.f238516i = dpVar3;
                }
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
