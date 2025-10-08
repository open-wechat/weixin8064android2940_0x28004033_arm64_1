package com.tencent.wechat.aff.affroam;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class b extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f202389d;

    /* renamed from: e, reason: collision with root package name */
    public String f202390e;

    /* renamed from: f, reason: collision with root package name */
    public String f202391f;

    /* renamed from: g, reason: collision with root package name */
    public String f202392g;

    /* renamed from: h, reason: collision with root package name */
    public long f202393h;

    /* renamed from: i, reason: collision with root package name */
    public String f202394i;

    /* renamed from: m, reason: collision with root package name */
    public long f202395m;

    /* renamed from: n, reason: collision with root package name */
    public long f202396n;

    /* renamed from: q, reason: collision with root package name */
    public String f202399q;

    /* renamed from: r, reason: collision with root package name */
    public int f202400r;

    /* renamed from: s, reason: collision with root package name */
    public int f202401s;

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f202397o = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f202398p = new LinkedList();

    /* renamed from: t, reason: collision with root package name */
    public final boolean[] f202402t = new boolean[14];

    static {
        new b();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public b parseFrom(byte[] bArr) {
        return (b) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b)) {
            return false;
        }
        b bVar = (b) fVar;
        return oy0.f.a(Integer.valueOf(this.f202389d), Integer.valueOf(bVar.f202389d)) && oy0.f.a(this.f202390e, bVar.f202390e) && oy0.f.a(this.f202391f, bVar.f202391f) && oy0.f.a(this.f202392g, bVar.f202392g) && oy0.f.a(Long.valueOf(this.f202393h), Long.valueOf(bVar.f202393h)) && oy0.f.a(this.f202394i, bVar.f202394i) && oy0.f.a(Long.valueOf(this.f202395m), Long.valueOf(bVar.f202395m)) && oy0.f.a(Long.valueOf(this.f202396n), Long.valueOf(bVar.f202396n)) && oy0.f.a(this.f202397o, bVar.f202397o) && oy0.f.a(this.f202398p, bVar.f202398p) && oy0.f.a(this.f202399q, bVar.f202399q) && oy0.f.a(Integer.valueOf(this.f202400r), Integer.valueOf(bVar.f202400r)) && oy0.f.a(Integer.valueOf(this.f202401s), Integer.valueOf(bVar.f202401s));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new b();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f202398p;
        LinkedList linkedList2 = this.f202397o;
        boolean[] zArr = this.f202402t;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f202389d);
            }
            String str = this.f202390e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f202391f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f202392g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            if (zArr[5]) {
                aVar.h(5, this.f202393h);
            }
            String str4 = this.f202394i;
            if (str4 != null && zArr[6]) {
                aVar.j(6, str4);
            }
            if (zArr[7]) {
                aVar.h(7, this.f202395m);
            }
            if (zArr[8]) {
                aVar.h(8, this.f202396n);
            }
            aVar.g(9, 1, linkedList2);
            aVar.g(10, 2, linkedList);
            String str5 = this.f202399q;
            if (str5 != null && zArr[11]) {
                aVar.j(11, str5);
            }
            if (zArr[12]) {
                aVar.e(12, this.f202400r);
            }
            if (zArr[13]) {
                aVar.e(13, this.f202401s);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? gl5.a.e(1, this.f202389d) + 0 : 0;
            String str6 = this.f202390e;
            if (str6 != null && zArr[2]) {
                iE += gl5.a.j(2, str6);
            }
            String str7 = this.f202391f;
            if (str7 != null && zArr[3]) {
                iE += gl5.a.j(3, str7);
            }
            String str8 = this.f202392g;
            if (str8 != null && zArr[4]) {
                iE += gl5.a.j(4, str8);
            }
            if (zArr[5]) {
                iE += gl5.a.h(5, this.f202393h);
            }
            String str9 = this.f202394i;
            if (str9 != null && zArr[6]) {
                iE += gl5.a.j(6, str9);
            }
            if (zArr[7]) {
                iE += gl5.a.h(7, this.f202395m);
            }
            if (zArr[8]) {
                iE += gl5.a.h(8, this.f202396n);
            }
            int iG = iE + gl5.a.g(9, 1, linkedList2) + gl5.a.g(10, 2, linkedList);
            String str10 = this.f202399q;
            if (str10 != null && zArr[11]) {
                iG += gl5.a.j(11, str10);
            }
            if (zArr[12]) {
                iG += gl5.a.e(12, this.f202400r);
            }
            return zArr[13] ? iG + gl5.a.e(13, this.f202401s) : iG;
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
                this.f202389d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f202390e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f202391f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f202392g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f202393h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f202394i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f202395m = aVar3.i(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f202396n = aVar3.i(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                linkedList2.add(aVar3.k(iIntValue));
                zArr[9] = true;
                return 0;
            case 10:
                linkedList.add(Integer.valueOf(aVar3.g(iIntValue)));
                zArr[10] = true;
                return 0;
            case 11:
                this.f202399q = aVar3.k(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f202400r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f202401s = aVar3.g(iIntValue);
                zArr[13] = true;
                return 0;
            default:
                return -1;
        }
    }
}
