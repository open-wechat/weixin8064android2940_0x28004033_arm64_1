package me4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class j0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public double f304549d;

    /* renamed from: e */
    public double f304550e;

    /* renamed from: f */
    public double f304551f;

    /* renamed from: g */
    public String f304552g;

    /* renamed from: i */
    public k0 f304554i;

    /* renamed from: m */
    public int f304555m;

    /* renamed from: n */
    public String f304556n;

    /* renamed from: o */
    public String f304557o;

    /* renamed from: p */
    public double f304558p;

    /* renamed from: q */
    public double f304559q;

    /* renamed from: r */
    public int f304560r;

    /* renamed from: s */
    public String f304561s;

    /* renamed from: t */
    public String f304562t;

    /* renamed from: u */
    public a f304563u;

    /* renamed from: w */
    public b f304565w;

    /* renamed from: h */
    public final LinkedList f304553h = new LinkedList();

    /* renamed from: v */
    public final LinkedList f304564v = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) fVar;
        return oy0.f.a(Double.valueOf(this.f304549d), Double.valueOf(j0Var.f304549d)) && oy0.f.a(Double.valueOf(this.f304550e), Double.valueOf(j0Var.f304550e)) && oy0.f.a(Double.valueOf(this.f304551f), Double.valueOf(j0Var.f304551f)) && oy0.f.a(this.f304552g, j0Var.f304552g) && oy0.f.a(this.f304553h, j0Var.f304553h) && oy0.f.a(this.f304554i, j0Var.f304554i) && oy0.f.a(Integer.valueOf(this.f304555m), Integer.valueOf(j0Var.f304555m)) && oy0.f.a(this.f304556n, j0Var.f304556n) && oy0.f.a(this.f304557o, j0Var.f304557o) && oy0.f.a(Double.valueOf(this.f304558p), Double.valueOf(j0Var.f304558p)) && oy0.f.a(Double.valueOf(this.f304559q), Double.valueOf(j0Var.f304559q)) && oy0.f.a(Integer.valueOf(this.f304560r), Integer.valueOf(j0Var.f304560r)) && oy0.f.a(this.f304561s, j0Var.f304561s) && oy0.f.a(this.f304562t, j0Var.f304562t) && oy0.f.a(this.f304563u, j0Var.f304563u) && oy0.f.a(this.f304564v, j0Var.f304564v) && oy0.f.a(this.f304565w, j0Var.f304565w);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f304564v;
        LinkedList linkedList2 = this.f304553h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.c(1, this.f304549d);
            aVar.c(2, this.f304550e);
            aVar.c(3, this.f304551f);
            String str = this.f304552g;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.g(5, 8, linkedList2);
            k0 k0Var = this.f304554i;
            if (k0Var != null) {
                aVar.i(6, k0Var.computeSize());
                this.f304554i.writeFields(aVar);
            }
            aVar.e(7, this.f304555m);
            String str2 = this.f304556n;
            if (str2 != null) {
                aVar.j(8, str2);
            }
            String str3 = this.f304557o;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            aVar.c(10, this.f304558p);
            aVar.c(11, this.f304559q);
            aVar.e(12, this.f304560r);
            String str4 = this.f304561s;
            if (str4 != null) {
                aVar.j(13, str4);
            }
            String str5 = this.f304562t;
            if (str5 != null) {
                aVar.j(14, str5);
            }
            a aVar2 = this.f304563u;
            if (aVar2 != null) {
                aVar.i(15, aVar2.computeSize());
                this.f304563u.writeFields(aVar);
            }
            aVar.g(16, 8, linkedList);
            b bVar = this.f304565w;
            if (bVar != null) {
                aVar.i(17, bVar.computeSize());
                this.f304565w.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iC = gl5.a.c(1, this.f304549d) + 0 + gl5.a.c(2, this.f304550e) + gl5.a.c(3, this.f304551f);
            String str6 = this.f304552g;
            if (str6 != null) {
                iC += gl5.a.j(4, str6);
            }
            int iG = iC + gl5.a.g(5, 8, linkedList2);
            k0 k0Var2 = this.f304554i;
            if (k0Var2 != null) {
                iG += gl5.a.i(6, k0Var2.computeSize());
            }
            int iE = iG + gl5.a.e(7, this.f304555m);
            String str7 = this.f304556n;
            if (str7 != null) {
                iE += gl5.a.j(8, str7);
            }
            String str8 = this.f304557o;
            if (str8 != null) {
                iE += gl5.a.j(9, str8);
            }
            int iC2 = iE + gl5.a.c(10, this.f304558p) + gl5.a.c(11, this.f304559q) + gl5.a.e(12, this.f304560r);
            String str9 = this.f304561s;
            if (str9 != null) {
                iC2 += gl5.a.j(13, str9);
            }
            String str10 = this.f304562t;
            if (str10 != null) {
                iC2 += gl5.a.j(14, str10);
            }
            a aVar3 = this.f304563u;
            if (aVar3 != null) {
                iC2 += gl5.a.i(15, aVar3.computeSize());
            }
            int iG2 = iC2 + gl5.a.g(16, 8, linkedList);
            b bVar2 = this.f304565w;
            return bVar2 != null ? iG2 + gl5.a.i(17, bVar2.computeSize()) : iG2;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
            linkedList.clear();
            hl5.a aVar4 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar4); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar4)) {
                if (!super.populateBuilderWithField(aVar4, this, nextFieldNumber)) {
                    aVar4.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar5 = (hl5.a) objArr[0];
        j0 j0Var = (j0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                j0Var.f304549d = aVar5.e(iIntValue);
                return 0;
            case 2:
                j0Var.f304550e = aVar5.e(iIntValue);
                return 0;
            case 3:
                j0Var.f304551f = aVar5.e(iIntValue);
                return 0;
            case 4:
                j0Var.f304552g = aVar5.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar5.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    i1 i1Var = new i1();
                    if (bArr2 != null && bArr2.length > 0) {
                        i1Var.parseFrom(bArr2);
                    }
                    j0Var.f304553h.add(i1Var);
                }
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar5.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    k0 k0Var3 = new k0();
                    if (bArr3 != null && bArr3.length > 0) {
                        k0Var3.parseFrom(bArr3);
                    }
                    j0Var.f304554i = k0Var3;
                }
                return 0;
            case 7:
                j0Var.f304555m = aVar5.g(iIntValue);
                return 0;
            case 8:
                j0Var.f304556n = aVar5.k(iIntValue);
                return 0;
            case 9:
                j0Var.f304557o = aVar5.k(iIntValue);
                return 0;
            case 10:
                j0Var.f304558p = aVar5.e(iIntValue);
                return 0;
            case 11:
                j0Var.f304559q = aVar5.e(iIntValue);
                return 0;
            case 12:
                j0Var.f304560r = aVar5.g(iIntValue);
                return 0;
            case 13:
                j0Var.f304561s = aVar5.k(iIntValue);
                return 0;
            case 14:
                j0Var.f304562t = aVar5.k(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ3 = aVar5.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    a aVar6 = new a();
                    if (bArr4 != null && bArr4.length > 0) {
                        aVar6.parseFrom(bArr4);
                    }
                    j0Var.f304563u = aVar6;
                }
                return 0;
            case 16:
                LinkedList linkedListJ4 = aVar5.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    i0 i0Var = new i0();
                    if (bArr5 != null && bArr5.length > 0) {
                        i0Var.parseFrom(bArr5);
                    }
                    j0Var.f304564v.add(i0Var);
                }
                return 0;
            case 17:
                LinkedList linkedListJ5 = aVar5.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    b bVar3 = new b();
                    if (bArr6 != null && bArr6.length > 0) {
                        bVar3.parseFrom(bArr6);
                    }
                    j0Var.f304565w = bVar3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
