package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class l70 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f241890d;

    /* renamed from: e */
    public int f241891e;

    /* renamed from: f */
    public f f241892f;

    /* renamed from: g */
    public m7 f241893g;

    /* renamed from: h */
    public o2 f241894h;

    /* renamed from: i */
    public boolean f241895i;

    /* renamed from: m */
    public int f241896m;

    /* renamed from: n */
    public boolean f241897n;

    /* renamed from: o */
    public int f241898o;

    /* renamed from: p */
    public boolean f241899p;

    /* renamed from: q */
    public int f241900q;

    /* renamed from: r */
    public String f241901r;

    /* renamed from: s */
    public final boolean[] f241902s = new boolean[13];

    static {
        new l70();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public l70 parseFrom(byte[] bArr) {
        return (l70) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l70)) {
            return false;
        }
        l70 l70Var = (l70) fVar;
        return oy0.f.a(Integer.valueOf(this.f241890d), Integer.valueOf(l70Var.f241890d)) && oy0.f.a(Integer.valueOf(this.f241891e), Integer.valueOf(l70Var.f241891e)) && oy0.f.a(this.f241892f, l70Var.f241892f) && oy0.f.a(this.f241893g, l70Var.f241893g) && oy0.f.a(this.f241894h, l70Var.f241894h) && oy0.f.a(Boolean.valueOf(this.f241895i), Boolean.valueOf(l70Var.f241895i)) && oy0.f.a(Integer.valueOf(this.f241896m), Integer.valueOf(l70Var.f241896m)) && oy0.f.a(Boolean.valueOf(this.f241897n), Boolean.valueOf(l70Var.f241897n)) && oy0.f.a(Integer.valueOf(this.f241898o), Integer.valueOf(l70Var.f241898o)) && oy0.f.a(Boolean.valueOf(this.f241899p), Boolean.valueOf(l70Var.f241899p)) && oy0.f.a(Integer.valueOf(this.f241900q), Integer.valueOf(l70Var.f241900q)) && oy0.f.a(this.f241901r, l70Var.f241901r);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new l70();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241902s;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f241890d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f241891e);
            }
            f fVar = this.f241892f;
            if (fVar != null && zArr[3]) {
                aVar.i(3, fVar.computeSize());
                this.f241892f.writeFields(aVar);
            }
            m7 m7Var = this.f241893g;
            if (m7Var != null && zArr[4]) {
                aVar.i(4, m7Var.computeSize());
                this.f241893g.writeFields(aVar);
            }
            o2 o2Var = this.f241894h;
            if (o2Var != null && zArr[5]) {
                aVar.i(5, o2Var.computeSize());
                this.f241894h.writeFields(aVar);
            }
            if (zArr[6]) {
                aVar.a(6, this.f241895i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f241896m);
            }
            if (zArr[8]) {
                aVar.a(8, this.f241897n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f241898o);
            }
            if (zArr[10]) {
                aVar.a(10, this.f241899p);
            }
            if (zArr[11]) {
                aVar.e(11, this.f241900q);
            }
            String str = this.f241901r;
            if (str == null || !zArr[12]) {
                return 0;
            }
            aVar.j(12, str);
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f241890d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f241891e);
            }
            f fVar2 = this.f241892f;
            if (fVar2 != null && zArr[3]) {
                iE += gl5.a.i(3, fVar2.computeSize());
            }
            m7 m7Var2 = this.f241893g;
            if (m7Var2 != null && zArr[4]) {
                iE += gl5.a.i(4, m7Var2.computeSize());
            }
            o2 o2Var2 = this.f241894h;
            if (o2Var2 != null && zArr[5]) {
                iE += gl5.a.i(5, o2Var2.computeSize());
            }
            if (zArr[6]) {
                iE += gl5.a.a(6, this.f241895i);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f241896m);
            }
            if (zArr[8]) {
                iE += gl5.a.a(8, this.f241897n);
            }
            if (zArr[9]) {
                iE += gl5.a.e(9, this.f241898o);
            }
            if (zArr[10]) {
                iE += gl5.a.a(10, this.f241899p);
            }
            if (zArr[11]) {
                iE += gl5.a.e(11, this.f241900q);
            }
            String str2 = this.f241901r;
            return (str2 == null || !zArr[12]) ? iE : iE + gl5.a.j(12, str2);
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
                this.f241890d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f241891e = aVar3.g(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    f fVar3 = new f();
                    if (bArr != null && bArr.length > 0) {
                        fVar3.parseFrom(bArr);
                    }
                    this.f241892f = fVar3;
                }
                zArr[3] = true;
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    m7 m7Var3 = new m7();
                    if (bArr2 != null && bArr2.length > 0) {
                        m7Var3.parseFrom(bArr2);
                    }
                    this.f241893g = m7Var3;
                }
                zArr[4] = true;
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    o2 o2Var3 = new o2();
                    if (bArr3 != null && bArr3.length > 0) {
                        o2Var3.parseFrom(bArr3);
                    }
                    this.f241894h = o2Var3;
                }
                zArr[5] = true;
                return 0;
            case 6:
                this.f241895i = aVar3.c(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f241896m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f241897n = aVar3.c(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f241898o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f241899p = aVar3.c(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f241900q = aVar3.g(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f241901r = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            default:
                return -1;
        }
    }
}
