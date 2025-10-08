package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class t44 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f410466d;

    /* renamed from: e, reason: collision with root package name */
    public String f410467e;

    /* renamed from: f, reason: collision with root package name */
    public int f410468f;

    /* renamed from: g, reason: collision with root package name */
    public String f410469g;

    /* renamed from: h, reason: collision with root package name */
    public String f410470h;

    /* renamed from: i, reason: collision with root package name */
    public String f410471i;

    /* renamed from: m, reason: collision with root package name */
    public String f410472m;

    /* renamed from: n, reason: collision with root package name */
    public String f410473n;

    /* renamed from: o, reason: collision with root package name */
    public int f410474o;

    /* renamed from: p, reason: collision with root package name */
    public int f410475p;

    /* renamed from: q, reason: collision with root package name */
    public xn3 f410476q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t44)) {
            return false;
        }
        t44 t44Var = (t44) fVar;
        return oy0.f.a(this.f410466d, t44Var.f410466d) && oy0.f.a(this.f410467e, t44Var.f410467e) && oy0.f.a(Integer.valueOf(this.f410468f), Integer.valueOf(t44Var.f410468f)) && oy0.f.a(this.f410469g, t44Var.f410469g) && oy0.f.a(this.f410470h, t44Var.f410470h) && oy0.f.a(this.f410471i, t44Var.f410471i) && oy0.f.a(this.f410472m, t44Var.f410472m) && oy0.f.a(this.f410473n, t44Var.f410473n) && oy0.f.a(Integer.valueOf(this.f410474o), Integer.valueOf(t44Var.f410474o)) && oy0.f.a(Integer.valueOf(this.f410475p), Integer.valueOf(t44Var.f410475p)) && oy0.f.a(this.f410476q, t44Var.f410476q);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410466d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f410467e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f410468f);
            String str3 = this.f410469g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f410470h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f410471i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f410472m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            String str7 = this.f410473n;
            if (str7 != null) {
                aVar.j(8, str7);
            }
            aVar.e(9, this.f410474o);
            aVar.e(10, this.f410475p);
            xn3 xn3Var = this.f410476q;
            if (xn3Var != null) {
                aVar.i(11, xn3Var.computeSize());
                this.f410476q.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f410466d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f410467e;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            int iE = iJ + gl5.a.e(3, this.f410468f);
            String str10 = this.f410469g;
            if (str10 != null) {
                iE += gl5.a.j(4, str10);
            }
            String str11 = this.f410470h;
            if (str11 != null) {
                iE += gl5.a.j(5, str11);
            }
            String str12 = this.f410471i;
            if (str12 != null) {
                iE += gl5.a.j(6, str12);
            }
            String str13 = this.f410472m;
            if (str13 != null) {
                iE += gl5.a.j(7, str13);
            }
            String str14 = this.f410473n;
            if (str14 != null) {
                iE += gl5.a.j(8, str14);
            }
            int iE2 = iE + gl5.a.e(9, this.f410474o) + gl5.a.e(10, this.f410475p);
            xn3 xn3Var2 = this.f410476q;
            return xn3Var2 != null ? iE2 + gl5.a.i(11, xn3Var2.computeSize()) : iE2;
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
        t44 t44Var = (t44) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                t44Var.f410466d = aVar3.k(iIntValue);
                return 0;
            case 2:
                t44Var.f410467e = aVar3.k(iIntValue);
                return 0;
            case 3:
                t44Var.f410468f = aVar3.g(iIntValue);
                return 0;
            case 4:
                t44Var.f410469g = aVar3.k(iIntValue);
                return 0;
            case 5:
                t44Var.f410470h = aVar3.k(iIntValue);
                return 0;
            case 6:
                t44Var.f410471i = aVar3.k(iIntValue);
                return 0;
            case 7:
                t44Var.f410472m = aVar3.k(iIntValue);
                return 0;
            case 8:
                t44Var.f410473n = aVar3.k(iIntValue);
                return 0;
            case 9:
                t44Var.f410474o = aVar3.g(iIntValue);
                return 0;
            case 10:
                t44Var.f410475p = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    xn3 xn3Var3 = new xn3();
                    if (bArr != null && bArr.length > 0) {
                        xn3Var3.parseFrom(bArr);
                    }
                    t44Var.f410476q = xn3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
