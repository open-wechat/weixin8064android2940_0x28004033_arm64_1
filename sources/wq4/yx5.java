package wq4;

import java.util.LinkedList;

/* loaded from: classes14.dex */
public class yx5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f415601d;

    /* renamed from: e, reason: collision with root package name */
    public long f415602e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f415603f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f415604g = 0;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f415605h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public String f415606i;

    /* renamed from: m, reason: collision with root package name */
    public String f415607m;

    /* renamed from: n, reason: collision with root package name */
    public String f415608n;

    /* renamed from: o, reason: collision with root package name */
    public String f415609o;

    /* renamed from: p, reason: collision with root package name */
    public String f415610p;

    /* renamed from: q, reason: collision with root package name */
    public String f415611q;

    /* renamed from: r, reason: collision with root package name */
    public int f415612r;

    /* renamed from: s, reason: collision with root package name */
    public String f415613s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yx5)) {
            return false;
        }
        yx5 yx5Var = (yx5) fVar;
        return oy0.f.a(this.f415601d, yx5Var.f415601d) && oy0.f.a(Long.valueOf(this.f415602e), Long.valueOf(yx5Var.f415602e)) && oy0.f.a(Long.valueOf(this.f415603f), Long.valueOf(yx5Var.f415603f)) && oy0.f.a(Long.valueOf(this.f415604g), Long.valueOf(yx5Var.f415604g)) && oy0.f.a(this.f415605h, yx5Var.f415605h) && oy0.f.a(this.f415606i, yx5Var.f415606i) && oy0.f.a(this.f415607m, yx5Var.f415607m) && oy0.f.a(this.f415608n, yx5Var.f415608n) && oy0.f.a(this.f415609o, yx5Var.f415609o) && oy0.f.a(this.f415610p, yx5Var.f415610p) && oy0.f.a(this.f415611q, yx5Var.f415611q) && oy0.f.a(Integer.valueOf(this.f415612r), Integer.valueOf(yx5Var.f415612r)) && oy0.f.a(this.f415613s, yx5Var.f415613s);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f415605h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f415601d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f415602e);
            aVar.h(3, this.f415603f);
            aVar.h(4, this.f415604g);
            aVar.g(5, 8, linkedList);
            String str2 = this.f415606i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f415607m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f415608n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f415609o;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            String str6 = this.f415610p;
            if (str6 != null) {
                aVar.j(10, str6);
            }
            String str7 = this.f415611q;
            if (str7 != null) {
                aVar.j(11, str7);
            }
            aVar.e(12, this.f415612r);
            String str8 = this.f415613s;
            if (str8 != null) {
                aVar.j(13, str8);
            }
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f415601d;
            int iJ = (str9 != null ? gl5.a.j(1, str9) + 0 : 0) + gl5.a.h(2, this.f415602e) + gl5.a.h(3, this.f415603f) + gl5.a.h(4, this.f415604g) + gl5.a.g(5, 8, linkedList);
            String str10 = this.f415606i;
            if (str10 != null) {
                iJ += gl5.a.j(6, str10);
            }
            String str11 = this.f415607m;
            if (str11 != null) {
                iJ += gl5.a.j(7, str11);
            }
            String str12 = this.f415608n;
            if (str12 != null) {
                iJ += gl5.a.j(8, str12);
            }
            String str13 = this.f415609o;
            if (str13 != null) {
                iJ += gl5.a.j(9, str13);
            }
            String str14 = this.f415610p;
            if (str14 != null) {
                iJ += gl5.a.j(10, str14);
            }
            String str15 = this.f415611q;
            if (str15 != null) {
                iJ += gl5.a.j(11, str15);
            }
            int iE = iJ + gl5.a.e(12, this.f415612r);
            String str16 = this.f415613s;
            return str16 != null ? iE + gl5.a.j(13, str16) : iE;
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
        yx5 yx5Var = (yx5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                yx5Var.f415601d = aVar3.k(iIntValue);
                return 0;
            case 2:
                yx5Var.f415602e = aVar3.i(iIntValue);
                return 0;
            case 3:
                yx5Var.f415603f = aVar3.i(iIntValue);
                return 0;
            case 4:
                yx5Var.f415604g = aVar3.i(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    xv5 xv5Var = new xv5();
                    if (bArr2 != null && bArr2.length > 0) {
                        xv5Var.parseFrom(bArr2);
                    }
                    yx5Var.f415605h.add(xv5Var);
                }
                return 0;
            case 6:
                yx5Var.f415606i = aVar3.k(iIntValue);
                return 0;
            case 7:
                yx5Var.f415607m = aVar3.k(iIntValue);
                return 0;
            case 8:
                yx5Var.f415608n = aVar3.k(iIntValue);
                return 0;
            case 9:
                yx5Var.f415609o = aVar3.k(iIntValue);
                return 0;
            case 10:
                yx5Var.f415610p = aVar3.k(iIntValue);
                return 0;
            case 11:
                yx5Var.f415611q = aVar3.k(iIntValue);
                return 0;
            case 12:
                yx5Var.f415612r = aVar3.g(iIntValue);
                return 0;
            case 13:
                yx5Var.f415613s = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
