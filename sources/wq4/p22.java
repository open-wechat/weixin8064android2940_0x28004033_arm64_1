package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class p22 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f406996d;

    /* renamed from: e */
    public int f406997e;

    /* renamed from: f */
    public String f406998f;

    /* renamed from: g */
    public String f406999g;

    /* renamed from: i */
    public int f407001i;

    /* renamed from: n */
    public com.tencent.mm.protobuf.g f407003n;

    /* renamed from: o */
    public int f407004o;

    /* renamed from: p */
    public i52 f407005p;

    /* renamed from: q */
    public zq2 f407006q;

    /* renamed from: r */
    public j52 f407007r;

    /* renamed from: s */
    public vi1 f407008s;

    /* renamed from: t */
    public int f407009t;

    /* renamed from: u */
    public xj1 f407010u;

    /* renamed from: h */
    public final LinkedList f407000h = new LinkedList();

    /* renamed from: m */
    public final LinkedList f407002m = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p22)) {
            return false;
        }
        p22 p22Var = (p22) fVar;
        return oy0.f.a(Integer.valueOf(this.f406996d), Integer.valueOf(p22Var.f406996d)) && oy0.f.a(Integer.valueOf(this.f406997e), Integer.valueOf(p22Var.f406997e)) && oy0.f.a(this.f406998f, p22Var.f406998f) && oy0.f.a(this.f406999g, p22Var.f406999g) && oy0.f.a(this.f407000h, p22Var.f407000h) && oy0.f.a(Integer.valueOf(this.f407001i), Integer.valueOf(p22Var.f407001i)) && oy0.f.a(this.f407002m, p22Var.f407002m) && oy0.f.a(this.f407003n, p22Var.f407003n) && oy0.f.a(Integer.valueOf(this.f407004o), Integer.valueOf(p22Var.f407004o)) && oy0.f.a(this.f407005p, p22Var.f407005p) && oy0.f.a(this.f407006q, p22Var.f407006q) && oy0.f.a(this.f407007r, p22Var.f407007r) && oy0.f.a(this.f407008s, p22Var.f407008s) && oy0.f.a(Integer.valueOf(this.f407009t), Integer.valueOf(p22Var.f407009t)) && oy0.f.a(this.f407010u, p22Var.f407010u);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407002m;
        LinkedList linkedList2 = this.f407000h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f406996d);
            aVar.e(2, this.f406997e);
            String str = this.f406998f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f406999g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.g(5, 8, linkedList2);
            aVar.e(6, this.f407001i);
            aVar.g(7, 1, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f407003n;
            if (gVar != null) {
                aVar.b(8, gVar);
            }
            aVar.e(9, this.f407004o);
            i52 i52Var = this.f407005p;
            if (i52Var != null) {
                aVar.i(10, i52Var.computeSize());
                this.f407005p.writeFields(aVar);
            }
            zq2 zq2Var = this.f407006q;
            if (zq2Var != null) {
                aVar.i(11, zq2Var.computeSize());
                this.f407006q.writeFields(aVar);
            }
            j52 j52Var = this.f407007r;
            if (j52Var != null) {
                aVar.i(12, j52Var.computeSize());
                this.f407007r.writeFields(aVar);
            }
            vi1 vi1Var = this.f407008s;
            if (vi1Var != null) {
                aVar.i(13, vi1Var.computeSize());
                this.f407008s.writeFields(aVar);
            }
            aVar.e(14, this.f407009t);
            xj1 xj1Var = this.f407010u;
            if (xj1Var != null) {
                aVar.i(15, xj1Var.computeSize());
                this.f407010u.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f406996d) + 0 + gl5.a.e(2, this.f406997e);
            String str3 = this.f406998f;
            if (str3 != null) {
                iE += gl5.a.j(3, str3);
            }
            String str4 = this.f406999g;
            if (str4 != null) {
                iE += gl5.a.j(4, str4);
            }
            int iG = iE + gl5.a.g(5, 8, linkedList2) + gl5.a.e(6, this.f407001i) + gl5.a.g(7, 1, linkedList);
            com.tencent.mm.protobuf.g gVar2 = this.f407003n;
            if (gVar2 != null) {
                iG += gl5.a.b(8, gVar2);
            }
            int iE2 = iG + gl5.a.e(9, this.f407004o);
            i52 i52Var2 = this.f407005p;
            if (i52Var2 != null) {
                iE2 += gl5.a.i(10, i52Var2.computeSize());
            }
            zq2 zq2Var2 = this.f407006q;
            if (zq2Var2 != null) {
                iE2 += gl5.a.i(11, zq2Var2.computeSize());
            }
            j52 j52Var2 = this.f407007r;
            if (j52Var2 != null) {
                iE2 += gl5.a.i(12, j52Var2.computeSize());
            }
            vi1 vi1Var2 = this.f407008s;
            if (vi1Var2 != null) {
                iE2 += gl5.a.i(13, vi1Var2.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(14, this.f407009t);
            xj1 xj1Var2 = this.f407010u;
            return xj1Var2 != null ? iE3 + gl5.a.i(15, xj1Var2.computeSize()) : iE3;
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
        p22 p22Var = (p22) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                p22Var.f406996d = aVar3.g(iIntValue);
                return 0;
            case 2:
                p22Var.f406997e = aVar3.g(iIntValue);
                return 0;
            case 3:
                p22Var.f406998f = aVar3.k(iIntValue);
                return 0;
            case 4:
                p22Var.f406999g = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    o22 o22Var = new o22();
                    if (bArr2 != null && bArr2.length > 0) {
                        o22Var.parseFrom(bArr2);
                    }
                    p22Var.f407000h.add(o22Var);
                }
                return 0;
            case 6:
                p22Var.f407001i = aVar3.g(iIntValue);
                return 0;
            case 7:
                p22Var.f407002m.add(aVar3.k(iIntValue));
                return 0;
            case 8:
                p22Var.f407003n = aVar3.d(iIntValue);
                return 0;
            case 9:
                p22Var.f407004o = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    i52 i52Var3 = new i52();
                    if (bArr3 != null && bArr3.length > 0) {
                        i52Var3.parseFrom(bArr3);
                    }
                    p22Var.f407005p = i52Var3;
                }
                return 0;
            case 11:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    zq2 zq2Var3 = new zq2();
                    if (bArr4 != null && bArr4.length > 0) {
                        zq2Var3.parseFrom(bArr4);
                    }
                    p22Var.f407006q = zq2Var3;
                }
                return 0;
            case 12:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    j52 j52Var3 = new j52();
                    if (bArr5 != null && bArr5.length > 0) {
                        j52Var3.parseFrom(bArr5);
                    }
                    p22Var.f407007r = j52Var3;
                }
                return 0;
            case 13:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    vi1 vi1Var3 = new vi1();
                    if (bArr6 != null && bArr6.length > 0) {
                        vi1Var3.parseFrom(bArr6);
                    }
                    p22Var.f407008s = vi1Var3;
                }
                return 0;
            case 14:
                p22Var.f407009t = aVar3.g(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i28);
                    xj1 xj1Var3 = new xj1();
                    if (bArr7 != null && bArr7.length > 0) {
                        xj1Var3.parseFrom(bArr7);
                    }
                    p22Var.f407010u = xj1Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
