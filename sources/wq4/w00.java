package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class w00 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f413029d;

    /* renamed from: e, reason: collision with root package name */
    public String f413030e;

    /* renamed from: f, reason: collision with root package name */
    public int f413031f;

    /* renamed from: g, reason: collision with root package name */
    public int f413032g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f413033h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public String f413034i;

    /* renamed from: m, reason: collision with root package name */
    public String f413035m;

    /* renamed from: n, reason: collision with root package name */
    public String f413036n;

    /* renamed from: o, reason: collision with root package name */
    public String f413037o;

    /* renamed from: p, reason: collision with root package name */
    public int f413038p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w00)) {
            return false;
        }
        w00 w00Var = (w00) fVar;
        return oy0.f.a(Integer.valueOf(this.f413029d), Integer.valueOf(w00Var.f413029d)) && oy0.f.a(this.f413030e, w00Var.f413030e) && oy0.f.a(Integer.valueOf(this.f413031f), Integer.valueOf(w00Var.f413031f)) && oy0.f.a(Integer.valueOf(this.f413032g), Integer.valueOf(w00Var.f413032g)) && oy0.f.a(this.f413033h, w00Var.f413033h) && oy0.f.a(this.f413034i, w00Var.f413034i) && oy0.f.a(this.f413035m, w00Var.f413035m) && oy0.f.a(this.f413036n, w00Var.f413036n) && oy0.f.a(this.f413037o, w00Var.f413037o) && oy0.f.a(Integer.valueOf(this.f413038p), Integer.valueOf(w00Var.f413038p));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413033h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f413029d);
            String str = this.f413030e;
            if (str != null) {
                aVar.j(7, str);
            }
            aVar.e(2, this.f413031f);
            aVar.e(3, this.f413032g);
            aVar.g(4, 8, linkedList);
            String str2 = this.f413034i;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f413035m;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f413036n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f413037o;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            aVar.e(10, this.f413038p);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f413029d) + 0;
            String str6 = this.f413030e;
            if (str6 != null) {
                iE += gl5.a.j(7, str6);
            }
            int iE2 = iE + gl5.a.e(2, this.f413031f) + gl5.a.e(3, this.f413032g) + gl5.a.g(4, 8, linkedList);
            String str7 = this.f413034i;
            if (str7 != null) {
                iE2 += gl5.a.j(5, str7);
            }
            String str8 = this.f413035m;
            if (str8 != null) {
                iE2 += gl5.a.j(6, str8);
            }
            String str9 = this.f413036n;
            if (str9 != null) {
                iE2 += gl5.a.j(8, str9);
            }
            String str10 = this.f413037o;
            if (str10 != null) {
                iE2 += gl5.a.j(9, str10);
            }
            return iE2 + gl5.a.e(10, this.f413038p);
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
        w00 w00Var = (w00) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                w00Var.f413029d = aVar3.g(iIntValue);
                return 0;
            case 2:
                w00Var.f413031f = aVar3.g(iIntValue);
                return 0;
            case 3:
                w00Var.f413032g = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    wt3 wt3Var = new wt3();
                    if (bArr2 != null && bArr2.length > 0) {
                        wt3Var.parseFrom(bArr2);
                    }
                    w00Var.f413033h.add(wt3Var);
                }
                return 0;
            case 5:
                w00Var.f413034i = aVar3.k(iIntValue);
                return 0;
            case 6:
                w00Var.f413035m = aVar3.k(iIntValue);
                return 0;
            case 7:
                w00Var.f413030e = aVar3.k(iIntValue);
                return 0;
            case 8:
                w00Var.f413036n = aVar3.k(iIntValue);
                return 0;
            case 9:
                w00Var.f413037o = aVar3.k(iIntValue);
                return 0;
            case 10:
                w00Var.f413038p = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
