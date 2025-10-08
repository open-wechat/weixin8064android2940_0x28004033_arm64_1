package wq4;

/* loaded from: classes4.dex */
public class tr4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f410987d;

    /* renamed from: e, reason: collision with root package name */
    public String f410988e;

    /* renamed from: f, reason: collision with root package name */
    public String f410989f;

    /* renamed from: g, reason: collision with root package name */
    public String f410990g;

    /* renamed from: h, reason: collision with root package name */
    public String f410991h;

    /* renamed from: i, reason: collision with root package name */
    public String f410992i;

    /* renamed from: m, reason: collision with root package name */
    public String f410993m;

    static {
        new tr4();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public tr4 parseFrom(byte[] bArr) {
        return (tr4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tr4)) {
            return false;
        }
        tr4 tr4Var = (tr4) fVar;
        return oy0.f.a(Integer.valueOf(this.f410987d), Integer.valueOf(tr4Var.f410987d)) && oy0.f.a(this.f410988e, tr4Var.f410988e) && oy0.f.a(this.f410989f, tr4Var.f410989f) && oy0.f.a(this.f410990g, tr4Var.f410990g) && oy0.f.a(this.f410991h, tr4Var.f410991h) && oy0.f.a(this.f410992i, tr4Var.f410992i) && oy0.f.a(this.f410993m, tr4Var.f410993m);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new tr4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f410987d);
            String str = this.f410988e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f410989f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f410990g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f410991h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f410992i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            String str6 = this.f410993m;
            if (str6 != null) {
                aVar.j(7, str6);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f410987d) + 0;
            String str7 = this.f410988e;
            if (str7 != null) {
                iE += gl5.a.j(2, str7);
            }
            String str8 = this.f410989f;
            if (str8 != null) {
                iE += gl5.a.j(3, str8);
            }
            String str9 = this.f410990g;
            if (str9 != null) {
                iE += gl5.a.j(4, str9);
            }
            String str10 = this.f410991h;
            if (str10 != null) {
                iE += gl5.a.j(5, str10);
            }
            String str11 = this.f410992i;
            if (str11 != null) {
                iE += gl5.a.j(6, str11);
            }
            String str12 = this.f410993m;
            return str12 != null ? iE + gl5.a.j(7, str12) : iE;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f410987d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f410988e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f410989f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f410990g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f410991h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f410992i = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f410993m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
