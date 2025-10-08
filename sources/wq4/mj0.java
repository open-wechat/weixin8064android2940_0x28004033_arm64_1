package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class mj0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f404925d;

    /* renamed from: e, reason: collision with root package name */
    public String f404926e;

    /* renamed from: f, reason: collision with root package name */
    public long f404927f;

    /* renamed from: h, reason: collision with root package name */
    public int f404929h;

    /* renamed from: i, reason: collision with root package name */
    public String f404930i;

    /* renamed from: m, reason: collision with root package name */
    public String f404931m;

    /* renamed from: n, reason: collision with root package name */
    public String f404932n;

    /* renamed from: p, reason: collision with root package name */
    public int f404934p;

    /* renamed from: q, reason: collision with root package name */
    public String f404935q;

    /* renamed from: r, reason: collision with root package name */
    public String f404936r;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f404928g = new LinkedList();

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f404933o = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mj0)) {
            return false;
        }
        mj0 mj0Var = (mj0) fVar;
        return oy0.f.a(this.f404925d, mj0Var.f404925d) && oy0.f.a(this.f404926e, mj0Var.f404926e) && oy0.f.a(Long.valueOf(this.f404927f), Long.valueOf(mj0Var.f404927f)) && oy0.f.a(this.f404928g, mj0Var.f404928g) && oy0.f.a(Integer.valueOf(this.f404929h), Integer.valueOf(mj0Var.f404929h)) && oy0.f.a(this.f404930i, mj0Var.f404930i) && oy0.f.a(this.f404931m, mj0Var.f404931m) && oy0.f.a(this.f404932n, mj0Var.f404932n) && oy0.f.a(this.f404933o, mj0Var.f404933o) && oy0.f.a(Integer.valueOf(this.f404934p), Integer.valueOf(mj0Var.f404934p)) && oy0.f.a(this.f404935q, mj0Var.f404935q) && oy0.f.a(this.f404936r, mj0Var.f404936r);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f404933o;
        LinkedList linkedList2 = this.f404928g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f404925d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f404926e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.h(3, this.f404927f);
            aVar.g(4, 8, linkedList2);
            aVar.e(5, this.f404929h);
            String str3 = this.f404930i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f404931m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f404932n;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            aVar.g(9, 1, linkedList);
            aVar.e(10, this.f404934p);
            String str6 = this.f404935q;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            String str7 = this.f404936r;
            if (str7 != null) {
                aVar.j(12, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f404925d;
            int iJ = str8 != null ? gl5.a.j(1, str8) + 0 : 0;
            String str9 = this.f404926e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            int iH = iJ + gl5.a.h(3, this.f404927f) + gl5.a.g(4, 8, linkedList2) + gl5.a.e(5, this.f404929h);
            String str10 = this.f404930i;
            if (str10 != null) {
                iH += gl5.a.j(6, str10);
            }
            String str11 = this.f404931m;
            if (str11 != null) {
                iH += gl5.a.j(7, str11);
            }
            String str12 = this.f404932n;
            if (str12 != null) {
                iH += gl5.a.j(8, str12);
            }
            int iG = iH + gl5.a.g(9, 1, linkedList) + gl5.a.e(10, this.f404934p);
            String str13 = this.f404935q;
            if (str13 != null) {
                iG += gl5.a.j(11, str13);
            }
            String str14 = this.f404936r;
            return str14 != null ? iG + gl5.a.j(12, str14) : iG;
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
        mj0 mj0Var = (mj0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                mj0Var.f404925d = aVar3.k(iIntValue);
                return 0;
            case 2:
                mj0Var.f404926e = aVar3.k(iIntValue);
                return 0;
            case 3:
                mj0Var.f404927f = aVar3.i(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    jk jkVar = new jk();
                    if (bArr2 != null && bArr2.length > 0) {
                        jkVar.parseFrom(bArr2);
                    }
                    mj0Var.f404928g.add(jkVar);
                }
                return 0;
            case 5:
                mj0Var.f404929h = aVar3.g(iIntValue);
                return 0;
            case 6:
                mj0Var.f404930i = aVar3.k(iIntValue);
                return 0;
            case 7:
                mj0Var.f404931m = aVar3.k(iIntValue);
                return 0;
            case 8:
                mj0Var.f404932n = aVar3.k(iIntValue);
                return 0;
            case 9:
                mj0Var.f404933o.add(aVar3.k(iIntValue));
                return 0;
            case 10:
                mj0Var.f404934p = aVar3.g(iIntValue);
                return 0;
            case 11:
                mj0Var.f404935q = aVar3.k(iIntValue);
                return 0;
            case 12:
                mj0Var.f404936r = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
