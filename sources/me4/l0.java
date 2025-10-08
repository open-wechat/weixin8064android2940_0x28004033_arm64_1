package me4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class l0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f304569d;

    /* renamed from: e, reason: collision with root package name */
    public double f304570e;

    /* renamed from: f, reason: collision with root package name */
    public double f304571f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f304572g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f304573h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public double f304574i;

    /* renamed from: m, reason: collision with root package name */
    public double f304575m;

    /* renamed from: n, reason: collision with root package name */
    public int f304576n;

    /* renamed from: o, reason: collision with root package name */
    public String f304577o;

    /* renamed from: p, reason: collision with root package name */
    public String f304578p;

    /* renamed from: q, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f304579q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) fVar;
        return oy0.f.a(this.f304569d, l0Var.f304569d) && oy0.f.a(Double.valueOf(this.f304570e), Double.valueOf(l0Var.f304570e)) && oy0.f.a(Double.valueOf(this.f304571f), Double.valueOf(l0Var.f304571f)) && oy0.f.a(this.f304572g, l0Var.f304572g) && oy0.f.a(this.f304573h, l0Var.f304573h) && oy0.f.a(Double.valueOf(this.f304574i), Double.valueOf(l0Var.f304574i)) && oy0.f.a(Double.valueOf(this.f304575m), Double.valueOf(l0Var.f304575m)) && oy0.f.a(Integer.valueOf(this.f304576n), Integer.valueOf(l0Var.f304576n)) && oy0.f.a(this.f304577o, l0Var.f304577o) && oy0.f.a(this.f304578p, l0Var.f304578p) && oy0.f.a(this.f304579q, l0Var.f304579q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f304573h;
        LinkedList linkedList2 = this.f304572g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f304569d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.c(2, this.f304570e);
            aVar.c(3, this.f304571f);
            aVar.g(4, 8, linkedList2);
            aVar.g(5, 8, linkedList);
            aVar.c(6, this.f304574i);
            aVar.c(7, this.f304575m);
            aVar.e(8, this.f304576n);
            String str2 = this.f304577o;
            if (str2 != null) {
                aVar.j(9, str2);
            }
            String str3 = this.f304578p;
            if (str3 != null) {
                aVar.j(10, str3);
            }
            com.tencent.mm.protobuf.g gVar = this.f304579q;
            if (gVar == null) {
                return 0;
            }
            aVar.b(11, gVar);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f304569d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.c(2, this.f304570e) + gl5.a.c(3, this.f304571f) + gl5.a.g(4, 8, linkedList2) + gl5.a.g(5, 8, linkedList) + gl5.a.c(6, this.f304574i) + gl5.a.c(7, this.f304575m) + gl5.a.e(8, this.f304576n);
            String str5 = this.f304577o;
            if (str5 != null) {
                iJ += gl5.a.j(9, str5);
            }
            String str6 = this.f304578p;
            if (str6 != null) {
                iJ += gl5.a.j(10, str6);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f304579q;
            return gVar2 != null ? iJ + gl5.a.b(11, gVar2) : iJ;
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
        l0 l0Var = (l0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                l0Var.f304569d = aVar3.k(iIntValue);
                return 0;
            case 2:
                l0Var.f304570e = aVar3.e(iIntValue);
                return 0;
            case 3:
                l0Var.f304571f = aVar3.e(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    j jVar = new j();
                    if (bArr2 != null && bArr2.length > 0) {
                        jVar.parseFrom(bArr2);
                    }
                    l0Var.f304572g.add(jVar);
                }
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    i1 i1Var = new i1();
                    if (bArr3 != null && bArr3.length > 0) {
                        i1Var.parseFrom(bArr3);
                    }
                    l0Var.f304573h.add(i1Var);
                }
                return 0;
            case 6:
                l0Var.f304574i = aVar3.e(iIntValue);
                return 0;
            case 7:
                l0Var.f304575m = aVar3.e(iIntValue);
                return 0;
            case 8:
                l0Var.f304576n = aVar3.g(iIntValue);
                return 0;
            case 9:
                l0Var.f304577o = aVar3.k(iIntValue);
                return 0;
            case 10:
                l0Var.f304578p = aVar3.k(iIntValue);
                return 0;
            case 11:
                l0Var.f304579q = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
