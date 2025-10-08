package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class xz5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f414767d;

    /* renamed from: e, reason: collision with root package name */
    public String f414768e;

    /* renamed from: f, reason: collision with root package name */
    public String f414769f;

    /* renamed from: g, reason: collision with root package name */
    public String f414770g;

    /* renamed from: h, reason: collision with root package name */
    public int f414771h;

    /* renamed from: i, reason: collision with root package name */
    public int f414772i;

    /* renamed from: m, reason: collision with root package name */
    public int f414773m;

    /* renamed from: n, reason: collision with root package name */
    public int f414774n;

    /* renamed from: o, reason: collision with root package name */
    public uz5 f414775o;

    /* renamed from: p, reason: collision with root package name */
    public uz5 f414776p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xz5)) {
            return false;
        }
        xz5 xz5Var = (xz5) fVar;
        return oy0.f.a(this.BaseRequest, xz5Var.BaseRequest) && oy0.f.a(this.f414767d, xz5Var.f414767d) && oy0.f.a(this.f414768e, xz5Var.f414768e) && oy0.f.a(this.f414769f, xz5Var.f414769f) && oy0.f.a(this.f414770g, xz5Var.f414770g) && oy0.f.a(Integer.valueOf(this.f414771h), Integer.valueOf(xz5Var.f414771h)) && oy0.f.a(Integer.valueOf(this.f414772i), Integer.valueOf(xz5Var.f414772i)) && oy0.f.a(Integer.valueOf(this.f414773m), Integer.valueOf(xz5Var.f414773m)) && oy0.f.a(Integer.valueOf(this.f414774n), Integer.valueOf(xz5Var.f414774n)) && oy0.f.a(this.f414775o, xz5Var.f414775o) && oy0.f.a(this.f414776p, xz5Var.f414776p);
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
            com.tencent.mm.protobuf.g gVar = this.f414767d;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            String str = this.f414768e;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f414769f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f414770g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f414771h);
            aVar.e(7, this.f414772i);
            aVar.e(8, this.f414773m);
            aVar.e(9, this.f414774n);
            uz5 uz5Var = this.f414775o;
            if (uz5Var != null) {
                aVar.i(10, uz5Var.computeSize());
                this.f414775o.writeFields(aVar);
            }
            uz5 uz5Var2 = this.f414776p;
            if (uz5Var2 != null) {
                aVar.i(11, uz5Var2.computeSize());
                this.f414776p.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f414767d;
            if (gVar2 != null) {
                i17 += gl5.a.b(2, gVar2);
            }
            String str4 = this.f414768e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            String str5 = this.f414769f;
            if (str5 != null) {
                i17 += gl5.a.j(4, str5);
            }
            String str6 = this.f414770g;
            if (str6 != null) {
                i17 += gl5.a.j(5, str6);
            }
            int iE = i17 + gl5.a.e(6, this.f414771h) + gl5.a.e(7, this.f414772i) + gl5.a.e(8, this.f414773m) + gl5.a.e(9, this.f414774n);
            uz5 uz5Var3 = this.f414775o;
            if (uz5Var3 != null) {
                iE += gl5.a.i(10, uz5Var3.computeSize());
            }
            uz5 uz5Var4 = this.f414776p;
            return uz5Var4 != null ? iE + gl5.a.i(11, uz5Var4.computeSize()) : iE;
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
        xz5 xz5Var = (xz5) objArr[1];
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
                    xz5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                xz5Var.f414767d = aVar3.d(iIntValue);
                return 0;
            case 3:
                xz5Var.f414768e = aVar3.k(iIntValue);
                return 0;
            case 4:
                xz5Var.f414769f = aVar3.k(iIntValue);
                return 0;
            case 5:
                xz5Var.f414770g = aVar3.k(iIntValue);
                return 0;
            case 6:
                xz5Var.f414771h = aVar3.g(iIntValue);
                return 0;
            case 7:
                xz5Var.f414772i = aVar3.g(iIntValue);
                return 0;
            case 8:
                xz5Var.f414773m = aVar3.g(iIntValue);
                return 0;
            case 9:
                xz5Var.f414774n = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    uz5 uz5Var5 = new uz5();
                    if (bArr2 != null && bArr2.length > 0) {
                        uz5Var5.parseFrom(bArr2);
                    }
                    xz5Var.f414775o = uz5Var5;
                }
                return 0;
            case 11:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    uz5 uz5Var6 = new uz5();
                    if (bArr3 != null && bArr3.length > 0) {
                        uz5Var6.parseFrom(bArr3);
                    }
                    xz5Var.f414776p = uz5Var6;
                }
                return 0;
            default:
                return -1;
        }
    }
}
