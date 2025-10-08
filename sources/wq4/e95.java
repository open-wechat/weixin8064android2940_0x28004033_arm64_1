package wq4;

/* loaded from: classes4.dex */
public class e95 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f398050d;

    /* renamed from: e, reason: collision with root package name */
    public String f398051e;

    /* renamed from: f, reason: collision with root package name */
    public String f398052f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f398053g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f398054h;

    /* renamed from: i, reason: collision with root package name */
    public int f398055i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f398056m;

    /* renamed from: n, reason: collision with root package name */
    public String f398057n;

    /* renamed from: o, reason: collision with root package name */
    public int f398058o;

    static {
        new e95();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e95)) {
            return false;
        }
        e95 e95Var = (e95) fVar;
        return oy0.f.a(this.f398050d, e95Var.f398050d) && oy0.f.a(this.f398051e, e95Var.f398051e) && oy0.f.a(this.f398052f, e95Var.f398052f) && oy0.f.a(this.f398053g, e95Var.f398053g) && oy0.f.a(this.f398054h, e95Var.f398054h) && oy0.f.a(Integer.valueOf(this.f398055i), Integer.valueOf(e95Var.f398055i)) && oy0.f.a(this.f398056m, e95Var.f398056m) && oy0.f.a(this.f398057n, e95Var.f398057n) && oy0.f.a(Integer.valueOf(this.f398058o), Integer.valueOf(e95Var.f398058o));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new e95();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f398050d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f398051e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f398052f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            com.tencent.mm.protobuf.g gVar = this.f398053g;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f398054h;
            if (gVar2 != null) {
                aVar.b(5, gVar2);
            }
            aVar.e(6, this.f398055i);
            com.tencent.mm.protobuf.g gVar3 = this.f398056m;
            if (gVar3 != null) {
                aVar.b(7, gVar3);
            }
            String str4 = this.f398057n;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            aVar.e(9, this.f398058o);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f398050d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f398051e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f398052f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f398053g;
            if (gVar4 != null) {
                iJ += gl5.a.b(4, gVar4);
            }
            com.tencent.mm.protobuf.g gVar5 = this.f398054h;
            if (gVar5 != null) {
                iJ += gl5.a.b(5, gVar5);
            }
            int iE = iJ + gl5.a.e(6, this.f398055i);
            com.tencent.mm.protobuf.g gVar6 = this.f398056m;
            if (gVar6 != null) {
                iE += gl5.a.b(7, gVar6);
            }
            String str8 = this.f398057n;
            if (str8 != null) {
                iE += gl5.a.j(8, str8);
            }
            return iE + gl5.a.e(9, this.f398058o);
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
                this.f398050d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f398051e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f398052f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f398053g = aVar3.d(iIntValue);
                return 0;
            case 5:
                this.f398054h = aVar3.d(iIntValue);
                return 0;
            case 6:
                this.f398055i = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f398056m = aVar3.d(iIntValue);
                return 0;
            case 8:
                this.f398057n = aVar3.k(iIntValue);
                return 0;
            case 9:
                this.f398058o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (e95) super.parseFrom(bArr);
    }
}
