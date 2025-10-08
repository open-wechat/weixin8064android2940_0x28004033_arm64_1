package wq4;

/* loaded from: classes11.dex */
public class tj6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f410815d;

    /* renamed from: e, reason: collision with root package name */
    public String f410816e;

    /* renamed from: f, reason: collision with root package name */
    public int f410817f;

    /* renamed from: g, reason: collision with root package name */
    public int f410818g;

    /* renamed from: h, reason: collision with root package name */
    public long f410819h;

    /* renamed from: i, reason: collision with root package name */
    public long f410820i;

    /* renamed from: m, reason: collision with root package name */
    public long f410821m;

    /* renamed from: n, reason: collision with root package name */
    public long f410822n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tj6)) {
            return false;
        }
        tj6 tj6Var = (tj6) fVar;
        return oy0.f.a(this.f410815d, tj6Var.f410815d) && oy0.f.a(this.f410816e, tj6Var.f410816e) && oy0.f.a(Integer.valueOf(this.f410817f), Integer.valueOf(tj6Var.f410817f)) && oy0.f.a(Integer.valueOf(this.f410818g), Integer.valueOf(tj6Var.f410818g)) && oy0.f.a(Long.valueOf(this.f410819h), Long.valueOf(tj6Var.f410819h)) && oy0.f.a(Long.valueOf(this.f410820i), Long.valueOf(tj6Var.f410820i)) && oy0.f.a(Long.valueOf(this.f410821m), Long.valueOf(tj6Var.f410821m)) && oy0.f.a(Long.valueOf(this.f410822n), Long.valueOf(tj6Var.f410822n));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410815d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f410816e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f410817f);
            aVar.e(4, this.f410818g);
            aVar.h(5, this.f410819h);
            aVar.h(6, this.f410820i);
            aVar.h(7, this.f410821m);
            aVar.h(8, this.f410822n);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f410815d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f410816e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f410817f) + gl5.a.e(4, this.f410818g) + gl5.a.h(5, this.f410819h) + gl5.a.h(6, this.f410820i) + gl5.a.h(7, this.f410821m) + gl5.a.h(8, this.f410822n);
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
        tj6 tj6Var = (tj6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                tj6Var.f410815d = aVar3.k(iIntValue);
                return 0;
            case 2:
                tj6Var.f410816e = aVar3.k(iIntValue);
                return 0;
            case 3:
                tj6Var.f410817f = aVar3.g(iIntValue);
                return 0;
            case 4:
                tj6Var.f410818g = aVar3.g(iIntValue);
                return 0;
            case 5:
                tj6Var.f410819h = aVar3.i(iIntValue);
                return 0;
            case 6:
                tj6Var.f410820i = aVar3.i(iIntValue);
                return 0;
            case 7:
                tj6Var.f410821m = aVar3.i(iIntValue);
                return 0;
            case 8:
                tj6Var.f410822n = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
