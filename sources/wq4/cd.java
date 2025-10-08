package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class cd extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f396326d;

    /* renamed from: e, reason: collision with root package name */
    public int f396327e;

    /* renamed from: f, reason: collision with root package name */
    public String f396328f;

    /* renamed from: g, reason: collision with root package name */
    public String f396329g;

    /* renamed from: h, reason: collision with root package name */
    public cg5 f396330h;

    /* renamed from: i, reason: collision with root package name */
    public String f396331i;

    /* renamed from: m, reason: collision with root package name */
    public String f396332m;

    /* renamed from: n, reason: collision with root package name */
    public String f396333n;

    /* renamed from: o, reason: collision with root package name */
    public int f396334o;

    /* renamed from: p, reason: collision with root package name */
    public int f396335p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cd)) {
            return false;
        }
        cd cdVar = (cd) fVar;
        return oy0.f.a(this.f396326d, cdVar.f396326d) && oy0.f.a(Integer.valueOf(this.f396327e), Integer.valueOf(cdVar.f396327e)) && oy0.f.a(this.f396328f, cdVar.f396328f) && oy0.f.a(this.f396329g, cdVar.f396329g) && oy0.f.a(this.f396330h, cdVar.f396330h) && oy0.f.a(this.f396331i, cdVar.f396331i) && oy0.f.a(this.f396332m, cdVar.f396332m) && oy0.f.a(this.f396333n, cdVar.f396333n) && oy0.f.a(Integer.valueOf(this.f396334o), Integer.valueOf(cdVar.f396334o)) && oy0.f.a(Integer.valueOf(this.f396335p), Integer.valueOf(cdVar.f396335p));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396326d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f396327e);
            String str2 = this.f396328f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f396329g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            cg5 cg5Var = this.f396330h;
            if (cg5Var != null) {
                aVar.i(5, cg5Var.computeSize());
                this.f396330h.writeFields(aVar);
            }
            String str4 = this.f396331i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f396332m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f396333n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            aVar.e(9, this.f396334o);
            aVar.e(10, this.f396335p);
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f396326d;
            int iJ = (str7 != null ? 0 + gl5.a.j(1, str7) : 0) + gl5.a.e(2, this.f396327e);
            String str8 = this.f396328f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f396329g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            cg5 cg5Var2 = this.f396330h;
            if (cg5Var2 != null) {
                iJ += gl5.a.i(5, cg5Var2.computeSize());
            }
            String str10 = this.f396331i;
            if (str10 != null) {
                iJ += gl5.a.j(6, str10);
            }
            String str11 = this.f396332m;
            if (str11 != null) {
                iJ += gl5.a.j(7, str11);
            }
            String str12 = this.f396333n;
            if (str12 != null) {
                iJ += gl5.a.j(8, str12);
            }
            return iJ + gl5.a.e(9, this.f396334o) + gl5.a.e(10, this.f396335p);
        }
        if (i16 == 2) {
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
        cd cdVar = (cd) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                cdVar.f396326d = aVar3.k(iIntValue);
                return 0;
            case 2:
                cdVar.f396327e = aVar3.g(iIntValue);
                return 0;
            case 3:
                cdVar.f396328f = aVar3.k(iIntValue);
                return 0;
            case 4:
                cdVar.f396329g = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    cg5 cg5Var3 = new cg5();
                    if (bArr != null && bArr.length > 0) {
                        cg5Var3.parseFrom(bArr);
                    }
                    cdVar.f396330h = cg5Var3;
                }
                return 0;
            case 6:
                cdVar.f396331i = aVar3.k(iIntValue);
                return 0;
            case 7:
                cdVar.f396332m = aVar3.k(iIntValue);
                return 0;
            case 8:
                cdVar.f396333n = aVar3.k(iIntValue);
                return 0;
            case 9:
                cdVar.f396334o = aVar3.g(iIntValue);
                return 0;
            case 10:
                cdVar.f396335p = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
