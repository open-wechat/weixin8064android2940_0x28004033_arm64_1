package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class vz5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f413005d;

    /* renamed from: e, reason: collision with root package name */
    public int f413006e;

    /* renamed from: f, reason: collision with root package name */
    public int f413007f;

    /* renamed from: g, reason: collision with root package name */
    public int f413008g;

    /* renamed from: h, reason: collision with root package name */
    public int f413009h;

    /* renamed from: i, reason: collision with root package name */
    public int f413010i;

    /* renamed from: m, reason: collision with root package name */
    public int f413011m;

    /* renamed from: o, reason: collision with root package name */
    public int f413013o;

    /* renamed from: p, reason: collision with root package name */
    public int f413014p;

    /* renamed from: r, reason: collision with root package name */
    public int f413016r;

    /* renamed from: s, reason: collision with root package name */
    public int f413017s;

    /* renamed from: n, reason: collision with root package name */
    public final LinkedList f413012n = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public final LinkedList f413015q = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vz5)) {
            return false;
        }
        vz5 vz5Var = (vz5) fVar;
        return oy0.f.a(Integer.valueOf(this.f413005d), Integer.valueOf(vz5Var.f413005d)) && oy0.f.a(Integer.valueOf(this.f413006e), Integer.valueOf(vz5Var.f413006e)) && oy0.f.a(Integer.valueOf(this.f413007f), Integer.valueOf(vz5Var.f413007f)) && oy0.f.a(Integer.valueOf(this.f413008g), Integer.valueOf(vz5Var.f413008g)) && oy0.f.a(Integer.valueOf(this.f413009h), Integer.valueOf(vz5Var.f413009h)) && oy0.f.a(Integer.valueOf(this.f413010i), Integer.valueOf(vz5Var.f413010i)) && oy0.f.a(Integer.valueOf(this.f413011m), Integer.valueOf(vz5Var.f413011m)) && oy0.f.a(this.f413012n, vz5Var.f413012n) && oy0.f.a(Integer.valueOf(this.f413013o), Integer.valueOf(vz5Var.f413013o)) && oy0.f.a(Integer.valueOf(this.f413014p), Integer.valueOf(vz5Var.f413014p)) && oy0.f.a(this.f413015q, vz5Var.f413015q) && oy0.f.a(Integer.valueOf(this.f413016r), Integer.valueOf(vz5Var.f413016r)) && oy0.f.a(Integer.valueOf(this.f413017s), Integer.valueOf(vz5Var.f413017s));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413015q;
        LinkedList linkedList2 = this.f413012n;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f413005d);
            aVar.e(2, this.f413006e);
            aVar.e(3, this.f413007f);
            aVar.e(4, this.f413008g);
            aVar.e(5, this.f413009h);
            aVar.e(6, this.f413010i);
            aVar.e(7, this.f413011m);
            aVar.g(8, 2, linkedList2);
            aVar.e(9, this.f413013o);
            aVar.e(10, this.f413014p);
            aVar.g(11, 2, linkedList);
            aVar.e(12, this.f413016r);
            aVar.e(13, this.f413017s);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f413005d) + 0 + gl5.a.e(2, this.f413006e) + gl5.a.e(3, this.f413007f) + gl5.a.e(4, this.f413008g) + gl5.a.e(5, this.f413009h) + gl5.a.e(6, this.f413010i) + gl5.a.e(7, this.f413011m) + gl5.a.g(8, 2, linkedList2) + gl5.a.e(9, this.f413013o) + gl5.a.e(10, this.f413014p) + gl5.a.g(11, 2, linkedList) + gl5.a.e(12, this.f413016r) + gl5.a.e(13, this.f413017s);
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
        vz5 vz5Var = (vz5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                vz5Var.f413005d = aVar3.g(iIntValue);
                return 0;
            case 2:
                vz5Var.f413006e = aVar3.g(iIntValue);
                return 0;
            case 3:
                vz5Var.f413007f = aVar3.g(iIntValue);
                return 0;
            case 4:
                vz5Var.f413008g = aVar3.g(iIntValue);
                return 0;
            case 5:
                vz5Var.f413009h = aVar3.g(iIntValue);
                return 0;
            case 6:
                vz5Var.f413010i = aVar3.g(iIntValue);
                return 0;
            case 7:
                vz5Var.f413011m = aVar3.g(iIntValue);
                return 0;
            case 8:
                vz5Var.f413012n.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 9:
                vz5Var.f413013o = aVar3.g(iIntValue);
                return 0;
            case 10:
                vz5Var.f413014p = aVar3.g(iIntValue);
                return 0;
            case 11:
                vz5Var.f413015q.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 12:
                vz5Var.f413016r = aVar3.g(iIntValue);
                return 0;
            case 13:
                vz5Var.f413017s = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
