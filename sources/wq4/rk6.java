package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class rk6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public nh5 f409135d;

    /* renamed from: e, reason: collision with root package name */
    public String f409136e;

    /* renamed from: f, reason: collision with root package name */
    public int f409137f;

    /* renamed from: g, reason: collision with root package name */
    public int f409138g;

    /* renamed from: h, reason: collision with root package name */
    public String f409139h;

    /* renamed from: i, reason: collision with root package name */
    public String f409140i;

    /* renamed from: m, reason: collision with root package name */
    public String f409141m;

    /* renamed from: n, reason: collision with root package name */
    public int f409142n;

    /* renamed from: o, reason: collision with root package name */
    public String f409143o;

    /* renamed from: p, reason: collision with root package name */
    public int f409144p;

    static {
        new rk6();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rk6)) {
            return false;
        }
        rk6 rk6Var = (rk6) fVar;
        return oy0.f.a(this.BaseRequest, rk6Var.BaseRequest) && oy0.f.a(this.f409135d, rk6Var.f409135d) && oy0.f.a(this.f409136e, rk6Var.f409136e) && oy0.f.a(Integer.valueOf(this.f409137f), Integer.valueOf(rk6Var.f409137f)) && oy0.f.a(Integer.valueOf(this.f409138g), Integer.valueOf(rk6Var.f409138g)) && oy0.f.a(this.f409139h, rk6Var.f409139h) && oy0.f.a(this.f409140i, rk6Var.f409140i) && oy0.f.a(this.f409141m, rk6Var.f409141m) && oy0.f.a(Integer.valueOf(this.f409142n), Integer.valueOf(rk6Var.f409142n)) && oy0.f.a(this.f409143o, rk6Var.f409143o) && oy0.f.a(Integer.valueOf(this.f409144p), Integer.valueOf(rk6Var.f409144p));
    }

    @Override // wq4.df5, wq4.lo3
    public jd getBaseRequest() {
        return this.BaseRequest;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new rk6();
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
            nh5 nh5Var = this.f409135d;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f409135d.writeFields(aVar);
            }
            String str = this.f409136e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f409137f);
            aVar.e(5, this.f409138g);
            String str2 = this.f409139h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f409140i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f409141m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            aVar.e(9, this.f409142n);
            String str5 = this.f409143o;
            if (str5 != null) {
                aVar.j(10, str5);
            }
            aVar.e(11, this.f409144p);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            nh5 nh5Var2 = this.f409135d;
            if (nh5Var2 != null) {
                i17 += gl5.a.i(2, nh5Var2.computeSize());
            }
            String str6 = this.f409136e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            int iE = i17 + gl5.a.e(4, this.f409137f) + gl5.a.e(5, this.f409138g);
            String str7 = this.f409139h;
            if (str7 != null) {
                iE += gl5.a.j(6, str7);
            }
            String str8 = this.f409140i;
            if (str8 != null) {
                iE += gl5.a.j(7, str8);
            }
            String str9 = this.f409141m;
            if (str9 != null) {
                iE += gl5.a.j(8, str9);
            }
            int iE2 = iE + gl5.a.e(9, this.f409142n);
            String str10 = this.f409143o;
            if (str10 != null) {
                iE2 += gl5.a.j(10, str10);
            }
            return iE2 + gl5.a.e(11, this.f409144p);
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
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    this.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var3 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var3.b(bArr2);
                    }
                    this.f409135d = nh5Var3;
                }
                return 0;
            case 3:
                this.f409136e = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f409137f = aVar3.g(iIntValue);
                return 0;
            case 5:
                this.f409138g = aVar3.g(iIntValue);
                return 0;
            case 6:
                this.f409139h = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f409140i = aVar3.k(iIntValue);
                return 0;
            case 8:
                this.f409141m = aVar3.k(iIntValue);
                return 0;
            case 9:
                this.f409142n = aVar3.g(iIntValue);
                return 0;
            case 10:
                this.f409143o = aVar3.k(iIntValue);
                return 0;
            case 11:
                this.f409144p = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (rk6) super.parseFrom(bArr);
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(jd jdVar) {
        this.BaseRequest = jdVar;
        return this;
    }
}
