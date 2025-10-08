package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class jl0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f402503d = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f402504e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f402505f;

    /* renamed from: g, reason: collision with root package name */
    public int f402506g;

    /* renamed from: h, reason: collision with root package name */
    public int f402507h;

    /* renamed from: i, reason: collision with root package name */
    public int f402508i;

    /* renamed from: m, reason: collision with root package name */
    public String f402509m;

    /* renamed from: n, reason: collision with root package name */
    public String f402510n;

    /* renamed from: o, reason: collision with root package name */
    public String f402511o;

    /* renamed from: p, reason: collision with root package name */
    public int f402512p;

    /* renamed from: q, reason: collision with root package name */
    public kl0 f402513q;

    /* renamed from: r, reason: collision with root package name */
    public String f402514r;

    /* renamed from: s, reason: collision with root package name */
    public String f402515s;

    /* renamed from: t, reason: collision with root package name */
    public String f402516t;

    /* renamed from: u, reason: collision with root package name */
    public int f402517u;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jl0)) {
            return false;
        }
        jl0 jl0Var = (jl0) fVar;
        return oy0.f.a(Integer.valueOf(this.f402503d), Integer.valueOf(jl0Var.f402503d)) && oy0.f.a(Integer.valueOf(this.f402504e), Integer.valueOf(jl0Var.f402504e)) && oy0.f.a(Integer.valueOf(this.f402505f), Integer.valueOf(jl0Var.f402505f)) && oy0.f.a(Integer.valueOf(this.f402506g), Integer.valueOf(jl0Var.f402506g)) && oy0.f.a(Integer.valueOf(this.f402507h), Integer.valueOf(jl0Var.f402507h)) && oy0.f.a(Integer.valueOf(this.f402508i), Integer.valueOf(jl0Var.f402508i)) && oy0.f.a(this.f402509m, jl0Var.f402509m) && oy0.f.a(this.f402510n, jl0Var.f402510n) && oy0.f.a(this.f402511o, jl0Var.f402511o) && oy0.f.a(Integer.valueOf(this.f402512p), Integer.valueOf(jl0Var.f402512p)) && oy0.f.a(this.f402513q, jl0Var.f402513q) && oy0.f.a(this.f402514r, jl0Var.f402514r) && oy0.f.a(this.f402515s, jl0Var.f402515s) && oy0.f.a(this.f402516t, jl0Var.f402516t) && oy0.f.a(Integer.valueOf(this.f402517u), Integer.valueOf(jl0Var.f402517u));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f402503d);
            aVar.e(2, this.f402504e);
            aVar.e(3, this.f402505f);
            aVar.e(4, this.f402506g);
            aVar.e(5, this.f402507h);
            aVar.e(6, this.f402508i);
            String str = this.f402509m;
            if (str != null) {
                aVar.j(7, str);
            }
            String str2 = this.f402510n;
            if (str2 != null) {
                aVar.j(8, str2);
            }
            String str3 = this.f402511o;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            aVar.e(10, this.f402512p);
            kl0 kl0Var = this.f402513q;
            if (kl0Var != null) {
                aVar.i(11, kl0Var.computeSize());
                this.f402513q.writeFields(aVar);
            }
            String str4 = this.f402514r;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            String str5 = this.f402515s;
            if (str5 != null) {
                aVar.j(13, str5);
            }
            String str6 = this.f402516t;
            if (str6 != null) {
                aVar.j(14, str6);
            }
            aVar.e(15, this.f402517u);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f402503d) + 0 + gl5.a.e(2, this.f402504e) + gl5.a.e(3, this.f402505f) + gl5.a.e(4, this.f402506g) + gl5.a.e(5, this.f402507h) + gl5.a.e(6, this.f402508i);
            String str7 = this.f402509m;
            if (str7 != null) {
                iE += gl5.a.j(7, str7);
            }
            String str8 = this.f402510n;
            if (str8 != null) {
                iE += gl5.a.j(8, str8);
            }
            String str9 = this.f402511o;
            if (str9 != null) {
                iE += gl5.a.j(9, str9);
            }
            int iE2 = iE + gl5.a.e(10, this.f402512p);
            kl0 kl0Var2 = this.f402513q;
            if (kl0Var2 != null) {
                iE2 += gl5.a.i(11, kl0Var2.computeSize());
            }
            String str10 = this.f402514r;
            if (str10 != null) {
                iE2 += gl5.a.j(12, str10);
            }
            String str11 = this.f402515s;
            if (str11 != null) {
                iE2 += gl5.a.j(13, str11);
            }
            String str12 = this.f402516t;
            if (str12 != null) {
                iE2 += gl5.a.j(14, str12);
            }
            return iE2 + gl5.a.e(15, this.f402517u);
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
        jl0 jl0Var = (jl0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                jl0Var.f402503d = aVar3.g(iIntValue);
                return 0;
            case 2:
                jl0Var.f402504e = aVar3.g(iIntValue);
                return 0;
            case 3:
                jl0Var.f402505f = aVar3.g(iIntValue);
                return 0;
            case 4:
                jl0Var.f402506g = aVar3.g(iIntValue);
                return 0;
            case 5:
                jl0Var.f402507h = aVar3.g(iIntValue);
                return 0;
            case 6:
                jl0Var.f402508i = aVar3.g(iIntValue);
                return 0;
            case 7:
                jl0Var.f402509m = aVar3.k(iIntValue);
                return 0;
            case 8:
                jl0Var.f402510n = aVar3.k(iIntValue);
                return 0;
            case 9:
                jl0Var.f402511o = aVar3.k(iIntValue);
                return 0;
            case 10:
                jl0Var.f402512p = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    kl0 kl0Var3 = new kl0();
                    if (bArr != null && bArr.length > 0) {
                        kl0Var3.parseFrom(bArr);
                    }
                    jl0Var.f402513q = kl0Var3;
                }
                return 0;
            case 12:
                jl0Var.f402514r = aVar3.k(iIntValue);
                return 0;
            case 13:
                jl0Var.f402515s = aVar3.k(iIntValue);
                return 0;
            case 14:
                jl0Var.f402516t = aVar3.k(iIntValue);
                return 0;
            case 15:
                jl0Var.f402517u = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
