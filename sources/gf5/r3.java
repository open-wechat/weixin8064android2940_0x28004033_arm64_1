package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class r3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f243876d;

    /* renamed from: e, reason: collision with root package name */
    public fg f243877e;

    /* renamed from: f, reason: collision with root package name */
    public fg f243878f;

    /* renamed from: g, reason: collision with root package name */
    public fg f243879g;

    /* renamed from: h, reason: collision with root package name */
    public fg f243880h;

    /* renamed from: i, reason: collision with root package name */
    public fg f243881i;

    /* renamed from: m, reason: collision with root package name */
    public fg f243882m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean[] f243883n = new boolean[8];

    static {
        new r3();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public r3 parseFrom(byte[] bArr) {
        return (r3) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r3)) {
            return false;
        }
        r3 r3Var = (r3) fVar;
        return oy0.f.a(this.f243876d, r3Var.f243876d) && oy0.f.a(this.f243877e, r3Var.f243877e) && oy0.f.a(this.f243878f, r3Var.f243878f) && oy0.f.a(this.f243879g, r3Var.f243879g) && oy0.f.a(this.f243880h, r3Var.f243880h) && oy0.f.a(this.f243881i, r3Var.f243881i) && oy0.f.a(this.f243882m, r3Var.f243882m);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new r3();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int i17 = 0;
        boolean[] zArr = this.f243883n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f243876d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            fg fgVar = this.f243877e;
            if (fgVar != null && zArr[2]) {
                aVar.i(2, fgVar.computeSize());
                this.f243877e.writeFields(aVar);
            }
            fg fgVar2 = this.f243878f;
            if (fgVar2 != null && zArr[3]) {
                aVar.i(3, fgVar2.computeSize());
                this.f243878f.writeFields(aVar);
            }
            fg fgVar3 = this.f243879g;
            if (fgVar3 != null && zArr[4]) {
                aVar.i(4, fgVar3.computeSize());
                this.f243879g.writeFields(aVar);
            }
            fg fgVar4 = this.f243880h;
            if (fgVar4 != null && zArr[5]) {
                aVar.i(5, fgVar4.computeSize());
                this.f243880h.writeFields(aVar);
            }
            fg fgVar5 = this.f243881i;
            if (fgVar5 != null && zArr[6]) {
                aVar.i(6, fgVar5.computeSize());
                this.f243881i.writeFields(aVar);
            }
            fg fgVar6 = this.f243882m;
            if (fgVar6 != null && zArr[7]) {
                aVar.i(7, fgVar6.computeSize());
                this.f243882m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f243876d;
            if (str2 != null && zArr[1]) {
                i17 = 0 + gl5.a.j(1, str2);
            }
            fg fgVar7 = this.f243877e;
            if (fgVar7 != null && zArr[2]) {
                i17 += gl5.a.i(2, fgVar7.computeSize());
            }
            fg fgVar8 = this.f243878f;
            if (fgVar8 != null && zArr[3]) {
                i17 += gl5.a.i(3, fgVar8.computeSize());
            }
            fg fgVar9 = this.f243879g;
            if (fgVar9 != null && zArr[4]) {
                i17 += gl5.a.i(4, fgVar9.computeSize());
            }
            fg fgVar10 = this.f243880h;
            if (fgVar10 != null && zArr[5]) {
                i17 += gl5.a.i(5, fgVar10.computeSize());
            }
            fg fgVar11 = this.f243881i;
            if (fgVar11 != null && zArr[6]) {
                i17 += gl5.a.i(6, fgVar11.computeSize());
            }
            fg fgVar12 = this.f243882m;
            return (fgVar12 == null || !zArr[7]) ? i17 : i17 + gl5.a.i(7, fgVar12.computeSize());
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
                this.f243876d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    fg fgVar13 = new fg();
                    if (bArr != null && bArr.length > 0) {
                        fgVar13.parseFrom(bArr);
                    }
                    this.f243877e = fgVar13;
                }
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    fg fgVar14 = new fg();
                    if (bArr2 != null && bArr2.length > 0) {
                        fgVar14.parseFrom(bArr2);
                    }
                    this.f243878f = fgVar14;
                }
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    fg fgVar15 = new fg();
                    if (bArr3 != null && bArr3.length > 0) {
                        fgVar15.parseFrom(bArr3);
                    }
                    this.f243879g = fgVar15;
                }
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    fg fgVar16 = new fg();
                    if (bArr4 != null && bArr4.length > 0) {
                        fgVar16.parseFrom(bArr4);
                    }
                    this.f243880h = fgVar16;
                }
                zArr[5] = true;
                return 0;
            case 6:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    fg fgVar17 = new fg();
                    if (bArr5 != null && bArr5.length > 0) {
                        fgVar17.parseFrom(bArr5);
                    }
                    this.f243881i = fgVar17;
                }
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    fg fgVar18 = new fg();
                    if (bArr6 != null && bArr6.length > 0) {
                        fgVar18.parseFrom(bArr6);
                    }
                    this.f243882m = fgVar18;
                }
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
