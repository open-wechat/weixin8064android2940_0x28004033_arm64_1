package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class cm3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public ed f396556d;

    /* renamed from: e, reason: collision with root package name */
    public eq f396557e;

    /* renamed from: f, reason: collision with root package name */
    public w94 f396558f;

    /* renamed from: g, reason: collision with root package name */
    public i16 f396559g;

    /* renamed from: h, reason: collision with root package name */
    public bj5 f396560h;

    /* renamed from: i, reason: collision with root package name */
    public d20 f396561i;

    /* renamed from: m, reason: collision with root package name */
    public pm0 f396562m;

    /* renamed from: n, reason: collision with root package name */
    public vw2 f396563n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cm3)) {
            return false;
        }
        cm3 cm3Var = (cm3) fVar;
        return oy0.f.a(this.f396556d, cm3Var.f396556d) && oy0.f.a(this.f396557e, cm3Var.f396557e) && oy0.f.a(this.f396558f, cm3Var.f396558f) && oy0.f.a(this.f396559g, cm3Var.f396559g) && oy0.f.a(this.f396560h, cm3Var.f396560h) && oy0.f.a(this.f396561i, cm3Var.f396561i) && oy0.f.a(this.f396562m, cm3Var.f396562m) && oy0.f.a(this.f396563n, cm3Var.f396563n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            ed edVar = this.f396556d;
            if (edVar != null) {
                aVar.i(1, edVar.computeSize());
                this.f396556d.writeFields(aVar);
            }
            eq eqVar = this.f396557e;
            if (eqVar != null) {
                aVar.i(2, eqVar.computeSize());
                this.f396557e.writeFields(aVar);
            }
            w94 w94Var = this.f396558f;
            if (w94Var != null) {
                aVar.i(3, w94Var.computeSize());
                this.f396558f.writeFields(aVar);
            }
            i16 i16Var = this.f396559g;
            if (i16Var != null) {
                aVar.i(4, i16Var.computeSize());
                this.f396559g.writeFields(aVar);
            }
            bj5 bj5Var = this.f396560h;
            if (bj5Var != null) {
                aVar.i(6, bj5Var.computeSize());
                this.f396560h.writeFields(aVar);
            }
            d20 d20Var = this.f396561i;
            if (d20Var != null) {
                aVar.i(7, d20Var.computeSize());
                this.f396561i.writeFields(aVar);
            }
            pm0 pm0Var = this.f396562m;
            if (pm0Var != null) {
                aVar.i(8, pm0Var.computeSize());
                this.f396562m.writeFields(aVar);
            }
            vw2 vw2Var = this.f396563n;
            if (vw2Var != null) {
                aVar.i(9, vw2Var.computeSize());
                this.f396563n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            ed edVar2 = this.f396556d;
            int i17 = edVar2 != null ? 0 + gl5.a.i(1, edVar2.computeSize()) : 0;
            eq eqVar2 = this.f396557e;
            if (eqVar2 != null) {
                i17 += gl5.a.i(2, eqVar2.computeSize());
            }
            w94 w94Var2 = this.f396558f;
            if (w94Var2 != null) {
                i17 += gl5.a.i(3, w94Var2.computeSize());
            }
            i16 i16Var2 = this.f396559g;
            if (i16Var2 != null) {
                i17 += gl5.a.i(4, i16Var2.computeSize());
            }
            bj5 bj5Var2 = this.f396560h;
            if (bj5Var2 != null) {
                i17 += gl5.a.i(6, bj5Var2.computeSize());
            }
            d20 d20Var2 = this.f396561i;
            if (d20Var2 != null) {
                i17 += gl5.a.i(7, d20Var2.computeSize());
            }
            pm0 pm0Var2 = this.f396562m;
            if (pm0Var2 != null) {
                i17 += gl5.a.i(8, pm0Var2.computeSize());
            }
            vw2 vw2Var2 = this.f396563n;
            return vw2Var2 != null ? i17 + gl5.a.i(9, vw2Var2.computeSize()) : i17;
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
        cm3 cm3Var = (cm3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    ed edVar3 = new ed();
                    if (bArr != null && bArr.length > 0) {
                        edVar3.parseFrom(bArr);
                    }
                    cm3Var.f396556d = edVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    eq eqVar3 = new eq();
                    if (bArr2 != null && bArr2.length > 0) {
                        eqVar3.parseFrom(bArr2);
                    }
                    cm3Var.f396557e = eqVar3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    w94 w94Var3 = new w94();
                    if (bArr3 != null && bArr3.length > 0) {
                        w94Var3.parseFrom(bArr3);
                    }
                    cm3Var.f396558f = w94Var3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    i16 i16Var3 = new i16();
                    if (bArr4 != null && bArr4.length > 0) {
                        i16Var3.parseFrom(bArr4);
                    }
                    cm3Var.f396559g = i16Var3;
                }
                return 0;
            case 5:
            default:
                return -1;
            case 6:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    bj5 bj5Var3 = new bj5();
                    if (bArr5 != null && bArr5.length > 0) {
                        bj5Var3.parseFrom(bArr5);
                    }
                    cm3Var.f396560h = bj5Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    d20 d20Var3 = new d20();
                    if (bArr6 != null && bArr6.length > 0) {
                        d20Var3.parseFrom(bArr6);
                    }
                    cm3Var.f396561i = d20Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    pm0 pm0Var3 = new pm0();
                    if (bArr7 != null && bArr7.length > 0) {
                        pm0Var3.parseFrom(bArr7);
                    }
                    cm3Var.f396562m = pm0Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    vw2 vw2Var3 = new vw2();
                    if (bArr8 != null && bArr8.length > 0) {
                        vw2Var3.parseFrom(bArr8);
                    }
                    cm3Var.f396563n = vw2Var3;
                }
                return 0;
        }
    }
}
