package wq4;

/* loaded from: classes7.dex */
public class em0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398288d;

    /* renamed from: f, reason: collision with root package name */
    public String f398290f;

    /* renamed from: h, reason: collision with root package name */
    public String f398292h;

    /* renamed from: m, reason: collision with root package name */
    public String f398294m;

    /* renamed from: e, reason: collision with root package name */
    public boolean f398289e = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f398291g = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f398293i = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f398295n = false;

    public final String b() {
        return this.f398290f;
    }

    public final String c() {
        return this.f398294m;
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof em0)) {
            return false;
        }
        em0 em0Var = (em0) fVar;
        return oy0.f.a(this.f398288d, em0Var.f398288d) && oy0.f.a(this.f398290f, em0Var.f398290f) && oy0.f.a(this.f398292h, em0Var.f398292h) && oy0.f.a(this.f398294m, em0Var.f398294m);
    }

    public final em0 d(String str) {
        this.f398290f = str;
        this.f398291g = true;
        return this;
    }

    public final em0 e(String str) {
        this.f398294m = str;
        this.f398295n = true;
        return this;
    }

    public final em0 f(String str) {
        this.f398292h = str;
        this.f398293i = true;
        return this;
    }

    public final em0 g(String str) {
        this.f398288d = str;
        this.f398289e = true;
        return this;
    }

    public final String getThumbUrl() {
        return this.f398292h;
    }

    public final String getTitle() {
        return this.f398288d;
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398288d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f398290f;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f398292h;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f398294m;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f398288d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f398290f;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f398292h;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f398294m;
            return str8 != null ? iJ + gl5.a.j(4, str8) : iJ;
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
        em0 em0Var = (em0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            em0Var.f398288d = aVar3.k(iIntValue);
            em0Var.f398289e = true;
            return 0;
        }
        if (iIntValue == 2) {
            em0Var.f398290f = aVar3.k(iIntValue);
            em0Var.f398291g = true;
            return 0;
        }
        if (iIntValue == 3) {
            em0Var.f398292h = aVar3.k(iIntValue);
            em0Var.f398293i = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        em0Var.f398294m = aVar3.k(iIntValue);
        em0Var.f398295n = true;
        return 0;
    }
}
