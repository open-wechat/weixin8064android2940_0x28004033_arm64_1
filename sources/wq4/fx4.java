package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class fx4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public yw4 f399475d;

    /* renamed from: e, reason: collision with root package name */
    public kx4 f399476e;

    /* renamed from: f, reason: collision with root package name */
    public px4 f399477f;

    /* renamed from: m, reason: collision with root package name */
    public sx4 f399481m;

    /* renamed from: n, reason: collision with root package name */
    public zw4 f399482n;

    /* renamed from: o, reason: collision with root package name */
    public rx4 f399483o;

    /* renamed from: p, reason: collision with root package name */
    public wx4 f399484p;

    /* renamed from: q, reason: collision with root package name */
    public xw4 f399485q;

    /* renamed from: s, reason: collision with root package name */
    public lx4 f399487s;

    /* renamed from: u, reason: collision with root package name */
    public ox4 f399489u;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f399478g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f399479h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f399480i = new LinkedList();

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f399486r = new LinkedList();

    /* renamed from: t, reason: collision with root package name */
    public final LinkedList f399488t = new LinkedList();

    /* renamed from: v, reason: collision with root package name */
    public final LinkedList f399490v = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fx4)) {
            return false;
        }
        fx4 fx4Var = (fx4) fVar;
        return oy0.f.a(this.f399475d, fx4Var.f399475d) && oy0.f.a(this.f399476e, fx4Var.f399476e) && oy0.f.a(this.f399477f, fx4Var.f399477f) && oy0.f.a(this.f399478g, fx4Var.f399478g) && oy0.f.a(this.f399479h, fx4Var.f399479h) && oy0.f.a(this.f399480i, fx4Var.f399480i) && oy0.f.a(this.f399481m, fx4Var.f399481m) && oy0.f.a(this.f399482n, fx4Var.f399482n) && oy0.f.a(this.f399483o, fx4Var.f399483o) && oy0.f.a(this.f399484p, fx4Var.f399484p) && oy0.f.a(this.f399485q, fx4Var.f399485q) && oy0.f.a(this.f399486r, fx4Var.f399486r) && oy0.f.a(this.f399487s, fx4Var.f399487s) && oy0.f.a(this.f399488t, fx4Var.f399488t) && oy0.f.a(this.f399489u, fx4Var.f399489u) && oy0.f.a(this.f399490v, fx4Var.f399490v);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f399490v;
        LinkedList linkedList2 = this.f399488t;
        LinkedList linkedList3 = this.f399486r;
        LinkedList linkedList4 = this.f399480i;
        LinkedList linkedList5 = this.f399479h;
        LinkedList linkedList6 = this.f399478g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            yw4 yw4Var = this.f399475d;
            if (yw4Var != null) {
                aVar.i(1, yw4Var.computeSize());
                this.f399475d.writeFields(aVar);
            }
            kx4 kx4Var = this.f399476e;
            if (kx4Var != null) {
                aVar.i(2, kx4Var.computeSize());
                this.f399476e.writeFields(aVar);
            }
            px4 px4Var = this.f399477f;
            if (px4Var != null) {
                aVar.i(3, px4Var.computeSize());
                this.f399477f.writeFields(aVar);
            }
            aVar.g(4, 8, linkedList6);
            aVar.g(5, 8, linkedList5);
            aVar.g(6, 8, linkedList4);
            sx4 sx4Var = this.f399481m;
            if (sx4Var != null) {
                aVar.i(7, sx4Var.computeSize());
                this.f399481m.writeFields(aVar);
            }
            zw4 zw4Var = this.f399482n;
            if (zw4Var != null) {
                aVar.i(8, zw4Var.computeSize());
                this.f399482n.writeFields(aVar);
            }
            rx4 rx4Var = this.f399483o;
            if (rx4Var != null) {
                aVar.i(9, rx4Var.computeSize());
                this.f399483o.writeFields(aVar);
            }
            wx4 wx4Var = this.f399484p;
            if (wx4Var != null) {
                aVar.i(10, wx4Var.computeSize());
                this.f399484p.writeFields(aVar);
            }
            xw4 xw4Var = this.f399485q;
            if (xw4Var != null) {
                aVar.i(11, xw4Var.computeSize());
                this.f399485q.writeFields(aVar);
            }
            aVar.g(12, 8, linkedList3);
            lx4 lx4Var = this.f399487s;
            if (lx4Var != null) {
                aVar.i(13, lx4Var.computeSize());
                this.f399487s.writeFields(aVar);
            }
            aVar.g(14, 8, linkedList2);
            ox4 ox4Var = this.f399489u;
            if (ox4Var != null) {
                aVar.i(15, ox4Var.computeSize());
                this.f399489u.writeFields(aVar);
            }
            aVar.g(16, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            yw4 yw4Var2 = this.f399475d;
            int i17 = yw4Var2 != null ? gl5.a.i(1, yw4Var2.computeSize()) + 0 : 0;
            kx4 kx4Var2 = this.f399476e;
            if (kx4Var2 != null) {
                i17 += gl5.a.i(2, kx4Var2.computeSize());
            }
            px4 px4Var2 = this.f399477f;
            if (px4Var2 != null) {
                i17 += gl5.a.i(3, px4Var2.computeSize());
            }
            int iG = i17 + gl5.a.g(4, 8, linkedList6) + gl5.a.g(5, 8, linkedList5) + gl5.a.g(6, 8, linkedList4);
            sx4 sx4Var2 = this.f399481m;
            if (sx4Var2 != null) {
                iG += gl5.a.i(7, sx4Var2.computeSize());
            }
            zw4 zw4Var2 = this.f399482n;
            if (zw4Var2 != null) {
                iG += gl5.a.i(8, zw4Var2.computeSize());
            }
            rx4 rx4Var2 = this.f399483o;
            if (rx4Var2 != null) {
                iG += gl5.a.i(9, rx4Var2.computeSize());
            }
            wx4 wx4Var2 = this.f399484p;
            if (wx4Var2 != null) {
                iG += gl5.a.i(10, wx4Var2.computeSize());
            }
            xw4 xw4Var2 = this.f399485q;
            if (xw4Var2 != null) {
                iG += gl5.a.i(11, xw4Var2.computeSize());
            }
            int iG2 = iG + gl5.a.g(12, 8, linkedList3);
            lx4 lx4Var2 = this.f399487s;
            if (lx4Var2 != null) {
                iG2 += gl5.a.i(13, lx4Var2.computeSize());
            }
            int iG3 = iG2 + gl5.a.g(14, 8, linkedList2);
            ox4 ox4Var2 = this.f399489u;
            if (ox4Var2 != null) {
                iG3 += gl5.a.i(15, ox4Var2.computeSize());
            }
            return iG3 + gl5.a.g(16, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList6.clear();
            linkedList5.clear();
            linkedList4.clear();
            linkedList3.clear();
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
        fx4 fx4Var = (fx4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    yw4 yw4Var3 = new yw4();
                    if (bArr2 != null && bArr2.length > 0) {
                        yw4Var3.parseFrom(bArr2);
                    }
                    fx4Var.f399475d = yw4Var3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    kx4 kx4Var3 = new kx4();
                    if (bArr3 != null && bArr3.length > 0) {
                        kx4Var3.parseFrom(bArr3);
                    }
                    fx4Var.f399476e = kx4Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    px4 px4Var3 = new px4();
                    if (bArr4 != null && bArr4.length > 0) {
                        px4Var3.parseFrom(bArr4);
                    }
                    fx4Var.f399477f = px4Var3;
                }
                return 0;
            case 4:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    lx4 lx4Var3 = new lx4();
                    if (bArr5 != null && bArr5.length > 0) {
                        lx4Var3.parseFrom(bArr5);
                    }
                    fx4Var.f399478g.add(lx4Var3);
                }
                return 0;
            case 5:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    ex4 ex4Var = new ex4();
                    if (bArr6 != null && bArr6.length > 0) {
                        ex4Var.parseFrom(bArr6);
                    }
                    fx4Var.f399479h.add(ex4Var);
                }
                return 0;
            case 6:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    cx4 cx4Var = new cx4();
                    if (bArr7 != null && bArr7.length > 0) {
                        cx4Var.parseFrom(bArr7);
                    }
                    fx4Var.f399480i.add(cx4Var);
                }
                return 0;
            case 7:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    sx4 sx4Var3 = new sx4();
                    if (bArr8 != null && bArr8.length > 0) {
                        sx4Var3.parseFrom(bArr8);
                    }
                    fx4Var.f399481m = sx4Var3;
                }
                return 0;
            case 8:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    zw4 zw4Var3 = new zw4();
                    if (bArr9 != null && bArr9.length > 0) {
                        zw4Var3.parseFrom(bArr9);
                    }
                    fx4Var.f399482n = zw4Var3;
                }
                return 0;
            case 9:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr10 = (byte[]) linkedListJ9.get(i38);
                    rx4 rx4Var3 = new rx4();
                    if (bArr10 != null && bArr10.length > 0) {
                        rx4Var3.parseFrom(bArr10);
                    }
                    fx4Var.f399483o = rx4Var3;
                }
                return 0;
            case 10:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr11 = (byte[]) linkedListJ10.get(i39);
                    wx4 wx4Var3 = new wx4();
                    if (bArr11 != null && bArr11.length > 0) {
                        wx4Var3.parseFrom(bArr11);
                    }
                    fx4Var.f399484p = wx4Var3;
                }
                return 0;
            case 11:
                LinkedList linkedListJ11 = aVar3.j(iIntValue);
                int size11 = linkedListJ11.size();
                for (int i46 = 0; i46 < size11; i46++) {
                    byte[] bArr12 = (byte[]) linkedListJ11.get(i46);
                    xw4 xw4Var3 = new xw4();
                    if (bArr12 != null && bArr12.length > 0) {
                        xw4Var3.parseFrom(bArr12);
                    }
                    fx4Var.f399485q = xw4Var3;
                }
                return 0;
            case 12:
                LinkedList linkedListJ12 = aVar3.j(iIntValue);
                int size12 = linkedListJ12.size();
                for (int i47 = 0; i47 < size12; i47++) {
                    byte[] bArr13 = (byte[]) linkedListJ12.get(i47);
                    ux4 ux4Var = new ux4();
                    if (bArr13 != null && bArr13.length > 0) {
                        ux4Var.parseFrom(bArr13);
                    }
                    fx4Var.f399486r.add(ux4Var);
                }
                return 0;
            case 13:
                LinkedList linkedListJ13 = aVar3.j(iIntValue);
                int size13 = linkedListJ13.size();
                for (int i48 = 0; i48 < size13; i48++) {
                    byte[] bArr14 = (byte[]) linkedListJ13.get(i48);
                    lx4 lx4Var4 = new lx4();
                    if (bArr14 != null && bArr14.length > 0) {
                        lx4Var4.parseFrom(bArr14);
                    }
                    fx4Var.f399487s = lx4Var4;
                }
                return 0;
            case 14:
                LinkedList linkedListJ14 = aVar3.j(iIntValue);
                int size14 = linkedListJ14.size();
                for (int i49 = 0; i49 < size14; i49++) {
                    byte[] bArr15 = (byte[]) linkedListJ14.get(i49);
                    qx4 qx4Var = new qx4();
                    if (bArr15 != null && bArr15.length > 0) {
                        qx4Var.parseFrom(bArr15);
                    }
                    fx4Var.f399488t.add(qx4Var);
                }
                return 0;
            case 15:
                LinkedList linkedListJ15 = aVar3.j(iIntValue);
                int size15 = linkedListJ15.size();
                for (int i56 = 0; i56 < size15; i56++) {
                    byte[] bArr16 = (byte[]) linkedListJ15.get(i56);
                    ox4 ox4Var3 = new ox4();
                    if (bArr16 != null && bArr16.length > 0) {
                        ox4Var3.parseFrom(bArr16);
                    }
                    fx4Var.f399489u = ox4Var3;
                }
                return 0;
            case 16:
                LinkedList linkedListJ16 = aVar3.j(iIntValue);
                int size16 = linkedListJ16.size();
                for (int i57 = 0; i57 < size16; i57++) {
                    byte[] bArr17 = (byte[]) linkedListJ16.get(i57);
                    vx4 vx4Var = new vx4();
                    if (bArr17 != null && bArr17.length > 0) {
                        vx4Var.parseFrom(bArr17);
                    }
                    fx4Var.f399490v.add(vx4Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
