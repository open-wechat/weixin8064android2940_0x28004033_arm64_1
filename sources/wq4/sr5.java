package wq4;

/* loaded from: classes7.dex */
public class sr5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f410128d;

    /* renamed from: e, reason: collision with root package name */
    public String f410129e;

    /* renamed from: f, reason: collision with root package name */
    public String f410130f;

    /* renamed from: g, reason: collision with root package name */
    public String f410131g;

    /* renamed from: h, reason: collision with root package name */
    public String f410132h;

    /* renamed from: i, reason: collision with root package name */
    public int f410133i;

    /* renamed from: m, reason: collision with root package name */
    public int f410134m;

    /* renamed from: n, reason: collision with root package name */
    public String f410135n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sr5)) {
            return false;
        }
        sr5 sr5Var = (sr5) fVar;
        return oy0.f.a(this.f410128d, sr5Var.f410128d) && oy0.f.a(this.f410129e, sr5Var.f410129e) && oy0.f.a(this.f410130f, sr5Var.f410130f) && oy0.f.a(this.f410131g, sr5Var.f410131g) && oy0.f.a(this.f410132h, sr5Var.f410132h) && oy0.f.a(Integer.valueOf(this.f410133i), Integer.valueOf(sr5Var.f410133i)) && oy0.f.a(Integer.valueOf(this.f410134m), Integer.valueOf(sr5Var.f410134m)) && oy0.f.a(this.f410135n, sr5Var.f410135n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410128d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f410129e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f410130f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f410131g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f410132h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            aVar.e(6, this.f410133i);
            aVar.e(7, this.f410134m);
            String str6 = this.f410135n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f410128d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f410129e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f410130f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f410131g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f410132h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            int iE = iJ + gl5.a.e(6, this.f410133i) + gl5.a.e(7, this.f410134m);
            String str12 = this.f410135n;
            return str12 != null ? iE + gl5.a.j(8, str12) : iE;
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
        sr5 sr5Var = (sr5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                sr5Var.f410128d = aVar3.k(iIntValue);
                return 0;
            case 2:
                sr5Var.f410129e = aVar3.k(iIntValue);
                return 0;
            case 3:
                sr5Var.f410130f = aVar3.k(iIntValue);
                return 0;
            case 4:
                sr5Var.f410131g = aVar3.k(iIntValue);
                return 0;
            case 5:
                sr5Var.f410132h = aVar3.k(iIntValue);
                return 0;
            case 6:
                sr5Var.f410133i = aVar3.g(iIntValue);
                return 0;
            case 7:
                sr5Var.f410134m = aVar3.g(iIntValue);
                return 0;
            case 8:
                sr5Var.f410135n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
