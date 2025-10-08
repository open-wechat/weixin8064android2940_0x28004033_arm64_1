package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class wp6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f413608d;

    /* renamed from: e, reason: collision with root package name */
    public int f413609e;

    /* renamed from: f, reason: collision with root package name */
    public int f413610f;

    /* renamed from: g, reason: collision with root package name */
    public int f413611g;

    /* renamed from: h, reason: collision with root package name */
    public int f413612h;

    /* renamed from: i, reason: collision with root package name */
    public int f413613i;

    /* renamed from: m, reason: collision with root package name */
    public int f413614m;

    /* renamed from: n, reason: collision with root package name */
    public int f413615n;

    /* renamed from: o, reason: collision with root package name */
    public int f413616o;

    /* renamed from: p, reason: collision with root package name */
    public int f413617p;

    /* renamed from: r, reason: collision with root package name */
    public int f413619r;

    /* renamed from: t, reason: collision with root package name */
    public int f413621t;

    /* renamed from: v, reason: collision with root package name */
    public String f413623v;

    /* renamed from: w, reason: collision with root package name */
    public String f413624w;

    /* renamed from: q, reason: collision with root package name */
    public final LinkedList f413618q = new LinkedList();

    /* renamed from: s, reason: collision with root package name */
    public final LinkedList f413620s = new LinkedList();

    /* renamed from: u, reason: collision with root package name */
    public final LinkedList f413622u = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wp6)) {
            return false;
        }
        wp6 wp6Var = (wp6) fVar;
        return oy0.f.a(Integer.valueOf(this.f413608d), Integer.valueOf(wp6Var.f413608d)) && oy0.f.a(Integer.valueOf(this.f413609e), Integer.valueOf(wp6Var.f413609e)) && oy0.f.a(Integer.valueOf(this.f413610f), Integer.valueOf(wp6Var.f413610f)) && oy0.f.a(Integer.valueOf(this.f413611g), Integer.valueOf(wp6Var.f413611g)) && oy0.f.a(Integer.valueOf(this.f413612h), Integer.valueOf(wp6Var.f413612h)) && oy0.f.a(Integer.valueOf(this.f413613i), Integer.valueOf(wp6Var.f413613i)) && oy0.f.a(Integer.valueOf(this.f413614m), Integer.valueOf(wp6Var.f413614m)) && oy0.f.a(Integer.valueOf(this.f413615n), Integer.valueOf(wp6Var.f413615n)) && oy0.f.a(Integer.valueOf(this.f413616o), Integer.valueOf(wp6Var.f413616o)) && oy0.f.a(Integer.valueOf(this.f413617p), Integer.valueOf(wp6Var.f413617p)) && oy0.f.a(this.f413618q, wp6Var.f413618q) && oy0.f.a(Integer.valueOf(this.f413619r), Integer.valueOf(wp6Var.f413619r)) && oy0.f.a(this.f413620s, wp6Var.f413620s) && oy0.f.a(Integer.valueOf(this.f413621t), Integer.valueOf(wp6Var.f413621t)) && oy0.f.a(this.f413622u, wp6Var.f413622u) && oy0.f.a(this.f413623v, wp6Var.f413623v) && oy0.f.a(this.f413624w, wp6Var.f413624w);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413622u;
        LinkedList linkedList2 = this.f413620s;
        LinkedList linkedList3 = this.f413618q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f413608d);
            aVar.e(2, this.f413609e);
            aVar.e(3, this.f413610f);
            aVar.e(4, this.f413611g);
            aVar.e(5, this.f413612h);
            aVar.e(6, this.f413613i);
            aVar.e(7, this.f413614m);
            aVar.e(8, this.f413615n);
            aVar.e(9, this.f413616o);
            aVar.e(10, this.f413617p);
            aVar.g(11, 2, linkedList3);
            aVar.e(12, this.f413619r);
            aVar.g(13, 2, linkedList2);
            aVar.e(14, this.f413621t);
            aVar.g(15, 2, linkedList);
            String str = this.f413623v;
            if (str != null) {
                aVar.j(16, str);
            }
            String str2 = this.f413624w;
            if (str2 != null) {
                aVar.j(17, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f413608d) + 0 + gl5.a.e(2, this.f413609e) + gl5.a.e(3, this.f413610f) + gl5.a.e(4, this.f413611g) + gl5.a.e(5, this.f413612h) + gl5.a.e(6, this.f413613i) + gl5.a.e(7, this.f413614m) + gl5.a.e(8, this.f413615n) + gl5.a.e(9, this.f413616o) + gl5.a.e(10, this.f413617p) + gl5.a.g(11, 2, linkedList3) + gl5.a.e(12, this.f413619r) + gl5.a.g(13, 2, linkedList2) + gl5.a.e(14, this.f413621t) + gl5.a.g(15, 2, linkedList);
            String str3 = this.f413623v;
            if (str3 != null) {
                iE += gl5.a.j(16, str3);
            }
            String str4 = this.f413624w;
            return str4 != null ? iE + gl5.a.j(17, str4) : iE;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        wp6 wp6Var = (wp6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                wp6Var.f413608d = aVar3.g(iIntValue);
                return 0;
            case 2:
                wp6Var.f413609e = aVar3.g(iIntValue);
                return 0;
            case 3:
                wp6Var.f413610f = aVar3.g(iIntValue);
                return 0;
            case 4:
                wp6Var.f413611g = aVar3.g(iIntValue);
                return 0;
            case 5:
                wp6Var.f413612h = aVar3.g(iIntValue);
                return 0;
            case 6:
                wp6Var.f413613i = aVar3.g(iIntValue);
                return 0;
            case 7:
                wp6Var.f413614m = aVar3.g(iIntValue);
                return 0;
            case 8:
                wp6Var.f413615n = aVar3.g(iIntValue);
                return 0;
            case 9:
                wp6Var.f413616o = aVar3.g(iIntValue);
                return 0;
            case 10:
                wp6Var.f413617p = aVar3.g(iIntValue);
                return 0;
            case 11:
                wp6Var.f413618q.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 12:
                wp6Var.f413619r = aVar3.g(iIntValue);
                return 0;
            case 13:
                wp6Var.f413620s.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 14:
                wp6Var.f413621t = aVar3.g(iIntValue);
                return 0;
            case 15:
                wp6Var.f413622u.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 16:
                wp6Var.f413623v = aVar3.k(iIntValue);
                return 0;
            case 17:
                wp6Var.f413624w = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
