package gf5;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class q70 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f243598d;

    /* renamed from: e, reason: collision with root package name */
    public j70 f243599e;

    /* renamed from: f, reason: collision with root package name */
    public String f243600f;

    /* renamed from: g, reason: collision with root package name */
    public String f243601g;

    /* renamed from: h, reason: collision with root package name */
    public int f243602h;

    /* renamed from: i, reason: collision with root package name */
    public String f243603i;

    /* renamed from: m, reason: collision with root package name */
    public String f243604m;

    /* renamed from: n, reason: collision with root package name */
    public int f243605n;

    /* renamed from: p, reason: collision with root package name */
    public String f243607p;

    /* renamed from: q, reason: collision with root package name */
    public String f243608q;

    /* renamed from: r, reason: collision with root package name */
    public String f243609r;

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f243606o = new LinkedList();

    /* renamed from: s, reason: collision with root package name */
    public final LinkedList f243610s = new LinkedList();

    /* renamed from: t, reason: collision with root package name */
    public final boolean[] f243611t = new boolean[15];

    static {
        new q70();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public q70 parseFrom(byte[] bArr) {
        return (q70) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q70)) {
            return false;
        }
        q70 q70Var = (q70) fVar;
        return oy0.f.a(Long.valueOf(this.f243598d), Long.valueOf(q70Var.f243598d)) && oy0.f.a(this.f243599e, q70Var.f243599e) && oy0.f.a(this.f243600f, q70Var.f243600f) && oy0.f.a(this.f243601g, q70Var.f243601g) && oy0.f.a(Integer.valueOf(this.f243602h), Integer.valueOf(q70Var.f243602h)) && oy0.f.a(this.f243603i, q70Var.f243603i) && oy0.f.a(this.f243604m, q70Var.f243604m) && oy0.f.a(Integer.valueOf(this.f243605n), Integer.valueOf(q70Var.f243605n)) && oy0.f.a(this.f243606o, q70Var.f243606o) && oy0.f.a(this.f243607p, q70Var.f243607p) && oy0.f.a(this.f243608q, q70Var.f243608q) && oy0.f.a(this.f243609r, q70Var.f243609r) && oy0.f.a(this.f243610s, q70Var.f243610s);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new q70();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f243610s;
        LinkedList linkedList2 = this.f243606o;
        boolean[] zArr = this.f243611t;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f243598d);
            }
            j70 j70Var = this.f243599e;
            if (j70Var != null && zArr[2]) {
                aVar.i(2, j70Var.computeSize());
                this.f243599e.writeFields(aVar);
            }
            String str = this.f243600f;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            String str2 = this.f243601g;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            if (zArr[6]) {
                aVar.e(6, this.f243602h);
            }
            String str3 = this.f243603i;
            if (str3 != null && zArr[7]) {
                aVar.j(7, str3);
            }
            String str4 = this.f243604m;
            if (str4 != null && zArr[8]) {
                aVar.j(8, str4);
            }
            if (zArr[9]) {
                aVar.e(9, this.f243605n);
            }
            aVar.g(10, 8, linkedList2);
            String str5 = this.f243607p;
            if (str5 != null && zArr[11]) {
                aVar.j(11, str5);
            }
            String str6 = this.f243608q;
            if (str6 != null && zArr[12]) {
                aVar.j(12, str6);
            }
            String str7 = this.f243609r;
            if (str7 != null && zArr[13]) {
                aVar.j(13, str7);
            }
            aVar.g(14, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? gl5.a.h(1, this.f243598d) + 0 : 0;
            j70 j70Var2 = this.f243599e;
            if (j70Var2 != null && zArr[2]) {
                iH += gl5.a.i(2, j70Var2.computeSize());
            }
            String str8 = this.f243600f;
            if (str8 != null && zArr[4]) {
                iH += gl5.a.j(4, str8);
            }
            String str9 = this.f243601g;
            if (str9 != null && zArr[5]) {
                iH += gl5.a.j(5, str9);
            }
            if (zArr[6]) {
                iH += gl5.a.e(6, this.f243602h);
            }
            String str10 = this.f243603i;
            if (str10 != null && zArr[7]) {
                iH += gl5.a.j(7, str10);
            }
            String str11 = this.f243604m;
            if (str11 != null && zArr[8]) {
                iH += gl5.a.j(8, str11);
            }
            if (zArr[9]) {
                iH += gl5.a.e(9, this.f243605n);
            }
            int iG = iH + gl5.a.g(10, 8, linkedList2);
            String str12 = this.f243607p;
            if (str12 != null && zArr[11]) {
                iG += gl5.a.j(11, str12);
            }
            String str13 = this.f243608q;
            if (str13 != null && zArr[12]) {
                iG += gl5.a.j(12, str13);
            }
            String str14 = this.f243609r;
            if (str14 != null && zArr[13]) {
                iG += gl5.a.j(13, str14);
            }
            return iG + gl5.a.g(14, 8, linkedList);
        }
        if (i16 == 2) {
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
                this.f243598d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    j70 j70Var3 = new j70();
                    if (bArr != null && bArr.length > 0) {
                        j70Var3.parseFrom(bArr);
                    }
                    this.f243599e = j70Var3;
                }
                zArr[2] = true;
                return 0;
            case 3:
            default:
                return -1;
            case 4:
                this.f243600f = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f243601g = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f243602h = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f243603i = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f243604m = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f243605n = aVar3.g(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    k70 k70Var = new k70();
                    if (bArr2 != null && bArr2.length > 0) {
                        k70Var.parseFrom(bArr2);
                    }
                    linkedList2.add(k70Var);
                }
                zArr[10] = true;
                return 0;
            case 11:
                this.f243607p = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f243608q = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f243609r = aVar3.k(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    k70 k70Var2 = new k70();
                    if (bArr3 != null && bArr3.length > 0) {
                        k70Var2.parseFrom(bArr3);
                    }
                    linkedList.add(k70Var2);
                }
                zArr[14] = true;
                return 0;
        }
    }
}
