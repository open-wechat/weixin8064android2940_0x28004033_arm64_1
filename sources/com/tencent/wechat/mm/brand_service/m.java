package com.tencent.wechat.mm.brand_service;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class m extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f203920d;

    /* renamed from: e, reason: collision with root package name */
    public String f203921e;

    /* renamed from: f, reason: collision with root package name */
    public String f203922f;

    /* renamed from: g, reason: collision with root package name */
    public String f203923g;

    /* renamed from: h, reason: collision with root package name */
    public String f203924h;

    /* renamed from: i, reason: collision with root package name */
    public int f203925i;

    /* renamed from: m, reason: collision with root package name */
    public String f203926m;

    /* renamed from: n, reason: collision with root package name */
    public String f203927n;

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f203928o = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f203929p = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public int f203930q;

    /* renamed from: r, reason: collision with root package name */
    public String f203931r;

    /* renamed from: s, reason: collision with root package name */
    public a1 f203932s;

    static {
        new m();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public m parseFrom(byte[] bArr) {
        return (m) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m)) {
            return false;
        }
        m mVar = (m) fVar;
        return oy0.f.a(this.f203920d, mVar.f203920d) && oy0.f.a(this.f203921e, mVar.f203921e) && oy0.f.a(this.f203922f, mVar.f203922f) && oy0.f.a(this.f203923g, mVar.f203923g) && oy0.f.a(this.f203924h, mVar.f203924h) && oy0.f.a(Integer.valueOf(this.f203925i), Integer.valueOf(mVar.f203925i)) && oy0.f.a(this.f203926m, mVar.f203926m) && oy0.f.a(this.f203927n, mVar.f203927n) && oy0.f.a(this.f203928o, mVar.f203928o) && oy0.f.a(this.f203929p, mVar.f203929p) && oy0.f.a(Integer.valueOf(this.f203930q), Integer.valueOf(mVar.f203930q)) && oy0.f.a(this.f203931r, mVar.f203931r) && oy0.f.a(this.f203932s, mVar.f203932s);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new m();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f203929p;
        LinkedList linkedList2 = this.f203928o;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f203920d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f203921e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f203922f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f203923g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f203924h;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.e(7, this.f203925i);
            String str6 = this.f203926m;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            String str7 = this.f203927n;
            if (str7 != null) {
                aVar.j(9, str7);
            }
            aVar.g(10, 8, linkedList2);
            aVar.g(11, 1, linkedList);
            aVar.e(12, this.f203930q);
            String str8 = this.f203931r;
            if (str8 != null) {
                aVar.j(13, str8);
            }
            a1 a1Var = this.f203932s;
            if (a1Var != null) {
                aVar.i(14, a1Var.computeSize());
                this.f203932s.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str9 = this.f203920d;
            int iJ = str9 != null ? gl5.a.j(1, str9) + 0 : 0;
            String str10 = this.f203921e;
            if (str10 != null) {
                iJ += gl5.a.j(2, str10);
            }
            String str11 = this.f203922f;
            if (str11 != null) {
                iJ += gl5.a.j(3, str11);
            }
            String str12 = this.f203923g;
            if (str12 != null) {
                iJ += gl5.a.j(4, str12);
            }
            String str13 = this.f203924h;
            if (str13 != null) {
                iJ += gl5.a.j(6, str13);
            }
            int iE = iJ + gl5.a.e(7, this.f203925i);
            String str14 = this.f203926m;
            if (str14 != null) {
                iE += gl5.a.j(8, str14);
            }
            String str15 = this.f203927n;
            if (str15 != null) {
                iE += gl5.a.j(9, str15);
            }
            int iG = iE + gl5.a.g(10, 8, linkedList2) + gl5.a.g(11, 1, linkedList) + gl5.a.e(12, this.f203930q);
            String str16 = this.f203931r;
            if (str16 != null) {
                iG += gl5.a.j(13, str16);
            }
            a1 a1Var2 = this.f203932s;
            return a1Var2 != null ? iG + gl5.a.i(14, a1Var2.computeSize()) : iG;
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
                this.f203920d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f203921e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f203922f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f203923g = aVar3.k(iIntValue);
                return 0;
            case 5:
            default:
                return -1;
            case 6:
                this.f203924h = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f203925i = aVar3.g(iIntValue);
                return 0;
            case 8:
                this.f203926m = aVar3.k(iIntValue);
                return 0;
            case 9:
                this.f203927n = aVar3.k(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    n nVar = new n();
                    if (bArr != null && bArr.length > 0) {
                        nVar.parseFrom(bArr);
                    }
                    linkedList2.add(nVar);
                }
                return 0;
            case 11:
                linkedList.add(aVar3.k(iIntValue));
                return 0;
            case 12:
                this.f203930q = aVar3.g(iIntValue);
                return 0;
            case 13:
                this.f203931r = aVar3.k(iIntValue);
                return 0;
            case 14:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    a1 a1Var3 = new a1();
                    if (bArr2 != null && bArr2.length > 0) {
                        a1Var3.parseFrom(bArr2);
                    }
                    this.f203932s = a1Var3;
                }
                return 0;
        }
    }
}
