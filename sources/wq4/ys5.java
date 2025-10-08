package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ys5 extends yf5 {

    /* renamed from: d */
    public jb f415487d;

    /* renamed from: e */
    public int f415488e;

    /* renamed from: f */
    public ib f415489f;

    /* renamed from: g */
    public String f415490g;

    /* renamed from: h */
    public String f415491h;

    /* renamed from: i */
    public String f415492i;

    /* renamed from: m */
    public String f415493m;

    /* renamed from: o */
    public String f415495o;

    /* renamed from: p */
    public String f415496p;

    /* renamed from: q */
    public lb f415497q;

    /* renamed from: s */
    public String f415499s;

    /* renamed from: t */
    public ml6 f415500t;

    /* renamed from: u */
    public boolean f415501u;

    /* renamed from: v */
    public String f415502v;

    /* renamed from: w */
    public hb f415503w;

    /* renamed from: n */
    public final LinkedList f415494n = new LinkedList();

    /* renamed from: r */
    public final LinkedList f415498r = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ys5)) {
            return false;
        }
        ys5 ys5Var = (ys5) fVar;
        return oy0.f.a(this.BaseResponse, ys5Var.BaseResponse) && oy0.f.a(this.f415487d, ys5Var.f415487d) && oy0.f.a(Integer.valueOf(this.f415488e), Integer.valueOf(ys5Var.f415488e)) && oy0.f.a(this.f415489f, ys5Var.f415489f) && oy0.f.a(this.f415490g, ys5Var.f415490g) && oy0.f.a(this.f415491h, ys5Var.f415491h) && oy0.f.a(this.f415492i, ys5Var.f415492i) && oy0.f.a(this.f415493m, ys5Var.f415493m) && oy0.f.a(this.f415494n, ys5Var.f415494n) && oy0.f.a(this.f415495o, ys5Var.f415495o) && oy0.f.a(this.f415496p, ys5Var.f415496p) && oy0.f.a(this.f415497q, ys5Var.f415497q) && oy0.f.a(this.f415498r, ys5Var.f415498r) && oy0.f.a(this.f415499s, ys5Var.f415499s) && oy0.f.a(this.f415500t, ys5Var.f415500t) && oy0.f.a(Boolean.valueOf(this.f415501u), Boolean.valueOf(ys5Var.f415501u)) && oy0.f.a(this.f415502v, ys5Var.f415502v) && oy0.f.a(this.f415503w, ys5Var.f415503w);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f415498r;
        LinkedList linkedList2 = this.f415494n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            jb jbVar = this.f415487d;
            if (jbVar != null) {
                aVar.i(2, jbVar.computeSize());
                this.f415487d.writeFields(aVar);
            }
            aVar.e(3, this.f415488e);
            ib ibVar = this.f415489f;
            if (ibVar != null) {
                aVar.i(4, ibVar.computeSize());
                this.f415489f.writeFields(aVar);
            }
            String str = this.f415490g;
            if (str != null) {
                aVar.j(5, str);
            }
            String str2 = this.f415491h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f415492i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f415493m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            aVar.g(9, 8, linkedList2);
            String str5 = this.f415495o;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            String str6 = this.f415496p;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            lb lbVar = this.f415497q;
            if (lbVar != null) {
                aVar.i(12, lbVar.computeSize());
                this.f415497q.writeFields(aVar);
            }
            aVar.g(13, 8, linkedList);
            String str7 = this.f415499s;
            if (str7 != null) {
                aVar.j(14, str7);
            }
            ml6 ml6Var = this.f415500t;
            if (ml6Var != null) {
                aVar.i(15, ml6Var.computeSize());
                this.f415500t.writeFields(aVar);
            }
            aVar.a(16, this.f415501u);
            String str8 = this.f415502v;
            if (str8 != null) {
                aVar.j(17, str8);
            }
            hb hbVar = this.f415503w;
            if (hbVar != null) {
                aVar.i(19, hbVar.computeSize());
                this.f415503w.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0;
            jb jbVar2 = this.f415487d;
            if (jbVar2 != null) {
                i17 += gl5.a.i(2, jbVar2.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f415488e);
            ib ibVar2 = this.f415489f;
            if (ibVar2 != null) {
                iE += gl5.a.i(4, ibVar2.computeSize());
            }
            String str9 = this.f415490g;
            if (str9 != null) {
                iE += gl5.a.j(5, str9);
            }
            String str10 = this.f415491h;
            if (str10 != null) {
                iE += gl5.a.j(6, str10);
            }
            String str11 = this.f415492i;
            if (str11 != null) {
                iE += gl5.a.j(7, str11);
            }
            String str12 = this.f415493m;
            if (str12 != null) {
                iE += gl5.a.j(8, str12);
            }
            int iG = iE + gl5.a.g(9, 8, linkedList2);
            String str13 = this.f415495o;
            if (str13 != null) {
                iG += gl5.a.j(10, str13);
            }
            String str14 = this.f415496p;
            if (str14 != null) {
                iG += gl5.a.j(11, str14);
            }
            lb lbVar2 = this.f415497q;
            if (lbVar2 != null) {
                iG += gl5.a.i(12, lbVar2.computeSize());
            }
            int iG2 = iG + gl5.a.g(13, 8, linkedList);
            String str15 = this.f415499s;
            if (str15 != null) {
                iG2 += gl5.a.j(14, str15);
            }
            ml6 ml6Var2 = this.f415500t;
            if (ml6Var2 != null) {
                iG2 += gl5.a.i(15, ml6Var2.computeSize());
            }
            int iA = iG2 + gl5.a.a(16, this.f415501u);
            String str16 = this.f415502v;
            if (str16 != null) {
                iA += gl5.a.j(17, str16);
            }
            hb hbVar2 = this.f415503w;
            return hbVar2 != null ? iA + gl5.a.i(19, hbVar2.computeSize()) : iA;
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
        ys5 ys5Var = (ys5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    ys5Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    jb jbVar3 = new jb();
                    if (bArr3 != null && bArr3.length > 0) {
                        jbVar3.parseFrom(bArr3);
                    }
                    ys5Var.f415487d = jbVar3;
                }
                return 0;
            case 3:
                ys5Var.f415488e = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    ib ibVar3 = new ib();
                    if (bArr4 != null && bArr4.length > 0) {
                        ibVar3.parseFrom(bArr4);
                    }
                    ys5Var.f415489f = ibVar3;
                }
                return 0;
            case 5:
                ys5Var.f415490g = aVar3.k(iIntValue);
                return 0;
            case 6:
                ys5Var.f415491h = aVar3.k(iIntValue);
                return 0;
            case 7:
                ys5Var.f415492i = aVar3.k(iIntValue);
                return 0;
            case 8:
                ys5Var.f415493m = aVar3.k(iIntValue);
                return 0;
            case 9:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    kb kbVar = new kb();
                    if (bArr5 != null && bArr5.length > 0) {
                        kbVar.parseFrom(bArr5);
                    }
                    ys5Var.f415494n.add(kbVar);
                }
                return 0;
            case 10:
                ys5Var.f415495o = aVar3.k(iIntValue);
                return 0;
            case 11:
                ys5Var.f415496p = aVar3.k(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    lb lbVar3 = new lb();
                    if (bArr6 != null && bArr6.length > 0) {
                        lbVar3.parseFrom(bArr6);
                    }
                    ys5Var.f415497q = lbVar3;
                }
                return 0;
            case 13:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    lb lbVar4 = new lb();
                    if (bArr7 != null && bArr7.length > 0) {
                        lbVar4.parseFrom(bArr7);
                    }
                    ys5Var.f415498r.add(lbVar4);
                }
                return 0;
            case 14:
                ys5Var.f415499s = aVar3.k(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    ml6 ml6Var3 = new ml6();
                    if (bArr8 != null && bArr8.length > 0) {
                        ml6Var3.parseFrom(bArr8);
                    }
                    ys5Var.f415500t = ml6Var3;
                }
                return 0;
            case 16:
                ys5Var.f415501u = aVar3.c(iIntValue);
                return 0;
            case 17:
                ys5Var.f415502v = aVar3.k(iIntValue);
                return 0;
            case 18:
            default:
                return -1;
            case 19:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    hb hbVar3 = new hb();
                    if (bArr9 != null && bArr9.length > 0) {
                        hbVar3.parseFrom(bArr9);
                    }
                    ys5Var.f415503w = hbVar3;
                }
                return 0;
        }
    }
}
