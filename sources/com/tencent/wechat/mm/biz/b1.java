package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes12.dex */
public class b1 extends com.tencent.mm.protobuf.f {

    /* renamed from: v, reason: collision with root package name */
    public static final b1 f203058v = new b1();

    /* renamed from: d, reason: collision with root package name */
    public long f203059d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f203060e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f203061f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f203062g = "";

    /* renamed from: h, reason: collision with root package name */
    public boolean f203063h = false;

    /* renamed from: i, reason: collision with root package name */
    public int f203064i = 0;

    /* renamed from: m, reason: collision with root package name */
    public String f203065m = "";

    /* renamed from: n, reason: collision with root package name */
    public int f203066n = 0;

    /* renamed from: o, reason: collision with root package name */
    public String f203067o = "";

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f203068p = new LinkedList();

    /* renamed from: q, reason: collision with root package name */
    public final LinkedList f203069q = new LinkedList();

    /* renamed from: r, reason: collision with root package name */
    public a1 f203070r = a1.f203024e;

    /* renamed from: s, reason: collision with root package name */
    public int f203071s = 0;

    /* renamed from: t, reason: collision with root package name */
    public int f203072t = 0;

    /* renamed from: u, reason: collision with root package name */
    public int f203073u = 0;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) fVar;
        return oy0.f.a(Long.valueOf(this.f203059d), Long.valueOf(b1Var.f203059d)) && oy0.f.a(Integer.valueOf(this.f203060e), Integer.valueOf(b1Var.f203060e)) && oy0.f.a(this.f203061f, b1Var.f203061f) && oy0.f.a(this.f203062g, b1Var.f203062g) && oy0.f.a(Boolean.valueOf(this.f203063h), Boolean.valueOf(b1Var.f203063h)) && oy0.f.a(Integer.valueOf(this.f203064i), Integer.valueOf(b1Var.f203064i)) && oy0.f.a(this.f203065m, b1Var.f203065m) && oy0.f.a(Integer.valueOf(this.f203066n), Integer.valueOf(b1Var.f203066n)) && oy0.f.a(this.f203067o, b1Var.f203067o) && oy0.f.a(this.f203068p, b1Var.f203068p) && oy0.f.a(this.f203069q, b1Var.f203069q) && oy0.f.a(this.f203070r, b1Var.f203070r) && oy0.f.a(Integer.valueOf(this.f203071s), Integer.valueOf(b1Var.f203071s)) && oy0.f.a(Integer.valueOf(this.f203072t), Integer.valueOf(b1Var.f203072t)) && oy0.f.a(Integer.valueOf(this.f203073u), Integer.valueOf(b1Var.f203073u));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new b1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f203069q;
        LinkedList linkedList2 = this.f203068p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f203059d);
            aVar.e(2, this.f203060e);
            String str = this.f203061f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f203062g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.a(5, this.f203063h);
            aVar.e(6, this.f203064i);
            String str3 = this.f203065m;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            aVar.e(8, this.f203066n);
            String str4 = this.f203067o;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            aVar.g(10, 8, linkedList2);
            aVar.g(11, 8, linkedList);
            a1 a1Var = this.f203070r;
            if (a1Var != null) {
                aVar.i(12, a1Var.computeSize());
                this.f203070r.writeFields(aVar);
            }
            aVar.e(13, this.f203071s);
            aVar.e(14, this.f203072t);
            aVar.e(15, this.f203073u);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f203059d) + 0 + gl5.a.e(2, this.f203060e);
            String str5 = this.f203061f;
            if (str5 != null) {
                iH += gl5.a.j(3, str5);
            }
            String str6 = this.f203062g;
            if (str6 != null) {
                iH += gl5.a.j(4, str6);
            }
            int iA = iH + gl5.a.a(5, this.f203063h) + gl5.a.e(6, this.f203064i);
            String str7 = this.f203065m;
            if (str7 != null) {
                iA += gl5.a.j(7, str7);
            }
            int iE = iA + gl5.a.e(8, this.f203066n);
            String str8 = this.f203067o;
            if (str8 != null) {
                iE += gl5.a.j(9, str8);
            }
            int iG = iE + gl5.a.g(10, 8, linkedList2) + gl5.a.g(11, 8, linkedList);
            a1 a1Var2 = this.f203070r;
            if (a1Var2 != null) {
                iG += gl5.a.i(12, a1Var2.computeSize());
            }
            return iG + gl5.a.e(13, this.f203071s) + gl5.a.e(14, this.f203072t) + gl5.a.e(15, this.f203073u);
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
                this.f203059d = aVar3.i(iIntValue);
                return 0;
            case 2:
                this.f203060e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f203061f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f203062g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f203063h = aVar3.c(iIntValue);
                return 0;
            case 6:
                this.f203064i = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f203065m = aVar3.k(iIntValue);
                return 0;
            case 8:
                this.f203066n = aVar3.g(iIntValue);
                return 0;
            case 9:
                this.f203067o = aVar3.k(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    c1 c1Var = new c1();
                    if (bArr != null && bArr.length > 0) {
                        c1Var.parseFrom(bArr);
                    }
                    linkedList2.add(c1Var);
                }
                return 0;
            case 11:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    c1 c1Var2 = new c1();
                    if (bArr2 != null && bArr2.length > 0) {
                        c1Var2.parseFrom(bArr2);
                    }
                    linkedList.add(c1Var2);
                }
                return 0;
            case 12:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    a1 a1Var3 = new a1();
                    if (bArr3 != null && bArr3.length > 0) {
                        a1Var3.parseFrom(bArr3);
                    }
                    this.f203070r = a1Var3;
                }
                return 0;
            case 13:
                this.f203071s = aVar3.g(iIntValue);
                return 0;
            case 14:
                this.f203072t = aVar3.g(iIntValue);
                return 0;
            case 15:
                this.f203073u = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (b1) super.parseFrom(bArr);
    }
}
