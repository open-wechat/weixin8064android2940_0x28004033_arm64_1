package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class x44 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f413997d;

    /* renamed from: e, reason: collision with root package name */
    public int f413998e;

    /* renamed from: f, reason: collision with root package name */
    public String f413999f;

    /* renamed from: g, reason: collision with root package name */
    public String f414000g;

    /* renamed from: h, reason: collision with root package name */
    public String f414001h;

    /* renamed from: i, reason: collision with root package name */
    public String f414002i;

    /* renamed from: m, reason: collision with root package name */
    public String f414003m;

    /* renamed from: n, reason: collision with root package name */
    public int f414004n;

    /* renamed from: o, reason: collision with root package name */
    public int f414005o;

    /* renamed from: p, reason: collision with root package name */
    public xn3 f414006p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x44)) {
            return false;
        }
        x44 x44Var = (x44) fVar;
        return oy0.f.a(this.f413997d, x44Var.f413997d) && oy0.f.a(Integer.valueOf(this.f413998e), Integer.valueOf(x44Var.f413998e)) && oy0.f.a(this.f413999f, x44Var.f413999f) && oy0.f.a(this.f414000g, x44Var.f414000g) && oy0.f.a(this.f414001h, x44Var.f414001h) && oy0.f.a(this.f414002i, x44Var.f414002i) && oy0.f.a(this.f414003m, x44Var.f414003m) && oy0.f.a(Integer.valueOf(this.f414004n), Integer.valueOf(x44Var.f414004n)) && oy0.f.a(Integer.valueOf(this.f414005o), Integer.valueOf(x44Var.f414005o)) && oy0.f.a(this.f414006p, x44Var.f414006p);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f413997d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f413998e);
            String str2 = this.f413999f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f414000g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f414001h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f414002i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f414003m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            aVar.e(8, this.f414004n);
            aVar.e(9, this.f414005o);
            xn3 xn3Var = this.f414006p;
            if (xn3Var != null) {
                aVar.i(10, xn3Var.computeSize());
                this.f414006p.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f413997d;
            int iJ = (str7 != null ? 0 + gl5.a.j(1, str7) : 0) + gl5.a.e(2, this.f413998e);
            String str8 = this.f413999f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f414000g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f414001h;
            if (str10 != null) {
                iJ += gl5.a.j(5, str10);
            }
            String str11 = this.f414002i;
            if (str11 != null) {
                iJ += gl5.a.j(6, str11);
            }
            String str12 = this.f414003m;
            if (str12 != null) {
                iJ += gl5.a.j(7, str12);
            }
            int iE = iJ + gl5.a.e(8, this.f414004n) + gl5.a.e(9, this.f414005o);
            xn3 xn3Var2 = this.f414006p;
            return xn3Var2 != null ? iE + gl5.a.i(10, xn3Var2.computeSize()) : iE;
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
        x44 x44Var = (x44) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                x44Var.f413997d = aVar3.k(iIntValue);
                return 0;
            case 2:
                x44Var.f413998e = aVar3.g(iIntValue);
                return 0;
            case 3:
                x44Var.f413999f = aVar3.k(iIntValue);
                return 0;
            case 4:
                x44Var.f414000g = aVar3.k(iIntValue);
                return 0;
            case 5:
                x44Var.f414001h = aVar3.k(iIntValue);
                return 0;
            case 6:
                x44Var.f414002i = aVar3.k(iIntValue);
                return 0;
            case 7:
                x44Var.f414003m = aVar3.k(iIntValue);
                return 0;
            case 8:
                x44Var.f414004n = aVar3.g(iIntValue);
                return 0;
            case 9:
                x44Var.f414005o = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    xn3 xn3Var3 = new xn3();
                    if (bArr != null && bArr.length > 0) {
                        xn3Var3.parseFrom(bArr);
                    }
                    x44Var.f414006p = xn3Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
