package wq4;

/* loaded from: classes4.dex */
public class tg6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f410746d;

    /* renamed from: e, reason: collision with root package name */
    public int f410747e;

    /* renamed from: f, reason: collision with root package name */
    public int f410748f;

    /* renamed from: g, reason: collision with root package name */
    public String f410749g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f410750h;

    /* renamed from: i, reason: collision with root package name */
    public String f410751i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f410752m;

    static {
        new tg6();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public tg6 parseFrom(byte[] bArr) {
        return (tg6) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tg6)) {
            return false;
        }
        tg6 tg6Var = (tg6) fVar;
        return oy0.f.a(Integer.valueOf(this.f410746d), Integer.valueOf(tg6Var.f410746d)) && oy0.f.a(Integer.valueOf(this.f410747e), Integer.valueOf(tg6Var.f410747e)) && oy0.f.a(Integer.valueOf(this.f410748f), Integer.valueOf(tg6Var.f410748f)) && oy0.f.a(this.f410749g, tg6Var.f410749g) && oy0.f.a(Boolean.valueOf(this.f410750h), Boolean.valueOf(tg6Var.f410750h)) && oy0.f.a(this.f410751i, tg6Var.f410751i) && oy0.f.a(Boolean.valueOf(this.f410752m), Boolean.valueOf(tg6Var.f410752m));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new tg6();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f410746d);
            aVar.e(2, this.f410747e);
            aVar.e(3, this.f410748f);
            String str = this.f410749g;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.a(5, this.f410750h);
            String str2 = this.f410751i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            aVar.a(7, this.f410752m);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f410746d) + 0 + gl5.a.e(2, this.f410747e) + gl5.a.e(3, this.f410748f);
            String str3 = this.f410749g;
            if (str3 != null) {
                iE += gl5.a.j(4, str3);
            }
            int iA = iE + gl5.a.a(5, this.f410750h);
            String str4 = this.f410751i;
            if (str4 != null) {
                iA += gl5.a.j(6, str4);
            }
            return iA + gl5.a.a(7, this.f410752m);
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
                this.f410746d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f410747e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f410748f = aVar3.g(iIntValue);
                return 0;
            case 4:
                this.f410749g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f410750h = aVar3.c(iIntValue);
                return 0;
            case 6:
                this.f410751i = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f410752m = aVar3.c(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
