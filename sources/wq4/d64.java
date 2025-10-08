package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class d64 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public u54 f397174d;

    /* renamed from: e, reason: collision with root package name */
    public int f397175e;

    /* renamed from: f, reason: collision with root package name */
    public String f397176f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f397177g;

    /* renamed from: h, reason: collision with root package name */
    public long f397178h;

    /* renamed from: i, reason: collision with root package name */
    public long f397179i;

    /* renamed from: m, reason: collision with root package name */
    public String f397180m;

    /* renamed from: n, reason: collision with root package name */
    public int f397181n;

    /* renamed from: o, reason: collision with root package name */
    public float f397182o;

    /* renamed from: p, reason: collision with root package name */
    public float f397183p;

    /* renamed from: q, reason: collision with root package name */
    public final LinkedList f397184q = new LinkedList();

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f397185r = new LinkedList();

    /* renamed from: s, reason: collision with root package name */
    public int f397186s;

    /* renamed from: t, reason: collision with root package name */
    public String f397187t;

    /* renamed from: u, reason: collision with root package name */
    public int f397188u;

    /* renamed from: v, reason: collision with root package name */
    public String f397189v;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d64)) {
            return false;
        }
        d64 d64Var = (d64) fVar;
        return oy0.f.a(this.f397174d, d64Var.f397174d) && oy0.f.a(Integer.valueOf(this.f397175e), Integer.valueOf(d64Var.f397175e)) && oy0.f.a(this.f397176f, d64Var.f397176f) && oy0.f.a(Boolean.valueOf(this.f397177g), Boolean.valueOf(d64Var.f397177g)) && oy0.f.a(Long.valueOf(this.f397178h), Long.valueOf(d64Var.f397178h)) && oy0.f.a(Long.valueOf(this.f397179i), Long.valueOf(d64Var.f397179i)) && oy0.f.a(this.f397180m, d64Var.f397180m) && oy0.f.a(Integer.valueOf(this.f397181n), Integer.valueOf(d64Var.f397181n)) && oy0.f.a(Float.valueOf(this.f397182o), Float.valueOf(d64Var.f397182o)) && oy0.f.a(Float.valueOf(this.f397183p), Float.valueOf(d64Var.f397183p)) && oy0.f.a(this.f397184q, d64Var.f397184q) && oy0.f.a(this.f397185r, d64Var.f397185r) && oy0.f.a(Integer.valueOf(this.f397186s), Integer.valueOf(d64Var.f397186s)) && oy0.f.a(this.f397187t, d64Var.f397187t) && oy0.f.a(Integer.valueOf(this.f397188u), Integer.valueOf(d64Var.f397188u)) && oy0.f.a(this.f397189v, d64Var.f397189v);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397185r;
        LinkedList linkedList2 = this.f397184q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            u54 u54Var = this.f397174d;
            if (u54Var != null) {
                aVar.i(1, u54Var.computeSize());
                this.f397174d.writeFields(aVar);
            }
            aVar.e(2, this.f397175e);
            String str = this.f397176f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.a(7, this.f397177g);
            aVar.h(4, this.f397178h);
            aVar.h(5, this.f397179i);
            String str2 = this.f397180m;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.e(101, this.f397181n);
            aVar.d(102, this.f397182o);
            aVar.d(103, this.f397183p);
            aVar.g(105, 1, linkedList2);
            aVar.g(111, 8, linkedList);
            aVar.e(112, this.f397186s);
            String str3 = this.f397187t;
            if (str3 != null) {
                aVar.j(115, str3);
            }
            aVar.e(116, this.f397188u);
            String str4 = this.f397189v;
            if (str4 != null) {
                aVar.j(201, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            u54 u54Var2 = this.f397174d;
            int i17 = (u54Var2 != null ? gl5.a.i(1, u54Var2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f397175e);
            String str5 = this.f397176f;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iA = i17 + gl5.a.a(7, this.f397177g) + gl5.a.h(4, this.f397178h) + gl5.a.h(5, this.f397179i);
            String str6 = this.f397180m;
            if (str6 != null) {
                iA += gl5.a.j(6, str6);
            }
            int iE = iA + gl5.a.e(101, this.f397181n) + gl5.a.d(102, this.f397182o) + gl5.a.d(103, this.f397183p) + gl5.a.g(105, 1, linkedList2) + gl5.a.g(111, 8, linkedList) + gl5.a.e(112, this.f397186s);
            String str7 = this.f397187t;
            if (str7 != null) {
                iE += gl5.a.j(115, str7);
            }
            int iE2 = iE + gl5.a.e(116, this.f397188u);
            String str8 = this.f397189v;
            return str8 != null ? iE2 + gl5.a.j(201, str8) : iE2;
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
        d64 d64Var = (d64) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 105) {
            d64Var.f397184q.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue == 201) {
            d64Var.f397189v = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 111) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                dn3 dn3Var = new dn3();
                if (bArr2 != null && bArr2.length > 0) {
                    dn3Var.parseFrom(bArr2);
                }
                d64Var.f397185r.add(dn3Var);
            }
            return 0;
        }
        if (iIntValue == 112) {
            d64Var.f397186s = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 115) {
            d64Var.f397187t = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 116) {
            d64Var.f397188u = aVar3.g(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    u54 u54Var3 = new u54();
                    if (bArr3 != null && bArr3.length > 0) {
                        u54Var3.parseFrom(bArr3);
                    }
                    d64Var.f397174d = u54Var3;
                }
                return 0;
            case 2:
                d64Var.f397175e = aVar3.g(iIntValue);
                return 0;
            case 3:
                d64Var.f397176f = aVar3.k(iIntValue);
                return 0;
            case 4:
                d64Var.f397178h = aVar3.i(iIntValue);
                return 0;
            case 5:
                d64Var.f397179i = aVar3.i(iIntValue);
                return 0;
            case 6:
                d64Var.f397180m = aVar3.k(iIntValue);
                return 0;
            case 7:
                d64Var.f397177g = aVar3.c(iIntValue);
                return 0;
            default:
                switch (iIntValue) {
                    case 101:
                        d64Var.f397181n = aVar3.g(iIntValue);
                        return 0;
                    case 102:
                        d64Var.f397182o = aVar3.f(iIntValue);
                        return 0;
                    case 103:
                        d64Var.f397183p = aVar3.f(iIntValue);
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
