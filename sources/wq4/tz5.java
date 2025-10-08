package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class tz5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f411183d;

    /* renamed from: e, reason: collision with root package name */
    public int f411184e;

    /* renamed from: f, reason: collision with root package name */
    public int f411185f;

    /* renamed from: g, reason: collision with root package name */
    public ko6 f411186g;

    /* renamed from: h, reason: collision with root package name */
    public int f411187h;

    /* renamed from: i, reason: collision with root package name */
    public int f411188i;

    /* renamed from: m, reason: collision with root package name */
    public int f411189m;

    /* renamed from: n, reason: collision with root package name */
    public int f411190n;

    /* renamed from: p, reason: collision with root package name */
    public int f411192p;

    /* renamed from: r, reason: collision with root package name */
    public int f411194r;

    /* renamed from: t, reason: collision with root package name */
    public String f411196t;

    /* renamed from: o, reason: collision with root package name */
    public LinkedList f411191o = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public LinkedList f411193q = new LinkedList();

    /* renamed from: s, reason: collision with root package name */
    public LinkedList f411195s = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tz5)) {
            return false;
        }
        tz5 tz5Var = (tz5) fVar;
        return oy0.f.a(Integer.valueOf(this.f411183d), Integer.valueOf(tz5Var.f411183d)) && oy0.f.a(Integer.valueOf(this.f411184e), Integer.valueOf(tz5Var.f411184e)) && oy0.f.a(Integer.valueOf(this.f411185f), Integer.valueOf(tz5Var.f411185f)) && oy0.f.a(this.f411186g, tz5Var.f411186g) && oy0.f.a(Integer.valueOf(this.f411187h), Integer.valueOf(tz5Var.f411187h)) && oy0.f.a(Integer.valueOf(this.f411188i), Integer.valueOf(tz5Var.f411188i)) && oy0.f.a(Integer.valueOf(this.f411189m), Integer.valueOf(tz5Var.f411189m)) && oy0.f.a(Integer.valueOf(this.f411190n), Integer.valueOf(tz5Var.f411190n)) && oy0.f.a(this.f411191o, tz5Var.f411191o) && oy0.f.a(Integer.valueOf(this.f411192p), Integer.valueOf(tz5Var.f411192p)) && oy0.f.a(this.f411193q, tz5Var.f411193q) && oy0.f.a(Integer.valueOf(this.f411194r), Integer.valueOf(tz5Var.f411194r)) && oy0.f.a(this.f411195s, tz5Var.f411195s) && oy0.f.a(this.f411196t, tz5Var.f411196t);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f411183d);
            aVar.e(2, this.f411184e);
            aVar.e(3, this.f411185f);
            ko6 ko6Var = this.f411186g;
            if (ko6Var != null) {
                aVar.i(4, ko6Var.computeSize());
                this.f411186g.writeFields(aVar);
            }
            aVar.e(5, this.f411187h);
            aVar.e(6, this.f411188i);
            aVar.e(7, this.f411189m);
            aVar.e(8, this.f411190n);
            aVar.k(9, 2, this.f411191o);
            aVar.e(10, this.f411192p);
            aVar.k(11, 2, this.f411193q);
            aVar.e(12, this.f411194r);
            aVar.k(13, 2, this.f411195s);
            String str = this.f411196t;
            if (str == null) {
                return 0;
            }
            aVar.j(14, str);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f411183d) + 0 + gl5.a.e(2, this.f411184e) + gl5.a.e(3, this.f411185f);
            ko6 ko6Var2 = this.f411186g;
            if (ko6Var2 != null) {
                iE += gl5.a.i(4, ko6Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(5, this.f411187h) + gl5.a.e(6, this.f411188i) + gl5.a.e(7, this.f411189m) + gl5.a.e(8, this.f411190n) + gl5.a.k(9, 2, this.f411191o) + gl5.a.e(10, this.f411192p) + gl5.a.k(11, 2, this.f411193q) + gl5.a.e(12, this.f411194r) + gl5.a.k(13, 2, this.f411195s);
            String str2 = this.f411196t;
            return str2 != null ? iE2 + gl5.a.j(14, str2) : iE2;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f411191o.clear();
            this.f411193q.clear();
            this.f411195s.clear();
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
        tz5 tz5Var = (tz5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                tz5Var.f411183d = aVar3.g(iIntValue);
                return 0;
            case 2:
                tz5Var.f411184e = aVar3.g(iIntValue);
                return 0;
            case 3:
                tz5Var.f411185f = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    ko6 ko6Var3 = new ko6();
                    if (bArr2 != null && bArr2.length > 0) {
                        ko6Var3.parseFrom(bArr2);
                    }
                    tz5Var.f411186g = ko6Var3;
                }
                return 0;
            case 5:
                tz5Var.f411187h = aVar3.g(iIntValue);
                return 0;
            case 6:
                tz5Var.f411188i = aVar3.g(iIntValue);
                return 0;
            case 7:
                tz5Var.f411189m = aVar3.g(iIntValue);
                return 0;
            case 8:
                tz5Var.f411190n = aVar3.g(iIntValue);
                return 0;
            case 9:
                byte[] bArr3 = aVar3.d(iIntValue).f181696a;
                jl5.a aVar4 = new jl5.a(bArr3, 0, bArr3.length);
                LinkedList linkedList = new LinkedList();
                while (aVar4.f280927c < aVar4.f280926b) {
                    linkedList.add(Integer.valueOf(aVar4.f()));
                }
                tz5Var.f411191o = linkedList;
                return 0;
            case 10:
                tz5Var.f411192p = aVar3.g(iIntValue);
                return 0;
            case 11:
                byte[] bArr4 = aVar3.d(iIntValue).f181696a;
                jl5.a aVar5 = new jl5.a(bArr4, 0, bArr4.length);
                LinkedList linkedList2 = new LinkedList();
                while (aVar5.f280927c < aVar5.f280926b) {
                    linkedList2.add(Integer.valueOf(aVar5.f()));
                }
                tz5Var.f411193q = linkedList2;
                return 0;
            case 12:
                tz5Var.f411194r = aVar3.g(iIntValue);
                return 0;
            case 13:
                byte[] bArr5 = aVar3.d(iIntValue).f181696a;
                jl5.a aVar6 = new jl5.a(bArr5, 0, bArr5.length);
                LinkedList linkedList3 = new LinkedList();
                while (aVar6.f280927c < aVar6.f280926b) {
                    linkedList3.add(Integer.valueOf(aVar6.f()));
                }
                tz5Var.f411195s = linkedList3;
                return 0;
            case 14:
                tz5Var.f411196t = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
