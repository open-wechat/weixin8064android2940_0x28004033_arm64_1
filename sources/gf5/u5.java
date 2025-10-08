package gf5;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class u5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244891d;

    /* renamed from: e, reason: collision with root package name */
    public String f244892e;

    /* renamed from: f, reason: collision with root package name */
    public String f244893f;

    /* renamed from: g, reason: collision with root package name */
    public int f244894g;

    /* renamed from: h, reason: collision with root package name */
    public String f244895h;

    /* renamed from: i, reason: collision with root package name */
    public int f244896i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f244897m;

    /* renamed from: n, reason: collision with root package name */
    public int f244898n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f244899o;

    /* renamed from: p, reason: collision with root package name */
    public String f244900p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f244901q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f244902r;

    /* renamed from: s, reason: collision with root package name */
    public t5 f244903s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean[] f244904t = new boolean[14];

    static {
        new u5();
    }

    public String b() {
        return this.f244904t[2] ? this.f244892e : "";
    }

    public String c() {
        return this.f244904t[5] ? this.f244895h : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u5)) {
            return false;
        }
        u5 u5Var = (u5) fVar;
        return oy0.f.a(this.f244891d, u5Var.f244891d) && oy0.f.a(this.f244892e, u5Var.f244892e) && oy0.f.a(this.f244893f, u5Var.f244893f) && oy0.f.a(Integer.valueOf(this.f244894g), Integer.valueOf(u5Var.f244894g)) && oy0.f.a(this.f244895h, u5Var.f244895h) && oy0.f.a(Integer.valueOf(this.f244896i), Integer.valueOf(u5Var.f244896i)) && oy0.f.a(Boolean.valueOf(this.f244897m), Boolean.valueOf(u5Var.f244897m)) && oy0.f.a(Integer.valueOf(this.f244898n), Integer.valueOf(u5Var.f244898n)) && oy0.f.a(Boolean.valueOf(this.f244899o), Boolean.valueOf(u5Var.f244899o)) && oy0.f.a(this.f244900p, u5Var.f244900p) && oy0.f.a(Boolean.valueOf(this.f244901q), Boolean.valueOf(u5Var.f244901q)) && oy0.f.a(Boolean.valueOf(this.f244902r), Boolean.valueOf(u5Var.f244902r)) && oy0.f.a(this.f244903s, u5Var.f244903s);
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public u5 parseFrom(byte[] bArr) {
        return (u5) super.parseFrom(bArr);
    }

    public u5 e(int i16) {
        this.f244894g = i16;
        this.f244904t[4] = true;
        return this;
    }

    public u5 f(String str) {
        this.f244895h = str;
        this.f244904t[5] = true;
        return this;
    }

    public String getAppid() {
        return this.f244904t[1] ? this.f244891d : "";
    }

    public String getPath() {
        return this.f244904t[3] ? this.f244893f : "";
    }

    public int getScene() {
        return this.f244894g;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new u5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244904t;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244891d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f244892e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f244893f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            if (zArr[4]) {
                aVar.e(4, this.f244894g);
            }
            String str4 = this.f244895h;
            if (str4 != null && zArr[5]) {
                aVar.j(5, str4);
            }
            if (zArr[6]) {
                aVar.e(6, this.f244896i);
            }
            if (zArr[7]) {
                aVar.a(7, this.f244897m);
            }
            if (zArr[8]) {
                aVar.e(8, this.f244898n);
            }
            if (zArr[9]) {
                aVar.a(9, this.f244899o);
            }
            String str5 = this.f244900p;
            if (str5 != null && zArr[10]) {
                aVar.j(10, str5);
            }
            if (zArr[11]) {
                aVar.a(11, this.f244901q);
            }
            if (zArr[12]) {
                aVar.a(12, this.f244902r);
            }
            t5 t5Var = this.f244903s;
            if (t5Var == null || !zArr[13]) {
                return 0;
            }
            aVar.i(13, t5Var.computeSize());
            this.f244903s.writeFields(aVar);
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f244891d;
            int iJ = (str6 == null || !zArr[1]) ? 0 : 0 + gl5.a.j(1, str6);
            String str7 = this.f244892e;
            if (str7 != null && zArr[2]) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f244893f;
            if (str8 != null && zArr[3]) {
                iJ += gl5.a.j(3, str8);
            }
            if (zArr[4]) {
                iJ += gl5.a.e(4, this.f244894g);
            }
            String str9 = this.f244895h;
            if (str9 != null && zArr[5]) {
                iJ += gl5.a.j(5, str9);
            }
            if (zArr[6]) {
                iJ += gl5.a.e(6, this.f244896i);
            }
            if (zArr[7]) {
                iJ += gl5.a.a(7, this.f244897m);
            }
            if (zArr[8]) {
                iJ += gl5.a.e(8, this.f244898n);
            }
            if (zArr[9]) {
                iJ += gl5.a.a(9, this.f244899o);
            }
            String str10 = this.f244900p;
            if (str10 != null && zArr[10]) {
                iJ += gl5.a.j(10, str10);
            }
            if (zArr[11]) {
                iJ += gl5.a.a(11, this.f244901q);
            }
            if (zArr[12]) {
                iJ += gl5.a.a(12, this.f244902r);
            }
            t5 t5Var2 = this.f244903s;
            return (t5Var2 == null || !zArr[13]) ? iJ : iJ + gl5.a.i(13, t5Var2.computeSize());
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f244891d = aVar3.k(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f244892e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f244893f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f244894g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f244895h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f244896i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f244897m = aVar3.c(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f244898n = aVar3.g(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f244899o = aVar3.c(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f244900p = aVar3.k(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f244901q = aVar3.c(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f244902r = aVar3.c(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    t5 t5Var3 = new t5();
                    if (bArr != null && bArr.length > 0) {
                        t5Var3.parseFrom(bArr);
                    }
                    this.f244903s = t5Var3;
                }
                zArr[13] = true;
                return 0;
            default:
                return -1;
        }
    }
}
