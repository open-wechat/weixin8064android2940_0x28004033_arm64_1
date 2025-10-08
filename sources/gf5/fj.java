package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class fj extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f240005d;

    /* renamed from: e, reason: collision with root package name */
    public String f240006e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f240007f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f240008g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f240009h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f240010i;

    /* renamed from: n, reason: collision with root package name */
    public int f240012n;

    /* renamed from: o, reason: collision with root package name */
    public long f240013o;

    /* renamed from: p, reason: collision with root package name */
    public String f240014p;

    /* renamed from: q, reason: collision with root package name */
    public String f240015q;

    /* renamed from: r, reason: collision with root package name */
    public String f240016r;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f240011m = new LinkedList();

    /* renamed from: s, reason: collision with root package name */
    public final LinkedList f240017s = new LinkedList();

    /* renamed from: t, reason: collision with root package name */
    public final boolean[] f240018t = new boolean[14];

    static {
        new fj();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public fj parseFrom(byte[] bArr) {
        return (fj) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fj)) {
            return false;
        }
        fj fjVar = (fj) fVar;
        return oy0.f.a(Integer.valueOf(this.f240005d), Integer.valueOf(fjVar.f240005d)) && oy0.f.a(this.f240006e, fjVar.f240006e) && oy0.f.a(Boolean.valueOf(this.f240007f), Boolean.valueOf(fjVar.f240007f)) && oy0.f.a(Boolean.valueOf(this.f240008g), Boolean.valueOf(fjVar.f240008g)) && oy0.f.a(Boolean.valueOf(this.f240009h), Boolean.valueOf(fjVar.f240009h)) && oy0.f.a(Boolean.valueOf(this.f240010i), Boolean.valueOf(fjVar.f240010i)) && oy0.f.a(this.f240011m, fjVar.f240011m) && oy0.f.a(Integer.valueOf(this.f240012n), Integer.valueOf(fjVar.f240012n)) && oy0.f.a(Long.valueOf(this.f240013o), Long.valueOf(fjVar.f240013o)) && oy0.f.a(this.f240014p, fjVar.f240014p) && oy0.f.a(this.f240015q, fjVar.f240015q) && oy0.f.a(this.f240016r, fjVar.f240016r) && oy0.f.a(this.f240017s, fjVar.f240017s);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new fj();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f240017s;
        LinkedList linkedList2 = this.f240011m;
        boolean[] zArr = this.f240018t;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f240005d);
            }
            String str = this.f240006e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.a(3, this.f240007f);
            }
            if (zArr[4]) {
                aVar.a(4, this.f240008g);
            }
            if (zArr[5]) {
                aVar.a(5, this.f240009h);
            }
            if (zArr[6]) {
                aVar.a(6, this.f240010i);
            }
            aVar.g(7, 8, linkedList2);
            if (zArr[8]) {
                aVar.e(8, this.f240012n);
            }
            if (zArr[9]) {
                aVar.h(9, this.f240013o);
            }
            String str2 = this.f240014p;
            if (str2 != null && zArr[10]) {
                aVar.j(10, str2);
            }
            String str3 = this.f240015q;
            if (str3 != null && zArr[11]) {
                aVar.j(11, str3);
            }
            String str4 = this.f240016r;
            if (str4 != null && zArr[12]) {
                aVar.j(12, str4);
            }
            aVar.g(13, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? gl5.a.e(1, this.f240005d) + 0 : 0;
            String str5 = this.f240006e;
            if (str5 != null && zArr[2]) {
                iE += gl5.a.j(2, str5);
            }
            if (zArr[3]) {
                iE += gl5.a.a(3, this.f240007f);
            }
            if (zArr[4]) {
                iE += gl5.a.a(4, this.f240008g);
            }
            if (zArr[5]) {
                iE += gl5.a.a(5, this.f240009h);
            }
            if (zArr[6]) {
                iE += gl5.a.a(6, this.f240010i);
            }
            int iG = iE + gl5.a.g(7, 8, linkedList2);
            if (zArr[8]) {
                iG += gl5.a.e(8, this.f240012n);
            }
            if (zArr[9]) {
                iG += gl5.a.h(9, this.f240013o);
            }
            String str6 = this.f240014p;
            if (str6 != null && zArr[10]) {
                iG += gl5.a.j(10, str6);
            }
            String str7 = this.f240015q;
            if (str7 != null && zArr[11]) {
                iG += gl5.a.j(11, str7);
            }
            String str8 = this.f240016r;
            if (str8 != null && zArr[12]) {
                iG += gl5.a.j(12, str8);
            }
            return iG + gl5.a.g(13, 1, linkedList);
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
                this.f240005d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240006e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f240007f = aVar3.c(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240008g = aVar3.c(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240009h = aVar3.c(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240010i = aVar3.c(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    fj fjVar = new fj();
                    if (bArr != null && bArr.length > 0) {
                        fjVar.parseFrom(bArr);
                    }
                    linkedList2.add(fjVar);
                }
                zArr[7] = true;
                return 0;
            case 8:
                this.f240012n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f240013o = aVar3.i(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f240014p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f240015q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f240016r = aVar3.k(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                linkedList.add(aVar3.k(iIntValue));
                zArr[13] = true;
                return 0;
            default:
                return -1;
        }
    }
}
