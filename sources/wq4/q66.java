package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class q66 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public bp3 f408069d;

    /* renamed from: e */
    public final LinkedList f408070e = new LinkedList();

    /* renamed from: f */
    public final LinkedList f408071f = new LinkedList();

    /* renamed from: g */
    public bp3 f408072g;

    /* renamed from: h */
    public z95 f408073h;

    /* renamed from: i */
    public String f408074i;

    /* renamed from: m */
    public bs4 f408075m;

    /* renamed from: n */
    public jh5 f408076n;

    /* renamed from: o */
    public ih5 f408077o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q66)) {
            return false;
        }
        q66 q66Var = (q66) fVar;
        return oy0.f.a(this.f408069d, q66Var.f408069d) && oy0.f.a(this.f408070e, q66Var.f408070e) && oy0.f.a(this.f408071f, q66Var.f408071f) && oy0.f.a(this.f408072g, q66Var.f408072g) && oy0.f.a(this.f408073h, q66Var.f408073h) && oy0.f.a(this.f408074i, q66Var.f408074i) && oy0.f.a(this.f408075m, q66Var.f408075m) && oy0.f.a(this.f408076n, q66Var.f408076n) && oy0.f.a(this.f408077o, q66Var.f408077o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f408071f;
        LinkedList linkedList2 = this.f408070e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            bp3 bp3Var = this.f408069d;
            if (bp3Var != null) {
                aVar.i(1, bp3Var.computeSize());
                this.f408069d.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList2);
            aVar.g(3, 8, linkedList);
            bp3 bp3Var2 = this.f408072g;
            if (bp3Var2 != null) {
                aVar.i(4, bp3Var2.computeSize());
                this.f408072g.writeFields(aVar);
            }
            z95 z95Var = this.f408073h;
            if (z95Var != null) {
                aVar.i(5, z95Var.computeSize());
                this.f408073h.writeFields(aVar);
            }
            String str = this.f408074i;
            if (str != null) {
                aVar.j(6, str);
            }
            bs4 bs4Var = this.f408075m;
            if (bs4Var != null) {
                aVar.i(7, bs4Var.computeSize());
                this.f408075m.writeFields(aVar);
            }
            jh5 jh5Var = this.f408076n;
            if (jh5Var != null) {
                aVar.i(8, jh5Var.computeSize());
                this.f408076n.writeFields(aVar);
            }
            ih5 ih5Var = this.f408077o;
            if (ih5Var != null) {
                aVar.i(9, ih5Var.computeSize());
                this.f408077o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            bp3 bp3Var3 = this.f408069d;
            int i17 = (bp3Var3 != null ? 0 + gl5.a.i(1, bp3Var3.computeSize()) : 0) + gl5.a.g(2, 8, linkedList2) + gl5.a.g(3, 8, linkedList);
            bp3 bp3Var4 = this.f408072g;
            if (bp3Var4 != null) {
                i17 += gl5.a.i(4, bp3Var4.computeSize());
            }
            z95 z95Var2 = this.f408073h;
            if (z95Var2 != null) {
                i17 += gl5.a.i(5, z95Var2.computeSize());
            }
            String str2 = this.f408074i;
            if (str2 != null) {
                i17 += gl5.a.j(6, str2);
            }
            bs4 bs4Var2 = this.f408075m;
            if (bs4Var2 != null) {
                i17 += gl5.a.i(7, bs4Var2.computeSize());
            }
            jh5 jh5Var2 = this.f408076n;
            if (jh5Var2 != null) {
                i17 += gl5.a.i(8, jh5Var2.computeSize());
            }
            ih5 ih5Var2 = this.f408077o;
            return ih5Var2 != null ? i17 + gl5.a.i(9, ih5Var2.computeSize()) : i17;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        q66 q66Var = (q66) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    bp3 bp3Var5 = new bp3();
                    if (bArr2 != null && bArr2.length > 0) {
                        bp3Var5.parseFrom(bArr2);
                    }
                    q66Var.f408069d = bp3Var5;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    g86 g86Var = new g86();
                    if (bArr3 != null && bArr3.length > 0) {
                        g86Var.parseFrom(bArr3);
                    }
                    q66Var.f408070e.add(g86Var);
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    g86 g86Var2 = new g86();
                    if (bArr4 != null && bArr4.length > 0) {
                        g86Var2.parseFrom(bArr4);
                    }
                    q66Var.f408071f.add(g86Var2);
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    bp3 bp3Var6 = new bp3();
                    if (bArr5 != null && bArr5.length > 0) {
                        bp3Var6.parseFrom(bArr5);
                    }
                    q66Var.f408072g = bp3Var6;
                }
                return 0;
            case 5:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    z95 z95Var3 = new z95();
                    if (bArr6 != null && bArr6.length > 0) {
                        z95Var3.parseFrom(bArr6);
                    }
                    q66Var.f408073h = z95Var3;
                }
                return 0;
            case 6:
                q66Var.f408074i = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    bs4 bs4Var3 = new bs4();
                    if (bArr7 != null && bArr7.length > 0) {
                        bs4Var3.parseFrom(bArr7);
                    }
                    q66Var.f408075m = bs4Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    jh5 jh5Var3 = new jh5();
                    if (bArr8 != null && bArr8.length > 0) {
                        jh5Var3.parseFrom(bArr8);
                    }
                    q66Var.f408076n = jh5Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    ih5 ih5Var3 = new ih5();
                    if (bArr9 != null && bArr9.length > 0) {
                        ih5Var3.parseFrom(bArr9);
                    }
                    q66Var.f408077o = ih5Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
