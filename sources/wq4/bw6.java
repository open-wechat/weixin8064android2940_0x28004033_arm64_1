package wq4;

/* loaded from: classes7.dex */
public class bw6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f395958d;

    /* renamed from: e, reason: collision with root package name */
    public String f395959e;

    /* renamed from: f, reason: collision with root package name */
    public String f395960f;

    /* renamed from: g, reason: collision with root package name */
    public int f395961g;

    /* renamed from: h, reason: collision with root package name */
    public String f395962h;

    /* renamed from: i, reason: collision with root package name */
    public long f395963i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f395964m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f395965n;

    /* renamed from: o, reason: collision with root package name */
    public String f395966o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bw6)) {
            return false;
        }
        bw6 bw6Var = (bw6) fVar;
        return oy0.f.a(Long.valueOf(this.f395958d), Long.valueOf(bw6Var.f395958d)) && oy0.f.a(this.f395959e, bw6Var.f395959e) && oy0.f.a(this.f395960f, bw6Var.f395960f) && oy0.f.a(Integer.valueOf(this.f395961g), Integer.valueOf(bw6Var.f395961g)) && oy0.f.a(this.f395962h, bw6Var.f395962h) && oy0.f.a(Long.valueOf(this.f395963i), Long.valueOf(bw6Var.f395963i)) && oy0.f.a(Boolean.valueOf(this.f395964m), Boolean.valueOf(bw6Var.f395964m)) && oy0.f.a(this.f395965n, bw6Var.f395965n) && oy0.f.a(this.f395966o, bw6Var.f395966o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f395958d);
            String str = this.f395959e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f395960f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f395961g);
            String str3 = this.f395962h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.h(6, this.f395963i);
            aVar.a(7, this.f395964m);
            com.tencent.mm.protobuf.g gVar = this.f395965n;
            if (gVar != null) {
                aVar.b(8, gVar);
            }
            String str4 = this.f395966o;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f395958d) + 0;
            String str5 = this.f395959e;
            if (str5 != null) {
                iH += gl5.a.j(2, str5);
            }
            String str6 = this.f395960f;
            if (str6 != null) {
                iH += gl5.a.j(3, str6);
            }
            int iE = iH + gl5.a.e(4, this.f395961g);
            String str7 = this.f395962h;
            if (str7 != null) {
                iE += gl5.a.j(5, str7);
            }
            int iH2 = iE + gl5.a.h(6, this.f395963i) + gl5.a.a(7, this.f395964m);
            com.tencent.mm.protobuf.g gVar2 = this.f395965n;
            if (gVar2 != null) {
                iH2 += gl5.a.b(8, gVar2);
            }
            String str8 = this.f395966o;
            return str8 != null ? iH2 + gl5.a.j(9, str8) : iH2;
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
        bw6 bw6Var = (bw6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                bw6Var.f395958d = aVar3.i(iIntValue);
                return 0;
            case 2:
                bw6Var.f395959e = aVar3.k(iIntValue);
                return 0;
            case 3:
                bw6Var.f395960f = aVar3.k(iIntValue);
                return 0;
            case 4:
                bw6Var.f395961g = aVar3.g(iIntValue);
                return 0;
            case 5:
                bw6Var.f395962h = aVar3.k(iIntValue);
                return 0;
            case 6:
                bw6Var.f395963i = aVar3.i(iIntValue);
                return 0;
            case 7:
                bw6Var.f395964m = aVar3.c(iIntValue);
                return 0;
            case 8:
                bw6Var.f395965n = aVar3.d(iIntValue);
                return 0;
            case 9:
                bw6Var.f395966o = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
