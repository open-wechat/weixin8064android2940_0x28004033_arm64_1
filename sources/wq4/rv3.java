package wq4;

/* loaded from: classes10.dex */
public class rv3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public float f409327d;

    /* renamed from: e, reason: collision with root package name */
    public float f409328e;

    /* renamed from: f, reason: collision with root package name */
    public int f409329f;

    /* renamed from: g, reason: collision with root package name */
    public String f409330g;

    /* renamed from: h, reason: collision with root package name */
    public String f409331h;

    /* renamed from: i, reason: collision with root package name */
    public int f409332i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rv3)) {
            return false;
        }
        rv3 rv3Var = (rv3) fVar;
        return oy0.f.a(Float.valueOf(this.f409327d), Float.valueOf(rv3Var.f409327d)) && oy0.f.a(Float.valueOf(this.f409328e), Float.valueOf(rv3Var.f409328e)) && oy0.f.a(Integer.valueOf(this.f409329f), Integer.valueOf(rv3Var.f409329f)) && oy0.f.a(this.f409330g, rv3Var.f409330g) && oy0.f.a(this.f409331h, rv3Var.f409331h) && oy0.f.a(Integer.valueOf(this.f409332i), Integer.valueOf(rv3Var.f409332i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.d(1, this.f409327d);
            aVar.d(2, this.f409328e);
            aVar.e(3, this.f409329f);
            String str = this.f409330g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f409331h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f409332i);
            return 0;
        }
        if (i16 == 1) {
            int iD = gl5.a.d(1, this.f409327d) + 0 + gl5.a.d(2, this.f409328e) + gl5.a.e(3, this.f409329f);
            String str3 = this.f409330g;
            if (str3 != null) {
                iD += gl5.a.j(4, str3);
            }
            String str4 = this.f409331h;
            if (str4 != null) {
                iD += gl5.a.j(5, str4);
            }
            return iD + gl5.a.e(6, this.f409332i);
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
        rv3 rv3Var = (rv3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                rv3Var.f409327d = aVar3.f(iIntValue);
                return 0;
            case 2:
                rv3Var.f409328e = aVar3.f(iIntValue);
                return 0;
            case 3:
                rv3Var.f409329f = aVar3.g(iIntValue);
                return 0;
            case 4:
                rv3Var.f409330g = aVar3.k(iIntValue);
                return 0;
            case 5:
                rv3Var.f409331h = aVar3.k(iIntValue);
                return 0;
            case 6:
                rv3Var.f409332i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
