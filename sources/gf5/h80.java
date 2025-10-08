package gf5;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class h80 extends com.tencent.mm.protobuf.f {

    /* renamed from: w, reason: collision with root package name */
    public static final h80 f240603w = new h80();

    /* renamed from: d, reason: collision with root package name */
    public int f240604d;

    /* renamed from: e, reason: collision with root package name */
    public String f240605e;

    /* renamed from: f, reason: collision with root package name */
    public String f240606f;

    /* renamed from: g, reason: collision with root package name */
    public long f240607g;

    /* renamed from: h, reason: collision with root package name */
    public String f240608h;

    /* renamed from: i, reason: collision with root package name */
    public String f240609i;

    /* renamed from: m, reason: collision with root package name */
    public String f240610m;

    /* renamed from: n, reason: collision with root package name */
    public String f240611n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f240612o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f240613p;

    /* renamed from: q, reason: collision with root package name */
    public long f240614q;

    /* renamed from: r, reason: collision with root package name */
    public int f240615r;

    /* renamed from: s, reason: collision with root package name */
    public String f240616s;

    /* renamed from: t, reason: collision with root package name */
    public String f240617t;

    /* renamed from: u, reason: collision with root package name */
    public i80 f240618u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean[] f240619v = new boolean[16];

    public String b() {
        return this.f240619v[2] ? this.f240605e : "";
    }

    public String c() {
        return this.f240619v[5] ? this.f240608h : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h80)) {
            return false;
        }
        h80 h80Var = (h80) fVar;
        return oy0.f.a(Integer.valueOf(this.f240604d), Integer.valueOf(h80Var.f240604d)) && oy0.f.a(this.f240605e, h80Var.f240605e) && oy0.f.a(this.f240606f, h80Var.f240606f) && oy0.f.a(Long.valueOf(this.f240607g), Long.valueOf(h80Var.f240607g)) && oy0.f.a(this.f240608h, h80Var.f240608h) && oy0.f.a(this.f240609i, h80Var.f240609i) && oy0.f.a(this.f240610m, h80Var.f240610m) && oy0.f.a(this.f240611n, h80Var.f240611n) && oy0.f.a(Boolean.valueOf(this.f240612o), Boolean.valueOf(h80Var.f240612o)) && oy0.f.a(Boolean.valueOf(this.f240613p), Boolean.valueOf(h80Var.f240613p)) && oy0.f.a(Long.valueOf(this.f240614q), Long.valueOf(h80Var.f240614q)) && oy0.f.a(Integer.valueOf(this.f240615r), Integer.valueOf(h80Var.f240615r)) && oy0.f.a(this.f240616s, h80Var.f240616s) && oy0.f.a(this.f240617t, h80Var.f240617t) && oy0.f.a(this.f240618u, h80Var.f240618u);
    }

    public String d() {
        return this.f240619v[3] ? this.f240606f : "";
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public h80 parseFrom(byte[] bArr) {
        return (h80) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new h80();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240619v;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f240604d);
            }
            String str = this.f240605e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f240606f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            if (zArr[4]) {
                aVar.h(4, this.f240607g);
            }
            String str3 = this.f240608h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            String str4 = this.f240609i;
            if (str4 != null && zArr[6]) {
                aVar.j(6, str4);
            }
            String str5 = this.f240610m;
            if (str5 != null && zArr[7]) {
                aVar.j(7, str5);
            }
            String str6 = this.f240611n;
            if (str6 != null && zArr[8]) {
                aVar.j(8, str6);
            }
            if (zArr[9]) {
                aVar.a(9, this.f240612o);
            }
            if (zArr[10]) {
                aVar.a(10, this.f240613p);
            }
            if (zArr[11]) {
                aVar.h(11, this.f240614q);
            }
            if (zArr[12]) {
                aVar.e(12, this.f240615r);
            }
            String str7 = this.f240616s;
            if (str7 != null && zArr[13]) {
                aVar.j(13, str7);
            }
            String str8 = this.f240617t;
            if (str8 != null && zArr[14]) {
                aVar.j(14, str8);
            }
            i80 i80Var = this.f240618u;
            if (i80Var != null && zArr[15]) {
                aVar.i(15, i80Var.computeSize());
                this.f240618u.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? gl5.a.e(1, this.f240604d) + 0 : 0;
            String str9 = this.f240605e;
            if (str9 != null && zArr[2]) {
                iE += gl5.a.j(2, str9);
            }
            String str10 = this.f240606f;
            if (str10 != null && zArr[3]) {
                iE += gl5.a.j(3, str10);
            }
            if (zArr[4]) {
                iE += gl5.a.h(4, this.f240607g);
            }
            String str11 = this.f240608h;
            if (str11 != null && zArr[5]) {
                iE += gl5.a.j(5, str11);
            }
            String str12 = this.f240609i;
            if (str12 != null && zArr[6]) {
                iE += gl5.a.j(6, str12);
            }
            String str13 = this.f240610m;
            if (str13 != null && zArr[7]) {
                iE += gl5.a.j(7, str13);
            }
            String str14 = this.f240611n;
            if (str14 != null && zArr[8]) {
                iE += gl5.a.j(8, str14);
            }
            if (zArr[9]) {
                iE += gl5.a.a(9, this.f240612o);
            }
            if (zArr[10]) {
                iE += gl5.a.a(10, this.f240613p);
            }
            if (zArr[11]) {
                iE += gl5.a.h(11, this.f240614q);
            }
            if (zArr[12]) {
                iE += gl5.a.e(12, this.f240615r);
            }
            String str15 = this.f240616s;
            if (str15 != null && zArr[13]) {
                iE += gl5.a.j(13, str15);
            }
            String str16 = this.f240617t;
            if (str16 != null && zArr[14]) {
                iE += gl5.a.j(14, str16);
            }
            i80 i80Var2 = this.f240618u;
            return (i80Var2 == null || !zArr[15]) ? iE : iE + gl5.a.i(15, i80Var2.computeSize());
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
                this.f240604d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f240605e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f240606f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f240607g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f240608h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f240609i = aVar3.k(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f240610m = aVar3.k(iIntValue);
                zArr[7] = true;
                return 0;
            case 8:
                this.f240611n = aVar3.k(iIntValue);
                zArr[8] = true;
                return 0;
            case 9:
                this.f240612o = aVar3.c(iIntValue);
                zArr[9] = true;
                return 0;
            case 10:
                this.f240613p = aVar3.c(iIntValue);
                zArr[10] = true;
                return 0;
            case 11:
                this.f240614q = aVar3.i(iIntValue);
                zArr[11] = true;
                return 0;
            case 12:
                this.f240615r = aVar3.g(iIntValue);
                zArr[12] = true;
                return 0;
            case 13:
                this.f240616s = aVar3.k(iIntValue);
                zArr[13] = true;
                return 0;
            case 14:
                this.f240617t = aVar3.k(iIntValue);
                zArr[14] = true;
                return 0;
            case 15:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    i80 i80Var3 = new i80();
                    if (bArr != null && bArr.length > 0) {
                        i80Var3.parseFrom(bArr);
                    }
                    this.f240618u = i80Var3;
                }
                zArr[15] = true;
                return 0;
            default:
                return -1;
        }
    }
}
