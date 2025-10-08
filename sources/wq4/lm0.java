package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class lm0 extends com.tencent.mm.protobuf.f {
    public String A;

    /* renamed from: d, reason: collision with root package name */
    public String f404218d;

    /* renamed from: f, reason: collision with root package name */
    public String f404220f;

    /* renamed from: h, reason: collision with root package name */
    public String f404222h;

    /* renamed from: m, reason: collision with root package name */
    public String f404224m;

    /* renamed from: o, reason: collision with root package name */
    public int f404226o;

    /* renamed from: q, reason: collision with root package name */
    public int f404228q;

    /* renamed from: s, reason: collision with root package name */
    public String f404230s;

    /* renamed from: u, reason: collision with root package name */
    public String f404232u;

    /* renamed from: w, reason: collision with root package name */
    public int f404234w;

    /* renamed from: e, reason: collision with root package name */
    public boolean f404219e = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f404221g = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f404223i = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f404225n = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f404227p = false;

    /* renamed from: r, reason: collision with root package name */
    public boolean f404229r = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f404231t = false;

    /* renamed from: v, reason: collision with root package name */
    public boolean f404233v = false;

    /* renamed from: x, reason: collision with root package name */
    public boolean f404235x = false;

    /* renamed from: y, reason: collision with root package name */
    public LinkedList f404236y = new LinkedList();

    /* renamed from: z, reason: collision with root package name */
    public boolean f404237z = false;
    public boolean B = false;

    public final String b() {
        return this.f404222h;
    }

    public final int c() {
        return this.f404228q;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lm0)) {
            return false;
        }
        lm0 lm0Var = (lm0) fVar;
        return oy0.f.a(this.f404218d, lm0Var.f404218d) && oy0.f.a(this.f404220f, lm0Var.f404220f) && oy0.f.a(this.f404222h, lm0Var.f404222h) && oy0.f.a(this.f404224m, lm0Var.f404224m) && oy0.f.a(Integer.valueOf(this.f404226o), Integer.valueOf(lm0Var.f404226o)) && oy0.f.a(Integer.valueOf(this.f404228q), Integer.valueOf(lm0Var.f404228q)) && oy0.f.a(this.f404230s, lm0Var.f404230s) && oy0.f.a(this.f404232u, lm0Var.f404232u) && oy0.f.a(Integer.valueOf(this.f404234w), Integer.valueOf(lm0Var.f404234w)) && oy0.f.a(this.f404236y, lm0Var.f404236y) && oy0.f.a(this.A, lm0Var.A);
    }

    public final String d() {
        return this.f404220f;
    }

    public final String e() {
        return this.A;
    }

    public final int f() {
        return this.f404234w;
    }

    public final int g() {
        return this.f404226o;
    }

    public final String getThumbUrl() {
        return this.f404224m;
    }

    public final String getTitle() {
        return this.f404218d;
    }

    public final lm0 i(String str) {
        this.f404222h = str;
        this.f404223i = true;
        return this;
    }

    public final lm0 j(String str) {
        this.f404220f = str;
        this.f404221g = true;
        return this;
    }

    public final lm0 k(String str) {
        this.A = str;
        this.B = true;
        return this;
    }

    public final lm0 m(int i16) {
        this.f404234w = i16;
        this.f404235x = true;
        return this;
    }

    public final lm0 o(int i16) {
        this.f404226o = i16;
        this.f404227p = true;
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f404218d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f404220f;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f404222h;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f404224m;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            if (this.f404227p) {
                aVar.e(5, this.f404226o);
            }
            if (this.f404229r) {
                aVar.e(6, this.f404228q);
            }
            String str5 = this.f404230s;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            String str6 = this.f404232u;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            if (this.f404235x) {
                aVar.e(9, this.f404234w);
            }
            aVar.g(10, 8, this.f404236y);
            String str7 = this.A;
            if (str7 != null) {
                aVar.j(11, str7);
            }
            return 0;
        }
        if (i16 == 1) {
            String str8 = this.f404218d;
            int iJ = str8 != null ? 0 + gl5.a.j(1, str8) : 0;
            String str9 = this.f404220f;
            if (str9 != null) {
                iJ += gl5.a.j(2, str9);
            }
            String str10 = this.f404222h;
            if (str10 != null) {
                iJ += gl5.a.j(3, str10);
            }
            String str11 = this.f404224m;
            if (str11 != null) {
                iJ += gl5.a.j(4, str11);
            }
            if (this.f404227p) {
                iJ += gl5.a.e(5, this.f404226o);
            }
            if (this.f404229r) {
                iJ += gl5.a.e(6, this.f404228q);
            }
            String str12 = this.f404230s;
            if (str12 != null) {
                iJ += gl5.a.j(7, str12);
            }
            String str13 = this.f404232u;
            if (str13 != null) {
                iJ += gl5.a.j(8, str13);
            }
            if (this.f404235x) {
                iJ += gl5.a.e(9, this.f404234w);
            }
            int iG = iJ + gl5.a.g(10, 8, this.f404236y);
            String str14 = this.A;
            return str14 != null ? iG + gl5.a.j(11, str14) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f404236y.clear();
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
        lm0 lm0Var = (lm0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                lm0Var.f404218d = aVar3.k(iIntValue);
                lm0Var.f404219e = true;
                return 0;
            case 2:
                lm0Var.f404220f = aVar3.k(iIntValue);
                lm0Var.f404221g = true;
                return 0;
            case 3:
                lm0Var.f404222h = aVar3.k(iIntValue);
                lm0Var.f404223i = true;
                return 0;
            case 4:
                lm0Var.f404224m = aVar3.k(iIntValue);
                lm0Var.f404225n = true;
                return 0;
            case 5:
                lm0Var.f404226o = aVar3.g(iIntValue);
                lm0Var.f404227p = true;
                return 0;
            case 6:
                lm0Var.f404228q = aVar3.g(iIntValue);
                lm0Var.f404229r = true;
                return 0;
            case 7:
                lm0Var.f404230s = aVar3.k(iIntValue);
                lm0Var.f404231t = true;
                return 0;
            case 8:
                lm0Var.f404232u = aVar3.k(iIntValue);
                lm0Var.f404233v = true;
                return 0;
            case 9:
                lm0Var.f404234w = aVar3.g(iIntValue);
                lm0Var.f404235x = true;
                return 0;
            case 10:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    gl0 gl0Var = new gl0();
                    if (bArr2 != null && bArr2.length > 0) {
                        gl0Var.parseFrom(bArr2);
                    }
                    lm0Var.f404236y.add(gl0Var);
                }
                lm0Var.f404237z = true;
                return 0;
            case 11:
                lm0Var.A = aVar3.k(iIntValue);
                lm0Var.B = true;
                return 0;
            default:
                return -1;
        }
    }

    public final lm0 p(String str) {
        this.f404224m = str;
        this.f404225n = true;
        return this;
    }

    public final lm0 r(String str) {
        this.f404218d = str;
        this.f404219e = true;
        return this;
    }

    public final lm0 s(String str) {
        this.f404232u = str;
        this.f404233v = true;
        return this;
    }
}
