package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class u27 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public w27 f411257d;

    /* renamed from: e */
    public v27 f411258e;

    /* renamed from: f */
    public a37 f411259f;

    /* renamed from: g */
    public c37 f411260g;

    /* renamed from: h */
    public b37 f411261h;

    /* renamed from: i */
    public g37 f411262i;

    /* renamed from: m */
    public t27 f411263m;

    /* renamed from: n */
    public e37 f411264n;

    /* renamed from: o */
    public y27 f411265o;

    /* renamed from: p */
    public z27 f411266p;

    /* renamed from: q */
    public f37 f411267q;

    /* renamed from: r */
    public x27 f411268r;

    /* renamed from: s */
    public d37 f411269s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u27)) {
            return false;
        }
        u27 u27Var = (u27) fVar;
        return oy0.f.a(this.f411257d, u27Var.f411257d) && oy0.f.a(this.f411258e, u27Var.f411258e) && oy0.f.a(this.f411259f, u27Var.f411259f) && oy0.f.a(this.f411260g, u27Var.f411260g) && oy0.f.a(this.f411261h, u27Var.f411261h) && oy0.f.a(this.f411262i, u27Var.f411262i) && oy0.f.a(this.f411263m, u27Var.f411263m) && oy0.f.a(this.f411264n, u27Var.f411264n) && oy0.f.a(this.f411265o, u27Var.f411265o) && oy0.f.a(this.f411266p, u27Var.f411266p) && oy0.f.a(this.f411267q, u27Var.f411267q) && oy0.f.a(this.f411268r, u27Var.f411268r) && oy0.f.a(this.f411269s, u27Var.f411269s);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            w27 w27Var = this.f411257d;
            if (w27Var != null) {
                aVar.i(1, w27Var.computeSize());
                this.f411257d.writeFields(aVar);
            }
            v27 v27Var = this.f411258e;
            if (v27Var != null) {
                aVar.i(2, v27Var.computeSize());
                this.f411258e.writeFields(aVar);
            }
            a37 a37Var = this.f411259f;
            if (a37Var != null) {
                aVar.i(3, a37Var.computeSize());
                this.f411259f.writeFields(aVar);
            }
            c37 c37Var = this.f411260g;
            if (c37Var != null) {
                aVar.i(4, c37Var.computeSize());
                this.f411260g.writeFields(aVar);
            }
            b37 b37Var = this.f411261h;
            if (b37Var != null) {
                aVar.i(5, b37Var.computeSize());
                this.f411261h.writeFields(aVar);
            }
            g37 g37Var = this.f411262i;
            if (g37Var != null) {
                aVar.i(6, g37Var.computeSize());
                this.f411262i.writeFields(aVar);
            }
            t27 t27Var = this.f411263m;
            if (t27Var != null) {
                aVar.i(7, t27Var.computeSize());
                this.f411263m.writeFields(aVar);
            }
            e37 e37Var = this.f411264n;
            if (e37Var != null) {
                aVar.i(8, e37Var.computeSize());
                this.f411264n.writeFields(aVar);
            }
            y27 y27Var = this.f411265o;
            if (y27Var != null) {
                aVar.i(9, y27Var.computeSize());
                this.f411265o.writeFields(aVar);
            }
            z27 z27Var = this.f411266p;
            if (z27Var != null) {
                aVar.i(10, z27Var.computeSize());
                this.f411266p.writeFields(aVar);
            }
            f37 f37Var = this.f411267q;
            if (f37Var != null) {
                aVar.i(11, f37Var.computeSize());
                this.f411267q.writeFields(aVar);
            }
            x27 x27Var = this.f411268r;
            if (x27Var != null) {
                aVar.i(12, x27Var.computeSize());
                this.f411268r.writeFields(aVar);
            }
            d37 d37Var = this.f411269s;
            if (d37Var == null) {
                return 0;
            }
            aVar.i(13, d37Var.computeSize());
            this.f411269s.writeFields(aVar);
            return 0;
        }
        if (i16 == 1) {
            w27 w27Var2 = this.f411257d;
            int i17 = w27Var2 != null ? 0 + gl5.a.i(1, w27Var2.computeSize()) : 0;
            v27 v27Var2 = this.f411258e;
            if (v27Var2 != null) {
                i17 += gl5.a.i(2, v27Var2.computeSize());
            }
            a37 a37Var2 = this.f411259f;
            if (a37Var2 != null) {
                i17 += gl5.a.i(3, a37Var2.computeSize());
            }
            c37 c37Var2 = this.f411260g;
            if (c37Var2 != null) {
                i17 += gl5.a.i(4, c37Var2.computeSize());
            }
            b37 b37Var2 = this.f411261h;
            if (b37Var2 != null) {
                i17 += gl5.a.i(5, b37Var2.computeSize());
            }
            g37 g37Var2 = this.f411262i;
            if (g37Var2 != null) {
                i17 += gl5.a.i(6, g37Var2.computeSize());
            }
            t27 t27Var2 = this.f411263m;
            if (t27Var2 != null) {
                i17 += gl5.a.i(7, t27Var2.computeSize());
            }
            e37 e37Var2 = this.f411264n;
            if (e37Var2 != null) {
                i17 += gl5.a.i(8, e37Var2.computeSize());
            }
            y27 y27Var2 = this.f411265o;
            if (y27Var2 != null) {
                i17 += gl5.a.i(9, y27Var2.computeSize());
            }
            z27 z27Var2 = this.f411266p;
            if (z27Var2 != null) {
                i17 += gl5.a.i(10, z27Var2.computeSize());
            }
            f37 f37Var2 = this.f411267q;
            if (f37Var2 != null) {
                i17 += gl5.a.i(11, f37Var2.computeSize());
            }
            x27 x27Var2 = this.f411268r;
            if (x27Var2 != null) {
                i17 += gl5.a.i(12, x27Var2.computeSize());
            }
            d37 d37Var2 = this.f411269s;
            return d37Var2 != null ? i17 + gl5.a.i(13, d37Var2.computeSize()) : i17;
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
        u27 u27Var = (u27) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    w27 w27Var3 = new w27();
                    if (bArr != null && bArr.length > 0) {
                        w27Var3.parseFrom(bArr);
                    }
                    u27Var.f411257d = w27Var3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    v27 v27Var3 = new v27();
                    if (bArr2 != null && bArr2.length > 0) {
                        v27Var3.parseFrom(bArr2);
                    }
                    u27Var.f411258e = v27Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    a37 a37Var3 = new a37();
                    if (bArr3 != null && bArr3.length > 0) {
                        a37Var3.parseFrom(bArr3);
                    }
                    u27Var.f411259f = a37Var3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    c37 c37Var3 = new c37();
                    if (bArr4 != null && bArr4.length > 0) {
                        c37Var3.parseFrom(bArr4);
                    }
                    u27Var.f411260g = c37Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i28);
                    b37 b37Var3 = new b37();
                    if (bArr5 != null && bArr5.length > 0) {
                        b37Var3.parseFrom(bArr5);
                    }
                    u27Var.f411261h = b37Var3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i29);
                    g37 g37Var3 = new g37();
                    if (bArr6 != null && bArr6.length > 0) {
                        g37Var3.parseFrom(bArr6);
                    }
                    u27Var.f411262i = g37Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i36);
                    t27 t27Var3 = new t27();
                    if (bArr7 != null && bArr7.length > 0) {
                        t27Var3.parseFrom(bArr7);
                    }
                    u27Var.f411263m = t27Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr8 = (byte[]) linkedListJ8.get(i37);
                    e37 e37Var3 = new e37();
                    if (bArr8 != null && bArr8.length > 0) {
                        e37Var3.parseFrom(bArr8);
                    }
                    u27Var.f411264n = e37Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr9 = (byte[]) linkedListJ9.get(i38);
                    y27 y27Var3 = new y27();
                    if (bArr9 != null && bArr9.length > 0) {
                        y27Var3.parseFrom(bArr9);
                    }
                    u27Var.f411265o = y27Var3;
                }
                return 0;
            case 10:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr10 = (byte[]) linkedListJ10.get(i39);
                    z27 z27Var3 = new z27();
                    if (bArr10 != null && bArr10.length > 0) {
                        z27Var3.parseFrom(bArr10);
                    }
                    u27Var.f411266p = z27Var3;
                }
                return 0;
            case 11:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr11 = (byte[]) linkedListJ11.get(i46);
                    f37 f37Var3 = new f37();
                    if (bArr11 != null && bArr11.length > 0) {
                        f37Var3.parseFrom(bArr11);
                    }
                    u27Var.f411267q = f37Var3;
                }
                return 0;
            case 12:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr12 = (byte[]) linkedListJ12.get(i47);
                    x27 x27Var3 = new x27();
                    if (bArr12 != null && bArr12.length > 0) {
                        x27Var3.parseFrom(bArr12);
                    }
                    u27Var.f411268r = x27Var3;
                }
                return 0;
            case 13:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i48 = 0; i48 < size13; i48++) {
                    byte[] bArr13 = (byte[]) linkedListJ13.get(i48);
                    d37 d37Var3 = new d37();
                    if (bArr13 != null && bArr13.length > 0) {
                        d37Var3.parseFrom(bArr13);
                    }
                    u27Var.f411269s = d37Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
