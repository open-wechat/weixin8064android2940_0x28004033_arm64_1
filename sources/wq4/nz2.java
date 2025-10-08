package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class nz2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f406144d;

    /* renamed from: e, reason: collision with root package name */
    public String f406145e;

    /* renamed from: f, reason: collision with root package name */
    public String f406146f;

    /* renamed from: g, reason: collision with root package name */
    public String f406147g;

    /* renamed from: h, reason: collision with root package name */
    public String f406148h;

    /* renamed from: i, reason: collision with root package name */
    public String f406149i;

    /* renamed from: m, reason: collision with root package name */
    public int f406150m;

    /* renamed from: n, reason: collision with root package name */
    public int f406151n;

    /* renamed from: o, reason: collision with root package name */
    public int f406152o;

    /* renamed from: p, reason: collision with root package name */
    public int f406153p;

    /* renamed from: q, reason: collision with root package name */
    public nh5 f406154q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nz2)) {
            return false;
        }
        nz2 nz2Var = (nz2) fVar;
        return oy0.f.a(Integer.valueOf(this.f406144d), Integer.valueOf(nz2Var.f406144d)) && oy0.f.a(this.f406145e, nz2Var.f406145e) && oy0.f.a(this.f406146f, nz2Var.f406146f) && oy0.f.a(this.f406147g, nz2Var.f406147g) && oy0.f.a(this.f406148h, nz2Var.f406148h) && oy0.f.a(this.f406149i, nz2Var.f406149i) && oy0.f.a(Integer.valueOf(this.f406150m), Integer.valueOf(nz2Var.f406150m)) && oy0.f.a(Integer.valueOf(this.f406151n), Integer.valueOf(nz2Var.f406151n)) && oy0.f.a(Integer.valueOf(this.f406152o), Integer.valueOf(nz2Var.f406152o)) && oy0.f.a(Integer.valueOf(this.f406153p), Integer.valueOf(nz2Var.f406153p)) && oy0.f.a(this.f406154q, nz2Var.f406154q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f406144d);
            String str = this.f406145e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f406146f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f406147g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f406148h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f406149i;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.e(8, this.f406150m);
            aVar.e(9, this.f406151n);
            aVar.e(11, this.f406152o);
            aVar.e(12, this.f406153p);
            nh5 nh5Var = this.f406154q;
            if (nh5Var != null) {
                aVar.i(13, nh5Var.computeSize());
                this.f406154q.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f406144d) + 0;
            String str6 = this.f406145e;
            if (str6 != null) {
                iE += gl5.a.j(2, str6);
            }
            String str7 = this.f406146f;
            if (str7 != null) {
                iE += gl5.a.j(3, str7);
            }
            String str8 = this.f406147g;
            if (str8 != null) {
                iE += gl5.a.j(4, str8);
            }
            String str9 = this.f406148h;
            if (str9 != null) {
                iE += gl5.a.j(5, str9);
            }
            String str10 = this.f406149i;
            if (str10 != null) {
                iE += gl5.a.j(7, str10);
            }
            int iE2 = iE + gl5.a.e(8, this.f406150m) + gl5.a.e(9, this.f406151n) + gl5.a.e(11, this.f406152o) + gl5.a.e(12, this.f406153p);
            nh5 nh5Var2 = this.f406154q;
            return nh5Var2 != null ? iE2 + gl5.a.i(13, nh5Var2.computeSize()) : iE2;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar2)) {
                if (!populateBuilderWithField(aVar2, this, nextFieldNumber)) {
                    aVar2.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar3 = (hl5.a) objArr[0];
        nz2 nz2Var = (nz2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                nz2Var.f406144d = aVar3.g(iIntValue);
                return 0;
            case 2:
                nz2Var.f406145e = aVar3.k(iIntValue);
                return 0;
            case 3:
                nz2Var.f406146f = aVar3.k(iIntValue);
                return 0;
            case 4:
                nz2Var.f406147g = aVar3.k(iIntValue);
                return 0;
            case 5:
                nz2Var.f406148h = aVar3.k(iIntValue);
                return 0;
            case 6:
            case 10:
            default:
                return -1;
            case 7:
                nz2Var.f406149i = aVar3.k(iIntValue);
                return 0;
            case 8:
                nz2Var.f406150m = aVar3.g(iIntValue);
                return 0;
            case 9:
                nz2Var.f406151n = aVar3.g(iIntValue);
                return 0;
            case 11:
                nz2Var.f406152o = aVar3.g(iIntValue);
                return 0;
            case 12:
                nz2Var.f406153p = aVar3.g(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    nh5 nh5Var3 = new nh5();
                    if (bArr != null && bArr.length > 0) {
                        nh5Var3.b(bArr);
                    }
                    nz2Var.f406154q = nh5Var3;
                }
                return 0;
        }
    }
}
