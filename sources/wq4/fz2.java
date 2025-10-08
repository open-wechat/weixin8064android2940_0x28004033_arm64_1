package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class fz2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f399512d;

    /* renamed from: e, reason: collision with root package name */
    public String f399513e;

    /* renamed from: f, reason: collision with root package name */
    public String f399514f;

    /* renamed from: g, reason: collision with root package name */
    public int f399515g;

    /* renamed from: h, reason: collision with root package name */
    public int f399516h;

    /* renamed from: i, reason: collision with root package name */
    public int f399517i;

    /* renamed from: m, reason: collision with root package name */
    public int f399518m;

    /* renamed from: n, reason: collision with root package name */
    public long f399519n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f399520o;

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f399521p = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public String f399522q;

    /* renamed from: r, reason: collision with root package name */
    public String f399523r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fz2)) {
            return false;
        }
        fz2 fz2Var = (fz2) fVar;
        return oy0.f.a(this.f399512d, fz2Var.f399512d) && oy0.f.a(this.f399513e, fz2Var.f399513e) && oy0.f.a(this.f399514f, fz2Var.f399514f) && oy0.f.a(Integer.valueOf(this.f399515g), Integer.valueOf(fz2Var.f399515g)) && oy0.f.a(Integer.valueOf(this.f399516h), Integer.valueOf(fz2Var.f399516h)) && oy0.f.a(Integer.valueOf(this.f399517i), Integer.valueOf(fz2Var.f399517i)) && oy0.f.a(Integer.valueOf(this.f399518m), Integer.valueOf(fz2Var.f399518m)) && oy0.f.a(Long.valueOf(this.f399519n), Long.valueOf(fz2Var.f399519n)) && oy0.f.a(Boolean.valueOf(this.f399520o), Boolean.valueOf(fz2Var.f399520o)) && oy0.f.a(this.f399521p, fz2Var.f399521p) && oy0.f.a(this.f399522q, fz2Var.f399522q) && oy0.f.a(this.f399523r, fz2Var.f399523r);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f399521p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f399512d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f399513e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f399514f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f399515g);
            aVar.e(5, this.f399516h);
            aVar.e(6, this.f399517i);
            aVar.e(7, this.f399518m);
            aVar.h(8, this.f399519n);
            aVar.a(9, this.f399520o);
            aVar.g(10, 8, linkedList);
            String str4 = this.f399522q;
            if (str4 != null) {
                aVar.j(11, str4);
            }
            String str5 = this.f399523r;
            if (str5 == null) {
                return 0;
            }
            aVar.j(12, str5);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f399512d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f399513e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f399514f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            int iE = iJ + gl5.a.e(4, this.f399515g) + gl5.a.e(5, this.f399516h) + gl5.a.e(6, this.f399517i) + gl5.a.e(7, this.f399518m) + gl5.a.h(8, this.f399519n) + gl5.a.a(9, this.f399520o) + gl5.a.g(10, 8, linkedList);
            String str9 = this.f399522q;
            if (str9 != null) {
                iE += gl5.a.j(11, str9);
            }
            String str10 = this.f399523r;
            return str10 != null ? iE + gl5.a.j(12, str10) : iE;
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
        fz2 fz2Var = (fz2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                fz2Var.f399512d = aVar3.k(iIntValue);
                return 0;
            case 2:
                fz2Var.f399513e = aVar3.k(iIntValue);
                return 0;
            case 3:
                fz2Var.f399514f = aVar3.k(iIntValue);
                return 0;
            case 4:
                fz2Var.f399515g = aVar3.g(iIntValue);
                return 0;
            case 5:
                fz2Var.f399516h = aVar3.g(iIntValue);
                return 0;
            case 6:
                fz2Var.f399517i = aVar3.g(iIntValue);
                return 0;
            case 7:
                fz2Var.f399518m = aVar3.g(iIntValue);
                return 0;
            case 8:
                fz2Var.f399519n = aVar3.i(iIntValue);
                return 0;
            case 9:
                fz2Var.f399520o = aVar3.c(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    gz2 gz2Var = new gz2();
                    if (bArr2 != null && bArr2.length > 0) {
                        gz2Var.parseFrom(bArr2);
                    }
                    fz2Var.f399521p.add(gz2Var);
                }
                return 0;
            case 11:
                fz2Var.f399522q = aVar3.k(iIntValue);
                return 0;
            case 12:
                fz2Var.f399523r = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
