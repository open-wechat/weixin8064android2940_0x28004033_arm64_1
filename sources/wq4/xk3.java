package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class xk3 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public us3 f414416d;

    /* renamed from: e, reason: collision with root package name */
    public String f414417e;

    /* renamed from: f, reason: collision with root package name */
    public nh5 f414418f;

    /* renamed from: g, reason: collision with root package name */
    public String f414419g;

    /* renamed from: h, reason: collision with root package name */
    public int f414420h;

    /* renamed from: i, reason: collision with root package name */
    public String f414421i;

    /* renamed from: m, reason: collision with root package name */
    public String f414422m;

    /* renamed from: n, reason: collision with root package name */
    public String f414423n;

    /* renamed from: o, reason: collision with root package name */
    public int f414424o;

    /* renamed from: p, reason: collision with root package name */
    public String f414425p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xk3)) {
            return false;
        }
        xk3 xk3Var = (xk3) fVar;
        return oy0.f.a(this.BaseRequest, xk3Var.BaseRequest) && oy0.f.a(this.f414416d, xk3Var.f414416d) && oy0.f.a(this.f414417e, xk3Var.f414417e) && oy0.f.a(this.f414418f, xk3Var.f414418f) && oy0.f.a(this.f414419g, xk3Var.f414419g) && oy0.f.a(Integer.valueOf(this.f414420h), Integer.valueOf(xk3Var.f414420h)) && oy0.f.a(this.f414421i, xk3Var.f414421i) && oy0.f.a(this.f414422m, xk3Var.f414422m) && oy0.f.a(this.f414423n, xk3Var.f414423n) && oy0.f.a(Integer.valueOf(this.f414424o), Integer.valueOf(xk3Var.f414424o)) && oy0.f.a(this.f414425p, xk3Var.f414425p);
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
            us3 us3Var = this.f414416d;
            if (us3Var != null) {
                aVar.i(2, us3Var.computeSize());
                this.f414416d.writeFields(aVar);
            }
            String str = this.f414417e;
            if (str != null) {
                aVar.j(3, str);
            }
            nh5 nh5Var = this.f414418f;
            if (nh5Var != null) {
                aVar.i(4, nh5Var.computeSize());
                this.f414418f.writeFields(aVar);
            }
            String str2 = this.f414419g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f414420h);
            String str3 = this.f414421i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f414422m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f414423n;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            aVar.e(10, this.f414424o);
            String str6 = this.f414425p;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            us3 us3Var2 = this.f414416d;
            if (us3Var2 != null) {
                i17 += gl5.a.i(2, us3Var2.computeSize());
            }
            String str7 = this.f414417e;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            nh5 nh5Var2 = this.f414418f;
            if (nh5Var2 != null) {
                i17 += gl5.a.i(4, nh5Var2.computeSize());
            }
            String str8 = this.f414419g;
            if (str8 != null) {
                i17 += gl5.a.j(5, str8);
            }
            int iE = i17 + gl5.a.e(6, this.f414420h);
            String str9 = this.f414421i;
            if (str9 != null) {
                iE += gl5.a.j(7, str9);
            }
            String str10 = this.f414422m;
            if (str10 != null) {
                iE += gl5.a.j(8, str10);
            }
            String str11 = this.f414423n;
            if (str11 != null) {
                iE += gl5.a.j(9, str11);
            }
            int iE2 = iE + gl5.a.e(10, this.f414424o);
            String str12 = this.f414425p;
            return str12 != null ? iE2 + gl5.a.j(11, str12) : iE2;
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
        xk3 xk3Var = (xk3) objArr[1];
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
                    xk3Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    us3 us3Var3 = new us3();
                    if (bArr2 != null && bArr2.length > 0) {
                        us3Var3.parseFrom(bArr2);
                    }
                    xk3Var.f414416d = us3Var3;
                }
                return 0;
            case 3:
                xk3Var.f414417e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var3 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var3.b(bArr3);
                    }
                    xk3Var.f414418f = nh5Var3;
                }
                return 0;
            case 5:
                xk3Var.f414419g = aVar3.k(iIntValue);
                return 0;
            case 6:
                xk3Var.f414420h = aVar3.g(iIntValue);
                return 0;
            case 7:
                xk3Var.f414421i = aVar3.k(iIntValue);
                return 0;
            case 8:
                xk3Var.f414422m = aVar3.k(iIntValue);
                return 0;
            case 9:
                xk3Var.f414423n = aVar3.k(iIntValue);
                return 0;
            case 10:
                xk3Var.f414424o = aVar3.g(iIntValue);
                return 0;
            case 11:
                xk3Var.f414425p = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
