package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class ar2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f395031d;

    /* renamed from: e, reason: collision with root package name */
    public String f395032e;

    /* renamed from: g, reason: collision with root package name */
    public String f395034g;

    /* renamed from: i, reason: collision with root package name */
    public String f395036i;

    /* renamed from: p, reason: collision with root package name */
    public int f395040p;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f395033f = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f395035h = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f395037m = new LinkedList();

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f395038n = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f395039o = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ar2)) {
            return false;
        }
        ar2 ar2Var = (ar2) fVar;
        return oy0.f.a(this.f395031d, ar2Var.f395031d) && oy0.f.a(this.f395032e, ar2Var.f395032e) && oy0.f.a(this.f395033f, ar2Var.f395033f) && oy0.f.a(this.f395034g, ar2Var.f395034g) && oy0.f.a(this.f395035h, ar2Var.f395035h) && oy0.f.a(this.f395036i, ar2Var.f395036i) && oy0.f.a(this.f395037m, ar2Var.f395037m) && oy0.f.a(this.f395038n, ar2Var.f395038n) && oy0.f.a(this.f395039o, ar2Var.f395039o) && oy0.f.a(Integer.valueOf(this.f395040p), Integer.valueOf(ar2Var.f395040p));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395039o;
        LinkedList linkedList2 = this.f395038n;
        LinkedList linkedList3 = this.f395037m;
        LinkedList linkedList4 = this.f395035h;
        LinkedList linkedList5 = this.f395033f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f395031d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f395032e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.g(3, 1, linkedList5);
            String str3 = this.f395034g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.g(5, 1, linkedList4);
            String str4 = this.f395036i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            aVar.g(7, 1, linkedList3);
            aVar.g(8, 1, linkedList2);
            aVar.g(9, 1, linkedList);
            aVar.e(10, this.f395040p);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f395031d;
            int iJ = str5 != null ? gl5.a.j(1, str5) + 0 : 0;
            String str6 = this.f395032e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            int iG = iJ + gl5.a.g(3, 1, linkedList5);
            String str7 = this.f395034g;
            if (str7 != null) {
                iG += gl5.a.j(4, str7);
            }
            int iG2 = iG + gl5.a.g(5, 1, linkedList4);
            String str8 = this.f395036i;
            if (str8 != null) {
                iG2 += gl5.a.j(6, str8);
            }
            return iG2 + gl5.a.g(7, 1, linkedList3) + gl5.a.g(8, 1, linkedList2) + gl5.a.g(9, 1, linkedList) + gl5.a.e(10, this.f395040p);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        ar2 ar2Var = (ar2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                ar2Var.f395031d = aVar3.k(iIntValue);
                return 0;
            case 2:
                ar2Var.f395032e = aVar3.k(iIntValue);
                return 0;
            case 3:
                ar2Var.f395033f.add(aVar3.k(iIntValue));
                return 0;
            case 4:
                ar2Var.f395034g = aVar3.k(iIntValue);
                return 0;
            case 5:
                ar2Var.f395035h.add(aVar3.k(iIntValue));
                return 0;
            case 6:
                ar2Var.f395036i = aVar3.k(iIntValue);
                return 0;
            case 7:
                ar2Var.f395037m.add(aVar3.k(iIntValue));
                return 0;
            case 8:
                ar2Var.f395038n.add(aVar3.k(iIntValue));
                return 0;
            case 9:
                ar2Var.f395039o.add(aVar3.k(iIntValue));
                return 0;
            case 10:
                ar2Var.f395040p = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
