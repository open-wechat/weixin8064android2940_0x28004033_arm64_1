package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class n7 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f242667d;

    /* renamed from: e, reason: collision with root package name */
    public String f242668e;

    /* renamed from: f, reason: collision with root package name */
    public String f242669f;

    /* renamed from: h, reason: collision with root package name */
    public String f242671h;

    /* renamed from: i, reason: collision with root package name */
    public String f242672i;

    /* renamed from: n, reason: collision with root package name */
    public int f242674n;

    /* renamed from: o, reason: collision with root package name */
    public int f242675o;

    /* renamed from: p, reason: collision with root package name */
    public String f242676p;

    /* renamed from: q, reason: collision with root package name */
    public String f242677q;

    /* renamed from: s, reason: collision with root package name */
    public long f242679s;

    /* renamed from: t, reason: collision with root package name */
    public int f242680t;

    /* renamed from: u, reason: collision with root package name */
    public int f242681u;

    /* renamed from: v, reason: collision with root package name */
    public int f242682v;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f242670g = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f242673m = new LinkedList();

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f242678r = new LinkedList();

    /* renamed from: w, reason: collision with root package name */
    public final boolean[] f242683w = new boolean[17];

    static {
        new n7();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public n7 parseFrom(byte[] bArr) {
        return (n7) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n7)) {
            return false;
        }
        n7 n7Var = (n7) fVar;
        return oy0.f.a(this.f242667d, n7Var.f242667d) && oy0.f.a(this.f242668e, n7Var.f242668e) && oy0.f.a(this.f242669f, n7Var.f242669f) && oy0.f.a(this.f242670g, n7Var.f242670g) && oy0.f.a(this.f242671h, n7Var.f242671h) && oy0.f.a(this.f242672i, n7Var.f242672i) && oy0.f.a(this.f242673m, n7Var.f242673m) && oy0.f.a(Integer.valueOf(this.f242674n), Integer.valueOf(n7Var.f242674n)) && oy0.f.a(Integer.valueOf(this.f242675o), Integer.valueOf(n7Var.f242675o)) && oy0.f.a(this.f242676p, n7Var.f242676p) && oy0.f.a(this.f242677q, n7Var.f242677q) && oy0.f.a(this.f242678r, n7Var.f242678r) && oy0.f.a(Long.valueOf(this.f242679s), Long.valueOf(n7Var.f242679s)) && oy0.f.a(Integer.valueOf(this.f242680t), Integer.valueOf(n7Var.f242680t)) && oy0.f.a(Integer.valueOf(this.f242681u), Integer.valueOf(n7Var.f242681u)) && oy0.f.a(Integer.valueOf(this.f242682v), Integer.valueOf(n7Var.f242682v));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new n7();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f242678r;
        LinkedList linkedList2 = this.f242673m;
        LinkedList linkedList3 = this.f242670g;
        int iJ = 0;
        boolean[] zArr = this.f242683w;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f242667d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f242668e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f242669f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            aVar.g(4, 1, linkedList3);
            String str4 = this.f242671h;
            if (str4 != null && zArr[5]) {
                aVar.j(5, str4);
            }
            String str5 = this.f242672i;
            if (str5 != null && zArr[6]) {
                aVar.j(6, str5);
            }
            aVar.g(7, 8, linkedList2);
            if (zArr[8]) {
                aVar.e(8, this.f242674n);
            }
            if (zArr[9]) {
                aVar.e(9, this.f242675o);
            }
            String str6 = this.f242676p;
            if (str6 != null && zArr[10]) {
                aVar.j(10, str6);
            }
            String str7 = this.f242677q;
            if (str7 != null && zArr[11]) {
                aVar.j(11, str7);
            }
            aVar.g(12, 1, linkedList);
            if (zArr[13]) {
                aVar.h(13, this.f242679s);
            }
            if (zArr[14]) {
                aVar.e(14, this.f242680t);
            }
            if (zArr[15]) {
                aVar.e(15, this.f242681u);
            }
            if (zArr[16]) {
                aVar.e(16, this.f242682v);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f242667d;
            if (str8 != null && zArr[1]) {
                iJ = gl5.a.j(1, str8) + 0;
            }
            String str9 = this.f242668e;
            if (str9 != null && zArr[2]) {
                iJ += gl5.a.j(2, str9);
            }
            String str10 = this.f242669f;
            if (str10 != null && zArr[3]) {
                iJ += gl5.a.j(3, str10);
            }
            int iG = iJ + gl5.a.g(4, 1, linkedList3);
            String str11 = this.f242671h;
            if (str11 != null && zArr[5]) {
                iG += gl5.a.j(5, str11);
            }
            String str12 = this.f242672i;
            if (str12 != null && zArr[6]) {
                iG += gl5.a.j(6, str12);
            }
            int iG2 = iG + gl5.a.g(7, 8, linkedList2);
            if (zArr[8]) {
                iG2 += gl5.a.e(8, this.f242674n);
            }
            if (zArr[9]) {
                iG2 += gl5.a.e(9, this.f242675o);
            }
            String str13 = this.f242676p;
            if (str13 != null && zArr[10]) {
                iG2 += gl5.a.j(10, str13);
            }
            String str14 = this.f242677q;
            if (str14 != null && zArr[11]) {
                iG2 += gl5.a.j(11, str14);
            }
            int iG3 = iG2 + gl5.a.g(12, 1, linkedList);
            if (zArr[13]) {
                iG3 += gl5.a.h(13, this.f242679s);
            }
            if (zArr[14]) {
                iG3 += gl5.a.e(14, this.f242680t);
            }
            if (zArr[15]) {
                iG3 += gl5.a.e(15, this.f242681u);
            }
            return zArr[16] ? iG3 + gl5.a.e(16, this.f242682v) : iG3;
        }
        if (i16 == 2) {
            linkedList3.clear();
            linkedList2.clear();
            linkedList.clear();
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f242667d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f242668e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f242669f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                linkedList3.add(aVar3.k(iIntValue));
                zArr[4] = true;
                return 0;
            case 5:
                this.f242671h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f242672i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    yo yoVar = new yo();
                    if (bArr != null && bArr.length > 0) {
                        yoVar.parseFrom(bArr);
                    }
                    linkedList2.add(yoVar);
                }
                zArr[7] = true;
                return 0;
            case 8:
                this.f242674n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f242675o = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f242676p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f242677q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                linkedList.add(aVar3.k(iIntValue));
                zArr[12] = true;
                return 0;
            case 13:
                this.f242679s = aVar3.i(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f242680t = aVar3.g(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                this.f242681u = aVar3.g(iIntValue);
                zArr[15] = true;
                return 0;
            case 16:
                this.f242682v = aVar3.g(iIntValue);
                zArr[16] = true;
                return 0;
            default:
                return -1;
        }
    }
}
