package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class sl3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public ko f409993d;

    /* renamed from: e, reason: collision with root package name */
    public bp3 f409994e;

    /* renamed from: f, reason: collision with root package name */
    public g86 f409995f;

    /* renamed from: g, reason: collision with root package name */
    public g86 f409996g;

    /* renamed from: h, reason: collision with root package name */
    public ww3 f409997h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f409998i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public String f409999m;

    /* renamed from: n, reason: collision with root package name */
    public rl3 f410000n;

    /* renamed from: o, reason: collision with root package name */
    public ql3 f410001o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sl3)) {
            return false;
        }
        sl3 sl3Var = (sl3) fVar;
        return oy0.f.a(this.f409993d, sl3Var.f409993d) && oy0.f.a(this.f409994e, sl3Var.f409994e) && oy0.f.a(this.f409995f, sl3Var.f409995f) && oy0.f.a(this.f409996g, sl3Var.f409996g) && oy0.f.a(this.f409997h, sl3Var.f409997h) && oy0.f.a(this.f409998i, sl3Var.f409998i) && oy0.f.a(this.f409999m, sl3Var.f409999m) && oy0.f.a(this.f410000n, sl3Var.f410000n) && oy0.f.a(this.f410001o, sl3Var.f410001o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f409998i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            ko koVar = this.f409993d;
            if (koVar != null) {
                aVar.i(1, koVar.computeSize());
                this.f409993d.writeFields(aVar);
            }
            bp3 bp3Var = this.f409994e;
            if (bp3Var != null) {
                aVar.i(2, bp3Var.computeSize());
                this.f409994e.writeFields(aVar);
            }
            g86 g86Var = this.f409995f;
            if (g86Var != null) {
                aVar.i(3, g86Var.computeSize());
                this.f409995f.writeFields(aVar);
            }
            g86 g86Var2 = this.f409996g;
            if (g86Var2 != null) {
                aVar.i(4, g86Var2.computeSize());
                this.f409996g.writeFields(aVar);
            }
            ww3 ww3Var = this.f409997h;
            if (ww3Var != null) {
                aVar.i(5, ww3Var.computeSize());
                this.f409997h.writeFields(aVar);
            }
            aVar.g(6, 8, linkedList);
            String str = this.f409999m;
            if (str != null) {
                aVar.j(7, str);
            }
            rl3 rl3Var = this.f410000n;
            if (rl3Var != null) {
                aVar.i(8, rl3Var.computeSize());
                this.f410000n.writeFields(aVar);
            }
            ql3 ql3Var = this.f410001o;
            if (ql3Var != null) {
                aVar.i(9, ql3Var.computeSize());
                this.f410001o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            ko koVar2 = this.f409993d;
            int i17 = koVar2 != null ? 0 + gl5.a.i(1, koVar2.computeSize()) : 0;
            bp3 bp3Var2 = this.f409994e;
            if (bp3Var2 != null) {
                i17 += gl5.a.i(2, bp3Var2.computeSize());
            }
            g86 g86Var3 = this.f409995f;
            if (g86Var3 != null) {
                i17 += gl5.a.i(3, g86Var3.computeSize());
            }
            g86 g86Var4 = this.f409996g;
            if (g86Var4 != null) {
                i17 += gl5.a.i(4, g86Var4.computeSize());
            }
            ww3 ww3Var2 = this.f409997h;
            if (ww3Var2 != null) {
                i17 += gl5.a.i(5, ww3Var2.computeSize());
            }
            int iG = i17 + gl5.a.g(6, 8, linkedList);
            String str2 = this.f409999m;
            if (str2 != null) {
                iG += gl5.a.j(7, str2);
            }
            rl3 rl3Var2 = this.f410000n;
            if (rl3Var2 != null) {
                iG += gl5.a.i(8, rl3Var2.computeSize());
            }
            ql3 ql3Var2 = this.f410001o;
            return ql3Var2 != null ? iG + gl5.a.i(9, ql3Var2.computeSize()) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        sl3 sl3Var = (sl3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    ko koVar3 = new ko();
                    if (bArr2 != null && bArr2.length > 0) {
                        koVar3.parseFrom(bArr2);
                    }
                    sl3Var.f409993d = koVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    bp3 bp3Var3 = new bp3();
                    if (bArr3 != null && bArr3.length > 0) {
                        bp3Var3.parseFrom(bArr3);
                    }
                    sl3Var.f409994e = bp3Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    g86 g86Var5 = new g86();
                    if (bArr4 != null && bArr4.length > 0) {
                        g86Var5.parseFrom(bArr4);
                    }
                    sl3Var.f409995f = g86Var5;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    g86 g86Var6 = new g86();
                    if (bArr5 != null && bArr5.length > 0) {
                        g86Var6.parseFrom(bArr5);
                    }
                    sl3Var.f409996g = g86Var6;
                }
                return 0;
            case 5:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    ww3 ww3Var3 = new ww3();
                    if (bArr6 != null && bArr6.length > 0) {
                        ww3Var3.parseFrom(bArr6);
                    }
                    sl3Var.f409997h = ww3Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    ko koVar4 = new ko();
                    if (bArr7 != null && bArr7.length > 0) {
                        koVar4.parseFrom(bArr7);
                    }
                    sl3Var.f409998i.add(koVar4);
                }
                return 0;
            case 7:
                sl3Var.f409999m = aVar3.k(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    rl3 rl3Var3 = new rl3();
                    if (bArr8 != null && bArr8.length > 0) {
                        rl3Var3.parseFrom(bArr8);
                    }
                    sl3Var.f410000n = rl3Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    ql3 ql3Var3 = new ql3();
                    if (bArr9 != null && bArr9.length > 0) {
                        ql3Var3.parseFrom(bArr9);
                    }
                    sl3Var.f410001o = ql3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
