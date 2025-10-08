package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class tb0 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f410644d;

    /* renamed from: e, reason: collision with root package name */
    public int f410645e;

    /* renamed from: f, reason: collision with root package name */
    public String f410646f;

    /* renamed from: g, reason: collision with root package name */
    public String f410647g;

    /* renamed from: h, reason: collision with root package name */
    public int f410648h;

    /* renamed from: i, reason: collision with root package name */
    public int f410649i;

    /* renamed from: m, reason: collision with root package name */
    public int f410650m;

    /* renamed from: n, reason: collision with root package name */
    public String f410651n;

    /* renamed from: o, reason: collision with root package name */
    public int f410652o;

    /* renamed from: p, reason: collision with root package name */
    public int f410653p;

    /* renamed from: q, reason: collision with root package name */
    public int f410654q;

    /* renamed from: r, reason: collision with root package name */
    public long f410655r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tb0)) {
            return false;
        }
        tb0 tb0Var = (tb0) fVar;
        return oy0.f.a(this.BaseRequest, tb0Var.BaseRequest) && oy0.f.a(this.f410644d, tb0Var.f410644d) && oy0.f.a(Integer.valueOf(this.f410645e), Integer.valueOf(tb0Var.f410645e)) && oy0.f.a(this.f410646f, tb0Var.f410646f) && oy0.f.a(this.f410647g, tb0Var.f410647g) && oy0.f.a(Integer.valueOf(this.f410648h), Integer.valueOf(tb0Var.f410648h)) && oy0.f.a(Integer.valueOf(this.f410649i), Integer.valueOf(tb0Var.f410649i)) && oy0.f.a(Integer.valueOf(this.f410650m), Integer.valueOf(tb0Var.f410650m)) && oy0.f.a(this.f410651n, tb0Var.f410651n) && oy0.f.a(Integer.valueOf(this.f410652o), Integer.valueOf(tb0Var.f410652o)) && oy0.f.a(Integer.valueOf(this.f410653p), Integer.valueOf(tb0Var.f410653p)) && oy0.f.a(Integer.valueOf(this.f410654q), Integer.valueOf(tb0Var.f410654q)) && oy0.f.a(Long.valueOf(this.f410655r), Long.valueOf(tb0Var.f410655r));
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
            String str = this.f410644d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f410645e);
            String str2 = this.f410646f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f410647g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f410648h);
            aVar.e(7, this.f410649i);
            aVar.e(8, this.f410650m);
            String str4 = this.f410651n;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            aVar.e(10, this.f410652o);
            aVar.e(11, this.f410653p);
            aVar.e(12, this.f410654q);
            aVar.h(13, this.f410655r);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str5 = this.f410644d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            int iE = i17 + gl5.a.e(3, this.f410645e);
            String str6 = this.f410646f;
            if (str6 != null) {
                iE += gl5.a.j(4, str6);
            }
            String str7 = this.f410647g;
            if (str7 != null) {
                iE += gl5.a.j(5, str7);
            }
            int iE2 = iE + gl5.a.e(6, this.f410648h) + gl5.a.e(7, this.f410649i) + gl5.a.e(8, this.f410650m);
            String str8 = this.f410651n;
            if (str8 != null) {
                iE2 += gl5.a.j(9, str8);
            }
            return iE2 + gl5.a.e(10, this.f410652o) + gl5.a.e(11, this.f410653p) + gl5.a.e(12, this.f410654q) + gl5.a.h(13, this.f410655r);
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
        tb0 tb0Var = (tb0) objArr[1];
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
                    tb0Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                tb0Var.f410644d = aVar3.k(iIntValue);
                return 0;
            case 3:
                tb0Var.f410645e = aVar3.g(iIntValue);
                return 0;
            case 4:
                tb0Var.f410646f = aVar3.k(iIntValue);
                return 0;
            case 5:
                tb0Var.f410647g = aVar3.k(iIntValue);
                return 0;
            case 6:
                tb0Var.f410648h = aVar3.g(iIntValue);
                return 0;
            case 7:
                tb0Var.f410649i = aVar3.g(iIntValue);
                return 0;
            case 8:
                tb0Var.f410650m = aVar3.g(iIntValue);
                return 0;
            case 9:
                tb0Var.f410651n = aVar3.k(iIntValue);
                return 0;
            case 10:
                tb0Var.f410652o = aVar3.g(iIntValue);
                return 0;
            case 11:
                tb0Var.f410653p = aVar3.g(iIntValue);
                return 0;
            case 12:
                tb0Var.f410654q = aVar3.g(iIntValue);
                return 0;
            case 13:
                tb0Var.f410655r = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
