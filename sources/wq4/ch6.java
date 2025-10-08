package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class ch6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f396418d;

    /* renamed from: e, reason: collision with root package name */
    public nh5 f396419e;

    /* renamed from: f, reason: collision with root package name */
    public int f396420f;

    /* renamed from: g, reason: collision with root package name */
    public String f396421g;

    /* renamed from: h, reason: collision with root package name */
    public int f396422h;

    /* renamed from: i, reason: collision with root package name */
    public int f396423i;

    /* renamed from: m, reason: collision with root package name */
    public int f396424m;

    /* renamed from: n, reason: collision with root package name */
    public int f396425n;

    /* renamed from: o, reason: collision with root package name */
    public int f396426o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ch6)) {
            return false;
        }
        ch6 ch6Var = (ch6) fVar;
        return oy0.f.a(this.BaseRequest, ch6Var.BaseRequest) && oy0.f.a(this.f396418d, ch6Var.f396418d) && oy0.f.a(this.f396419e, ch6Var.f396419e) && oy0.f.a(Integer.valueOf(this.f396420f), Integer.valueOf(ch6Var.f396420f)) && oy0.f.a(this.f396421g, ch6Var.f396421g) && oy0.f.a(Integer.valueOf(this.f396422h), Integer.valueOf(ch6Var.f396422h)) && oy0.f.a(Integer.valueOf(this.f396423i), Integer.valueOf(ch6Var.f396423i)) && oy0.f.a(Integer.valueOf(this.f396424m), Integer.valueOf(ch6Var.f396424m)) && oy0.f.a(Integer.valueOf(this.f396425n), Integer.valueOf(ch6Var.f396425n)) && oy0.f.a(Integer.valueOf(this.f396426o), Integer.valueOf(ch6Var.f396426o));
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
            String str = this.f396418d;
            if (str != null) {
                aVar.j(2, str);
            }
            nh5 nh5Var = this.f396419e;
            if (nh5Var != null) {
                aVar.i(3, nh5Var.computeSize());
                this.f396419e.writeFields(aVar);
            }
            aVar.e(4, this.f396420f);
            String str2 = this.f396421g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f396422h);
            aVar.e(7, this.f396423i);
            aVar.e(8, this.f396424m);
            aVar.e(9, this.f396425n);
            aVar.e(10, this.f396426o);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f396418d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            nh5 nh5Var2 = this.f396419e;
            if (nh5Var2 != null) {
                i17 += gl5.a.i(3, nh5Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(4, this.f396420f);
            String str4 = this.f396421g;
            if (str4 != null) {
                iE += gl5.a.j(5, str4);
            }
            return iE + gl5.a.e(6, this.f396422h) + gl5.a.e(7, this.f396423i) + gl5.a.e(8, this.f396424m) + gl5.a.e(9, this.f396425n) + gl5.a.e(10, this.f396426o);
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
        ch6 ch6Var = (ch6) objArr[1];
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
                    ch6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                ch6Var.f396418d = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var3 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var3.b(bArr2);
                    }
                    ch6Var.f396419e = nh5Var3;
                }
                return 0;
            case 4:
                ch6Var.f396420f = aVar3.g(iIntValue);
                return 0;
            case 5:
                ch6Var.f396421g = aVar3.k(iIntValue);
                return 0;
            case 6:
                ch6Var.f396422h = aVar3.g(iIntValue);
                return 0;
            case 7:
                ch6Var.f396423i = aVar3.g(iIntValue);
                return 0;
            case 8:
                ch6Var.f396424m = aVar3.g(iIntValue);
                return 0;
            case 9:
                ch6Var.f396425n = aVar3.g(iIntValue);
                return 0;
            case 10:
                ch6Var.f396426o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
