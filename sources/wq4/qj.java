package wq4;

/* loaded from: classes8.dex */
public class qj extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f408314d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f408315e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f408316f;

    /* renamed from: g, reason: collision with root package name */
    public int f408317g;

    /* renamed from: h, reason: collision with root package name */
    public int f408318h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f408319i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f408320m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f408321n;

    /* renamed from: o, reason: collision with root package name */
    public String f408322o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f408323p;

    /* renamed from: q, reason: collision with root package name */
    public int f408324q;

    /* renamed from: r, reason: collision with root package name */
    public float f408325r;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qj)) {
            return false;
        }
        qj qjVar = (qj) fVar;
        return oy0.f.a(Integer.valueOf(this.f408314d), Integer.valueOf(qjVar.f408314d)) && oy0.f.a(Boolean.valueOf(this.f408315e), Boolean.valueOf(qjVar.f408315e)) && oy0.f.a(Boolean.valueOf(this.f408316f), Boolean.valueOf(qjVar.f408316f)) && oy0.f.a(Integer.valueOf(this.f408317g), Integer.valueOf(qjVar.f408317g)) && oy0.f.a(Integer.valueOf(this.f408318h), Integer.valueOf(qjVar.f408318h)) && oy0.f.a(Boolean.valueOf(this.f408319i), Boolean.valueOf(qjVar.f408319i)) && oy0.f.a(Boolean.valueOf(this.f408320m), Boolean.valueOf(qjVar.f408320m)) && oy0.f.a(Boolean.valueOf(this.f408321n), Boolean.valueOf(qjVar.f408321n)) && oy0.f.a(this.f408322o, qjVar.f408322o) && oy0.f.a(Boolean.valueOf(this.f408323p), Boolean.valueOf(qjVar.f408323p)) && oy0.f.a(Integer.valueOf(this.f408324q), Integer.valueOf(qjVar.f408324q)) && oy0.f.a(Float.valueOf(this.f408325r), Float.valueOf(qjVar.f408325r));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f408314d);
            aVar.a(2, this.f408315e);
            aVar.a(3, this.f408316f);
            aVar.e(4, this.f408317g);
            aVar.e(5, this.f408318h);
            aVar.a(6, this.f408319i);
            aVar.a(7, this.f408320m);
            aVar.a(8, this.f408321n);
            String str = this.f408322o;
            if (str != null) {
                aVar.j(9, str);
            }
            aVar.a(10, this.f408323p);
            aVar.e(11, this.f408324q);
            aVar.d(12, this.f408325r);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f408314d) + 0 + gl5.a.a(2, this.f408315e) + gl5.a.a(3, this.f408316f) + gl5.a.e(4, this.f408317g) + gl5.a.e(5, this.f408318h) + gl5.a.a(6, this.f408319i) + gl5.a.a(7, this.f408320m) + gl5.a.a(8, this.f408321n);
            String str2 = this.f408322o;
            if (str2 != null) {
                iE += gl5.a.j(9, str2);
            }
            return iE + gl5.a.a(10, this.f408323p) + gl5.a.e(11, this.f408324q) + gl5.a.d(12, this.f408325r);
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
        qj qjVar = (qj) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                qjVar.f408314d = aVar3.g(iIntValue);
                return 0;
            case 2:
                qjVar.f408315e = aVar3.c(iIntValue);
                return 0;
            case 3:
                qjVar.f408316f = aVar3.c(iIntValue);
                return 0;
            case 4:
                qjVar.f408317g = aVar3.g(iIntValue);
                return 0;
            case 5:
                qjVar.f408318h = aVar3.g(iIntValue);
                return 0;
            case 6:
                qjVar.f408319i = aVar3.c(iIntValue);
                return 0;
            case 7:
                qjVar.f408320m = aVar3.c(iIntValue);
                return 0;
            case 8:
                qjVar.f408321n = aVar3.c(iIntValue);
                return 0;
            case 9:
                qjVar.f408322o = aVar3.k(iIntValue);
                return 0;
            case 10:
                qjVar.f408323p = aVar3.c(iIntValue);
                return 0;
            case 11:
                qjVar.f408324q = aVar3.g(iIntValue);
                return 0;
            case 12:
                qjVar.f408325r = aVar3.f(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
