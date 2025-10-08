package wq4;

/* loaded from: classes7.dex */
public class ct4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f396758d;

    /* renamed from: e, reason: collision with root package name */
    public int f396759e;

    /* renamed from: f, reason: collision with root package name */
    public int f396760f;

    /* renamed from: g, reason: collision with root package name */
    public String f396761g;

    /* renamed from: h, reason: collision with root package name */
    public long f396762h;

    /* renamed from: i, reason: collision with root package name */
    public int f396763i;

    /* renamed from: m, reason: collision with root package name */
    public String f396764m;

    /* renamed from: n, reason: collision with root package name */
    public int f396765n;

    static {
        new ct4();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ct4 parseFrom(byte[] bArr) {
        return (ct4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ct4)) {
            return false;
        }
        ct4 ct4Var = (ct4) fVar;
        return oy0.f.a(Integer.valueOf(this.f396758d), Integer.valueOf(ct4Var.f396758d)) && oy0.f.a(Integer.valueOf(this.f396759e), Integer.valueOf(ct4Var.f396759e)) && oy0.f.a(Integer.valueOf(this.f396760f), Integer.valueOf(ct4Var.f396760f)) && oy0.f.a(this.f396761g, ct4Var.f396761g) && oy0.f.a(Long.valueOf(this.f396762h), Long.valueOf(ct4Var.f396762h)) && oy0.f.a(Integer.valueOf(this.f396763i), Integer.valueOf(ct4Var.f396763i)) && oy0.f.a(this.f396764m, ct4Var.f396764m) && oy0.f.a(Integer.valueOf(this.f396765n), Integer.valueOf(ct4Var.f396765n));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ct4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f396758d);
            aVar.e(2, this.f396759e);
            aVar.e(3, this.f396760f);
            String str = this.f396761g;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.h(5, this.f396762h);
            aVar.e(6, this.f396763i);
            String str2 = this.f396764m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            aVar.e(8, this.f396765n);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f396758d) + 0 + gl5.a.e(2, this.f396759e) + gl5.a.e(3, this.f396760f);
            String str3 = this.f396761g;
            if (str3 != null) {
                iE += gl5.a.j(4, str3);
            }
            int iH = iE + gl5.a.h(5, this.f396762h) + gl5.a.e(6, this.f396763i);
            String str4 = this.f396764m;
            if (str4 != null) {
                iH += gl5.a.j(7, str4);
            }
            return iH + gl5.a.e(8, this.f396765n);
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
                this.f396758d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f396759e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f396760f = aVar3.g(iIntValue);
                return 0;
            case 4:
                this.f396761g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f396762h = aVar3.i(iIntValue);
                return 0;
            case 6:
                this.f396763i = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f396764m = aVar3.k(iIntValue);
                return 0;
            case 8:
                this.f396765n = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
