package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class a30 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f238121d;

    /* renamed from: e */
    public com.tencent.mm.protobuf.g f238122e;

    /* renamed from: f */
    public com.tencent.mm.protobuf.g f238123f;

    /* renamed from: g */
    public int f238124g;

    /* renamed from: h */
    public String f238125h;

    /* renamed from: i */
    public String f238126i;

    /* renamed from: o */
    public int f238129o;

    /* renamed from: p */
    public int f238130p;

    /* renamed from: q */
    public String f238131q;

    /* renamed from: m */
    public final LinkedList f238127m = new LinkedList();

    /* renamed from: n */
    public final LinkedList f238128n = new LinkedList();

    /* renamed from: r */
    public final boolean[] f238132r = new boolean[12];

    static {
        new a30();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public a30 parseFrom(byte[] bArr) {
        return (a30) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a30)) {
            return false;
        }
        a30 a30Var = (a30) fVar;
        return oy0.f.a(Integer.valueOf(this.f238121d), Integer.valueOf(a30Var.f238121d)) && oy0.f.a(this.f238122e, a30Var.f238122e) && oy0.f.a(this.f238123f, a30Var.f238123f) && oy0.f.a(Integer.valueOf(this.f238124g), Integer.valueOf(a30Var.f238124g)) && oy0.f.a(this.f238125h, a30Var.f238125h) && oy0.f.a(this.f238126i, a30Var.f238126i) && oy0.f.a(this.f238127m, a30Var.f238127m) && oy0.f.a(this.f238128n, a30Var.f238128n) && oy0.f.a(Integer.valueOf(this.f238129o), Integer.valueOf(a30Var.f238129o)) && oy0.f.a(Integer.valueOf(this.f238130p), Integer.valueOf(a30Var.f238130p)) && oy0.f.a(this.f238131q, a30Var.f238131q);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new a30();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f238128n;
        LinkedList linkedList2 = this.f238127m;
        boolean[] zArr = this.f238132r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f238121d);
            }
            com.tencent.mm.protobuf.g gVar = this.f238122e;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f238123f;
            if (gVar2 != null && zArr[3]) {
                aVar.b(3, gVar2);
            }
            if (zArr[4]) {
                aVar.e(4, this.f238124g);
            }
            String str = this.f238125h;
            if (str != null && zArr[5]) {
                aVar.j(5, str);
            }
            String str2 = this.f238126i;
            if (str2 != null && zArr[6]) {
                aVar.j(6, str2);
            }
            aVar.g(7, 1, linkedList2);
            aVar.g(8, 1, linkedList);
            if (zArr[9]) {
                aVar.e(9, this.f238129o);
            }
            if (zArr[10]) {
                aVar.e(10, this.f238130p);
            }
            String str3 = this.f238131q;
            if (str3 == null || !zArr[11]) {
                return 0;
            }
            aVar.j(11, str3);
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f238121d) : 0;
            com.tencent.mm.protobuf.g gVar3 = this.f238122e;
            if (gVar3 != null && zArr[2]) {
                iE += gl5.a.b(2, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f238123f;
            if (gVar4 != null && zArr[3]) {
                iE += gl5.a.b(3, gVar4);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f238124g);
            }
            String str4 = this.f238125h;
            if (str4 != null && zArr[5]) {
                iE += gl5.a.j(5, str4);
            }
            String str5 = this.f238126i;
            if (str5 != null && zArr[6]) {
                iE += gl5.a.j(6, str5);
            }
            int iG = iE + gl5.a.g(7, 1, linkedList2) + gl5.a.g(8, 1, linkedList);
            if (zArr[9]) {
                iG += gl5.a.e(9, this.f238129o);
            }
            if (zArr[10]) {
                iG += gl5.a.e(10, this.f238130p);
            }
            String str6 = this.f238131q;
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
                this.f238121d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f238122e = aVar3.d(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f238123f = aVar3.d(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f238124g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f238125h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f238126i = aVar3.k(iIntValue);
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
                this.f238129o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f238130p = aVar3.g(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f238131q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            default:
                return -1;
        }
    }
}
