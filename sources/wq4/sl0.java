package wq4;

/* loaded from: classes7.dex */
public class sl0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f409983d;

    /* renamed from: f, reason: collision with root package name */
    public String f409985f;

    /* renamed from: h, reason: collision with root package name */
    public String f409987h;

    /* renamed from: m, reason: collision with root package name */
    public String f409989m;

    /* renamed from: o, reason: collision with root package name */
    public int f409991o;

    /* renamed from: e, reason: collision with root package name */
    public boolean f409984e = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f409986g = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f409988i = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f409990n = false;

    /* renamed from: p, reason: collision with root package name */
    public boolean f409992p = false;

    public final String b() {
        return this.f409985f;
    }

    public final String c() {
        return this.f409989m;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sl0)) {
            return false;
        }
        sl0 sl0Var = (sl0) fVar;
        return oy0.f.a(this.f409983d, sl0Var.f409983d) && oy0.f.a(this.f409985f, sl0Var.f409985f) && oy0.f.a(this.f409987h, sl0Var.f409987h) && oy0.f.a(this.f409989m, sl0Var.f409989m) && oy0.f.a(Integer.valueOf(this.f409991o), Integer.valueOf(sl0Var.f409991o));
    }

    public final sl0 d(String str) {
        this.f409985f = str;
        this.f409986g = true;
        return this;
    }

    public final sl0 e(String str) {
        this.f409989m = str;
        this.f409990n = true;
        return this;
    }

    public final sl0 f(String str) {
        this.f409987h = str;
        this.f409988i = true;
        return this;
    }

    public final sl0 g(String str) {
        this.f409983d = str;
        this.f409984e = true;
        return this;
    }

    public final String getThumbUrl() {
        return this.f409987h;
    }

    public final String getTitle() {
        return this.f409983d;
    }

    public final int getType() {
        return this.f409991o;
    }

    public final sl0 i(int i16) {
        this.f409991o = i16;
        this.f409992p = true;
        return this;
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409983d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f409985f;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f409987h;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f409989m;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            if (this.f409992p) {
                aVar.e(5, this.f409991o);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f409983d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f409985f;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f409987h;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f409989m;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            return this.f409992p ? iJ + gl5.a.e(5, this.f409991o) : iJ;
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
        sl0 sl0Var = (sl0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            sl0Var.f409983d = aVar3.k(iIntValue);
            sl0Var.f409984e = true;
            return 0;
        }
        if (iIntValue == 2) {
            sl0Var.f409985f = aVar3.k(iIntValue);
            sl0Var.f409986g = true;
            return 0;
        }
        if (iIntValue == 3) {
            sl0Var.f409987h = aVar3.k(iIntValue);
            sl0Var.f409988i = true;
            return 0;
        }
        if (iIntValue == 4) {
            sl0Var.f409989m = aVar3.k(iIntValue);
            sl0Var.f409990n = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        sl0Var.f409991o = aVar3.g(iIntValue);
        sl0Var.f409992p = true;
        return 0;
    }
}
