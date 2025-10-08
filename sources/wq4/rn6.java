package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class rn6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f409189d;

    /* renamed from: e, reason: collision with root package name */
    public nh5 f409190e;

    /* renamed from: f, reason: collision with root package name */
    public int f409191f;

    /* renamed from: g, reason: collision with root package name */
    public String f409192g;

    /* renamed from: h, reason: collision with root package name */
    public int f409193h;

    /* renamed from: i, reason: collision with root package name */
    public int f409194i;

    /* renamed from: m, reason: collision with root package name */
    public int f409195m;

    /* renamed from: n, reason: collision with root package name */
    public int f409196n;

    /* renamed from: o, reason: collision with root package name */
    public int f409197o;

    /* renamed from: p, reason: collision with root package name */
    public int f409198p;

    /* renamed from: q, reason: collision with root package name */
    public int f409199q;

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f409200r = new LinkedList();

    /* renamed from: s, reason: collision with root package name */
    public final LinkedList f409201s = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rn6)) {
            return false;
        }
        rn6 rn6Var = (rn6) fVar;
        return oy0.f.a(this.BaseRequest, rn6Var.BaseRequest) && oy0.f.a(this.f409189d, rn6Var.f409189d) && oy0.f.a(this.f409190e, rn6Var.f409190e) && oy0.f.a(Integer.valueOf(this.f409191f), Integer.valueOf(rn6Var.f409191f)) && oy0.f.a(this.f409192g, rn6Var.f409192g) && oy0.f.a(Integer.valueOf(this.f409193h), Integer.valueOf(rn6Var.f409193h)) && oy0.f.a(Integer.valueOf(this.f409194i), Integer.valueOf(rn6Var.f409194i)) && oy0.f.a(Integer.valueOf(this.f409195m), Integer.valueOf(rn6Var.f409195m)) && oy0.f.a(Integer.valueOf(this.f409196n), Integer.valueOf(rn6Var.f409196n)) && oy0.f.a(Integer.valueOf(this.f409197o), Integer.valueOf(rn6Var.f409197o)) && oy0.f.a(Integer.valueOf(this.f409198p), Integer.valueOf(rn6Var.f409198p)) && oy0.f.a(Integer.valueOf(this.f409199q), Integer.valueOf(rn6Var.f409199q)) && oy0.f.a(this.f409200r, rn6Var.f409200r) && oy0.f.a(this.f409201s, rn6Var.f409201s);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f409201s;
        LinkedList linkedList2 = this.f409200r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f409189d;
            if (str != null) {
                aVar.j(2, str);
            }
            nh5 nh5Var = this.f409190e;
            if (nh5Var != null) {
                aVar.i(3, nh5Var.computeSize());
                this.f409190e.writeFields(aVar);
            }
            aVar.e(4, this.f409191f);
            String str2 = this.f409192g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f409193h);
            aVar.e(7, this.f409194i);
            aVar.e(8, this.f409195m);
            aVar.e(9, this.f409196n);
            aVar.e(10, this.f409197o);
            aVar.e(11, this.f409198p);
            aVar.e(12, this.f409199q);
            aVar.g(13, 8, linkedList2);
            aVar.g(14, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            String str3 = this.f409189d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            nh5 nh5Var2 = this.f409190e;
            if (nh5Var2 != null) {
                i17 += gl5.a.i(3, nh5Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(4, this.f409191f);
            String str4 = this.f409192g;
            if (str4 != null) {
                iE += gl5.a.j(5, str4);
            }
            return iE + gl5.a.e(6, this.f409193h) + gl5.a.e(7, this.f409194i) + gl5.a.e(8, this.f409195m) + gl5.a.e(9, this.f409196n) + gl5.a.e(10, this.f409197o) + gl5.a.e(11, this.f409198p) + gl5.a.e(12, this.f409199q) + gl5.a.g(13, 8, linkedList2) + gl5.a.g(14, 8, linkedList);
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
        rn6 rn6Var = (rn6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    rn6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                rn6Var.f409189d = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var3 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var3.b(bArr3);
                    }
                    rn6Var.f409190e = nh5Var3;
                }
                return 0;
            case 4:
                rn6Var.f409191f = aVar3.g(iIntValue);
                return 0;
            case 5:
                rn6Var.f409192g = aVar3.k(iIntValue);
                return 0;
            case 6:
                rn6Var.f409193h = aVar3.g(iIntValue);
                return 0;
            case 7:
                rn6Var.f409194i = aVar3.g(iIntValue);
                return 0;
            case 8:
                rn6Var.f409195m = aVar3.g(iIntValue);
                return 0;
            case 9:
                rn6Var.f409196n = aVar3.g(iIntValue);
                return 0;
            case 10:
                rn6Var.f409197o = aVar3.g(iIntValue);
                return 0;
            case 11:
                rn6Var.f409198p = aVar3.g(iIntValue);
                return 0;
            case 12:
                rn6Var.f409199q = aVar3.g(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    oh5 oh5Var = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var.b(bArr4);
                    }
                    rn6Var.f409200r.add(oh5Var);
                }
                return 0;
            case 14:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    nh5 nh5Var4 = new nh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        nh5Var4.b(bArr5);
                    }
                    rn6Var.f409201s.add(nh5Var4);
                }
                return 0;
            default:
                return -1;
        }
    }
}
