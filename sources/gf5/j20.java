package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class j20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f241176d;

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f241177e;

    /* renamed from: f */
    public com.tencent.mm.protobuf.g f241178f;

    /* renamed from: g */
    public int f241179g;

    /* renamed from: h */
    public String f241180h;

    /* renamed from: i */
    public String f241181i;

    /* renamed from: o */
    public int f241184o;

    /* renamed from: p */
    public int f241185p;

    /* renamed from: q */
    public String f241186q;

    /* renamed from: m */
    public final LinkedList f241182m = new LinkedList();

    /* renamed from: n */
    public final LinkedList f241183n = new LinkedList();

    /* renamed from: r */
    public final boolean[] f241187r = new boolean[12];

    static {
        new j20();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public j20 parseFrom(byte[] bArr) {
        return (j20) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j20)) {
            return false;
        }
        j20 j20Var = (j20) fVar;
        return oy0.f.a(Integer.valueOf(this.f241176d), Integer.valueOf(j20Var.f241176d)) && oy0.f.a(this.f241177e, j20Var.f241177e) && oy0.f.a(this.f241178f, j20Var.f241178f) && oy0.f.a(Integer.valueOf(this.f241179g), Integer.valueOf(j20Var.f241179g)) && oy0.f.a(this.f241180h, j20Var.f241180h) && oy0.f.a(this.f241181i, j20Var.f241181i) && oy0.f.a(this.f241182m, j20Var.f241182m) && oy0.f.a(this.f241183n, j20Var.f241183n) && oy0.f.a(Integer.valueOf(this.f241184o), Integer.valueOf(j20Var.f241184o)) && oy0.f.a(Integer.valueOf(this.f241185p), Integer.valueOf(j20Var.f241185p)) && oy0.f.a(this.f241186q, j20Var.f241186q);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new j20();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f241183n;
        LinkedList linkedList2 = this.f241182m;
        boolean[] zArr = this.f241187r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f241176d);
            }
            com.tencent.mm.protobuf.g gVar = this.f241177e;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f241178f;
            if (gVar2 != null && zArr[3]) {
                aVar.b(3, gVar2);
            }
            if (zArr[4]) {
                aVar.e(4, this.f241179g);
            }
            String str = this.f241180h;
            if (str != null && zArr[5]) {
                aVar.j(5, str);
            }
            String str2 = this.f241181i;
            if (str2 != null && zArr[6]) {
                aVar.j(6, str2);
            }
            aVar.g(7, 1, linkedList2);
            aVar.g(8, 1, linkedList);
            if (zArr[9]) {
                aVar.e(9, this.f241184o);
            }
            if (zArr[10]) {
                aVar.e(10, this.f241185p);
            }
            String str3 = this.f241186q;
            if (str3 == null || !zArr[11]) {
                return 0;
            }
            aVar.j(11, str3);
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f241176d) : 0;
            com.tencent.mm.protobuf.g gVar3 = this.f241177e;
            if (gVar3 != null && zArr[2]) {
                iE += gl5.a.b(2, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f241178f;
            if (gVar4 != null && zArr[3]) {
                iE += gl5.a.b(3, gVar4);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f241179g);
            }
            String str4 = this.f241180h;
            if (str4 != null && zArr[5]) {
                iE += gl5.a.j(5, str4);
            }
            String str5 = this.f241181i;
            if (str5 != null && zArr[6]) {
                iE += gl5.a.j(6, str5);
            }
            int iG = iE + gl5.a.g(7, 1, linkedList2) + gl5.a.g(8, 1, linkedList);
            if (zArr[9]) {
                iG += gl5.a.e(9, this.f241184o);
            }
            if (zArr[10]) {
                iG += gl5.a.e(10, this.f241185p);
            }
            String str6 = this.f241186q;
            return (str6 == null || !zArr[11]) ? iG : iG + gl5.a.j(11, str6);
        }
        if (i16 == 2) {
            linkedList2.clear();
            linkedList.clear();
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
                this.f241176d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f241177e = aVar3.d(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f241178f = aVar3.d(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f241179g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f241180h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f241181i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                linkedList2.add(aVar3.k(iIntValue));
                zArr[7] = true;
                return 0;
            case 8:
                linkedList.add(aVar3.k(iIntValue));
                zArr[8] = true;
                return 0;
            case 9:
                this.f241184o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f241185p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f241186q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            default:
                return -1;
        }
    }
}
