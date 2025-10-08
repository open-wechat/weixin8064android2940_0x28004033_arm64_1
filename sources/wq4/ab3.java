package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class ab3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f394594d;

    /* renamed from: e, reason: collision with root package name */
    public int f394595e;

    /* renamed from: f, reason: collision with root package name */
    public String f394596f;

    /* renamed from: g, reason: collision with root package name */
    public nh5 f394597g;

    /* renamed from: h, reason: collision with root package name */
    public double f394598h;

    /* renamed from: i, reason: collision with root package name */
    public double f394599i;

    /* renamed from: m, reason: collision with root package name */
    public double f394600m;

    /* renamed from: n, reason: collision with root package name */
    public double f394601n;

    /* renamed from: o, reason: collision with root package name */
    public int f394602o;

    /* renamed from: p, reason: collision with root package name */
    public double f394603p;

    /* renamed from: q, reason: collision with root package name */
    public int f394604q;

    /* renamed from: r, reason: collision with root package name */
    public int f394605r;

    /* renamed from: s, reason: collision with root package name */
    public String f394606s;

    /* renamed from: t, reason: collision with root package name */
    public String f394607t;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ab3)) {
            return false;
        }
        ab3 ab3Var = (ab3) fVar;
        return oy0.f.a(this.BaseRequest, ab3Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f394594d), Integer.valueOf(ab3Var.f394594d)) && oy0.f.a(Integer.valueOf(this.f394595e), Integer.valueOf(ab3Var.f394595e)) && oy0.f.a(this.f394596f, ab3Var.f394596f) && oy0.f.a(this.f394597g, ab3Var.f394597g) && oy0.f.a(Double.valueOf(this.f394598h), Double.valueOf(ab3Var.f394598h)) && oy0.f.a(Double.valueOf(this.f394599i), Double.valueOf(ab3Var.f394599i)) && oy0.f.a(Double.valueOf(this.f394600m), Double.valueOf(ab3Var.f394600m)) && oy0.f.a(Double.valueOf(this.f394601n), Double.valueOf(ab3Var.f394601n)) && oy0.f.a(Integer.valueOf(this.f394602o), Integer.valueOf(ab3Var.f394602o)) && oy0.f.a(Double.valueOf(this.f394603p), Double.valueOf(ab3Var.f394603p)) && oy0.f.a(Integer.valueOf(this.f394604q), Integer.valueOf(ab3Var.f394604q)) && oy0.f.a(Integer.valueOf(this.f394605r), Integer.valueOf(ab3Var.f394605r)) && oy0.f.a(this.f394606s, ab3Var.f394606s) && oy0.f.a(this.f394607t, ab3Var.f394607t);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            aVar.e(2, this.f394594d);
            aVar.e(3, this.f394595e);
            String str = this.f394596f;
            if (str != null) {
                aVar.j(4, str);
            }
            nh5 nh5Var = this.f394597g;
            if (nh5Var != null) {
                aVar.i(5, nh5Var.computeSize());
                this.f394597g.writeFields(aVar);
            }
            aVar.c(6, this.f394598h);
            aVar.c(7, this.f394599i);
            aVar.c(8, this.f394600m);
            aVar.c(9, this.f394601n);
            aVar.e(10, this.f394602o);
            aVar.c(11, this.f394603p);
            aVar.e(12, this.f394604q);
            aVar.e(13, this.f394605r);
            String str2 = this.f394606s;
            if (str2 != null) {
                aVar.j(14, str2);
            }
            String str3 = this.f394607t;
            if (str3 != null) {
                aVar.j(15, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f394594d) + gl5.a.e(3, this.f394595e);
            String str4 = this.f394596f;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            nh5 nh5Var2 = this.f394597g;
            if (nh5Var2 != null) {
                i17 += gl5.a.i(5, nh5Var2.computeSize());
            }
            int iC = i17 + gl5.a.c(6, this.f394598h) + gl5.a.c(7, this.f394599i) + gl5.a.c(8, this.f394600m) + gl5.a.c(9, this.f394601n) + gl5.a.e(10, this.f394602o) + gl5.a.c(11, this.f394603p) + gl5.a.e(12, this.f394604q) + gl5.a.e(13, this.f394605r);
            String str5 = this.f394606s;
            if (str5 != null) {
                iC += gl5.a.j(14, str5);
            }
            String str6 = this.f394607t;
            return str6 != null ? iC + gl5.a.j(15, str6) : iC;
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
        ab3 ab3Var = (ab3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    ab3Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                ab3Var.f394594d = aVar3.g(iIntValue);
                return 0;
            case 3:
                ab3Var.f394595e = aVar3.g(iIntValue);
                return 0;
            case 4:
                ab3Var.f394596f = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var3 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var3.b(bArr2);
                    }
                    ab3Var.f394597g = nh5Var3;
                }
                return 0;
            case 6:
                ab3Var.f394598h = aVar3.e(iIntValue);
                return 0;
            case 7:
                ab3Var.f394599i = aVar3.e(iIntValue);
                return 0;
            case 8:
                ab3Var.f394600m = aVar3.e(iIntValue);
                return 0;
            case 9:
                ab3Var.f394601n = aVar3.e(iIntValue);
                return 0;
            case 10:
                ab3Var.f394602o = aVar3.g(iIntValue);
                return 0;
            case 11:
                ab3Var.f394603p = aVar3.e(iIntValue);
                return 0;
            case 12:
                ab3Var.f394604q = aVar3.g(iIntValue);
                return 0;
            case 13:
                ab3Var.f394605r = aVar3.g(iIntValue);
                return 0;
            case 14:
                ab3Var.f394606s = aVar3.k(iIntValue);
                return 0;
            case 15:
                ab3Var.f394607t = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
