package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ya2 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f415038d;

    /* renamed from: e, reason: collision with root package name */
    public rq0 f415039e;

    /* renamed from: f, reason: collision with root package name */
    public String f415040f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f415041g;

    /* renamed from: h, reason: collision with root package name */
    public int f415042h;

    /* renamed from: i, reason: collision with root package name */
    public is0 f415043i;

    /* renamed from: m, reason: collision with root package name */
    public int f415044m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f415045n;

    /* renamed from: o, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f415046o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ya2)) {
            return false;
        }
        ya2 ya2Var = (ya2) fVar;
        return oy0.f.a(this.BaseRequest, ya2Var.BaseRequest) && oy0.f.a(this.f415038d, ya2Var.f415038d) && oy0.f.a(this.f415039e, ya2Var.f415039e) && oy0.f.a(this.f415040f, ya2Var.f415040f) && oy0.f.a(this.f415041g, ya2Var.f415041g) && oy0.f.a(Integer.valueOf(this.f415042h), Integer.valueOf(ya2Var.f415042h)) && oy0.f.a(this.f415043i, ya2Var.f415043i) && oy0.f.a(Integer.valueOf(this.f415044m), Integer.valueOf(ya2Var.f415044m)) && oy0.f.a(this.f415045n, ya2Var.f415045n) && oy0.f.a(this.f415046o, ya2Var.f415046o);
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
            String str = this.f415038d;
            if (str != null) {
                aVar.j(2, str);
            }
            rq0 rq0Var = this.f415039e;
            if (rq0Var != null) {
                aVar.i(3, rq0Var.computeSize());
                this.f415039e.writeFields(aVar);
            }
            String str2 = this.f415040f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f415041g;
            if (gVar != null) {
                aVar.b(5, gVar);
            }
            aVar.e(6, this.f415042h);
            is0 is0Var = this.f415043i;
            if (is0Var != null) {
                aVar.i(7, is0Var.computeSize());
                this.f415043i.writeFields(aVar);
            }
            aVar.e(8, this.f415044m);
            com.tencent.mm.protobuf.g gVar2 = this.f415045n;
            if (gVar2 != null) {
                aVar.b(9, gVar2);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f415046o;
            if (gVar3 != null) {
                aVar.b(10, gVar3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str3 = this.f415038d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            rq0 rq0Var2 = this.f415039e;
            if (rq0Var2 != null) {
                i17 += gl5.a.i(3, rq0Var2.computeSize());
            }
            String str4 = this.f415040f;
            if (str4 != null) {
                i17 += gl5.a.j(4, str4);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f415041g;
            if (gVar4 != null) {
                i17 += gl5.a.b(5, gVar4);
            }
            int iE = i17 + gl5.a.e(6, this.f415042h);
            is0 is0Var2 = this.f415043i;
            if (is0Var2 != null) {
                iE += gl5.a.i(7, is0Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(8, this.f415044m);
            com.tencent.mm.protobuf.g gVar5 = this.f415045n;
            if (gVar5 != null) {
                iE2 += gl5.a.b(9, gVar5);
            }
            com.tencent.mm.protobuf.g gVar6 = this.f415046o;
            return gVar6 != null ? iE2 + gl5.a.b(10, gVar6) : iE2;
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
        ya2 ya2Var = (ya2) objArr[1];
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
                    ya2Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                ya2Var.f415038d = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    rq0 rq0Var3 = new rq0();
                    if (bArr2 != null && bArr2.length > 0) {
                        rq0Var3.parseFrom(bArr2);
                    }
                    ya2Var.f415039e = rq0Var3;
                }
                return 0;
            case 4:
                ya2Var.f415040f = aVar3.k(iIntValue);
                return 0;
            case 5:
                ya2Var.f415041g = aVar3.d(iIntValue);
                return 0;
            case 6:
                ya2Var.f415042h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    is0 is0Var3 = new is0();
                    if (bArr3 != null && bArr3.length > 0) {
                        is0Var3.parseFrom(bArr3);
                    }
                    ya2Var.f415043i = is0Var3;
                }
                return 0;
            case 8:
                ya2Var.f415044m = aVar3.g(iIntValue);
                return 0;
            case 9:
                ya2Var.f415045n = aVar3.d(iIntValue);
                return 0;
            case 10:
                ya2Var.f415046o = aVar3.d(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
