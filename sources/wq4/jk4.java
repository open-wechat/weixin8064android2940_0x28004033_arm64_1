package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class jk4 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f402478d;

    /* renamed from: e, reason: collision with root package name */
    public int f402479e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f402480f;

    /* renamed from: g, reason: collision with root package name */
    public int f402481g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f402482h;

    /* renamed from: i, reason: collision with root package name */
    public String f402483i;

    /* renamed from: m, reason: collision with root package name */
    public String f402484m;

    /* renamed from: n, reason: collision with root package name */
    public String f402485n;

    /* renamed from: o, reason: collision with root package name */
    public int f402486o;

    /* renamed from: p, reason: collision with root package name */
    public int f402487p;

    /* renamed from: q, reason: collision with root package name */
    public int f402488q = 2;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jk4)) {
            return false;
        }
        jk4 jk4Var = (jk4) fVar;
        return oy0.f.a(this.BaseRequest, jk4Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f402478d), Integer.valueOf(jk4Var.f402478d)) && oy0.f.a(Integer.valueOf(this.f402479e), Integer.valueOf(jk4Var.f402479e)) && oy0.f.a(this.f402480f, jk4Var.f402480f) && oy0.f.a(Integer.valueOf(this.f402481g), Integer.valueOf(jk4Var.f402481g)) && oy0.f.a(this.f402482h, jk4Var.f402482h) && oy0.f.a(this.f402483i, jk4Var.f402483i) && oy0.f.a(this.f402484m, jk4Var.f402484m) && oy0.f.a(this.f402485n, jk4Var.f402485n) && oy0.f.a(Integer.valueOf(this.f402486o), Integer.valueOf(jk4Var.f402486o)) && oy0.f.a(Integer.valueOf(this.f402487p), Integer.valueOf(jk4Var.f402487p)) && oy0.f.a(Integer.valueOf(this.f402488q), Integer.valueOf(jk4Var.f402488q));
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
            aVar.e(2, this.f402478d);
            aVar.e(3, this.f402479e);
            com.tencent.mm.protobuf.g gVar = this.f402480f;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            aVar.e(5, this.f402481g);
            com.tencent.mm.protobuf.g gVar2 = this.f402482h;
            if (gVar2 != null) {
                aVar.b(6, gVar2);
            }
            String str = this.f402483i;
            if (str != null) {
                aVar.j(7, str);
            }
            String str2 = this.f402484m;
            if (str2 != null) {
                aVar.j(8, str2);
            }
            String str3 = this.f402485n;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            aVar.e(10, this.f402486o);
            aVar.e(11, this.f402487p);
            aVar.e(12, this.f402488q);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f402478d) + gl5.a.e(3, this.f402479e);
            com.tencent.mm.protobuf.g gVar3 = this.f402480f;
            if (gVar3 != null) {
                i17 += gl5.a.b(4, gVar3);
            }
            int iE = i17 + gl5.a.e(5, this.f402481g);
            com.tencent.mm.protobuf.g gVar4 = this.f402482h;
            if (gVar4 != null) {
                iE += gl5.a.b(6, gVar4);
            }
            String str4 = this.f402483i;
            if (str4 != null) {
                iE += gl5.a.j(7, str4);
            }
            String str5 = this.f402484m;
            if (str5 != null) {
                iE += gl5.a.j(8, str5);
            }
            String str6 = this.f402485n;
            if (str6 != null) {
                iE += gl5.a.j(9, str6);
            }
            return iE + gl5.a.e(10, this.f402486o) + gl5.a.e(11, this.f402487p) + gl5.a.e(12, this.f402488q);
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
        jk4 jk4Var = (jk4) objArr[1];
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
                    jk4Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                jk4Var.f402478d = aVar3.g(iIntValue);
                return 0;
            case 3:
                jk4Var.f402479e = aVar3.g(iIntValue);
                return 0;
            case 4:
                jk4Var.f402480f = aVar3.d(iIntValue);
                return 0;
            case 5:
                jk4Var.f402481g = aVar3.g(iIntValue);
                return 0;
            case 6:
                jk4Var.f402482h = aVar3.d(iIntValue);
                return 0;
            case 7:
                jk4Var.f402483i = aVar3.k(iIntValue);
                return 0;
            case 8:
                jk4Var.f402484m = aVar3.k(iIntValue);
                return 0;
            case 9:
                jk4Var.f402485n = aVar3.k(iIntValue);
                return 0;
            case 10:
                jk4Var.f402486o = aVar3.g(iIntValue);
                return 0;
            case 11:
                jk4Var.f402487p = aVar3.g(iIntValue);
                return 0;
            case 12:
                jk4Var.f402488q = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
