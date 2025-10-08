package wq4;

/* loaded from: classes9.dex */
public class ag0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f394750d;

    /* renamed from: e, reason: collision with root package name */
    public String f394751e;

    /* renamed from: f, reason: collision with root package name */
    public String f394752f;

    /* renamed from: g, reason: collision with root package name */
    public String f394753g;

    /* renamed from: h, reason: collision with root package name */
    public int f394754h;

    /* renamed from: i, reason: collision with root package name */
    public int f394755i;

    /* renamed from: m, reason: collision with root package name */
    public String f394756m;

    /* renamed from: n, reason: collision with root package name */
    public int f394757n;

    /* renamed from: o, reason: collision with root package name */
    public long f394758o;

    static {
        new ag0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ag0 parseFrom(byte[] bArr) {
        return (ag0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ag0)) {
            return false;
        }
        ag0 ag0Var = (ag0) fVar;
        return oy0.f.a(Integer.valueOf(this.f394750d), Integer.valueOf(ag0Var.f394750d)) && oy0.f.a(this.f394751e, ag0Var.f394751e) && oy0.f.a(this.f394752f, ag0Var.f394752f) && oy0.f.a(this.f394753g, ag0Var.f394753g) && oy0.f.a(Integer.valueOf(this.f394754h), Integer.valueOf(ag0Var.f394754h)) && oy0.f.a(Integer.valueOf(this.f394755i), Integer.valueOf(ag0Var.f394755i)) && oy0.f.a(this.f394756m, ag0Var.f394756m) && oy0.f.a(Integer.valueOf(this.f394757n), Integer.valueOf(ag0Var.f394757n)) && oy0.f.a(Long.valueOf(this.f394758o), Long.valueOf(ag0Var.f394758o));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ag0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f394750d);
            String str = this.f394751e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f394752f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f394753g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f394754h);
            aVar.e(6, this.f394755i);
            String str4 = this.f394756m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            aVar.e(8, this.f394757n);
            aVar.h(9, this.f394758o);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f394750d) + 0;
            String str5 = this.f394751e;
            if (str5 != null) {
                iE += gl5.a.j(2, str5);
            }
            String str6 = this.f394752f;
            if (str6 != null) {
                iE += gl5.a.j(3, str6);
            }
            String str7 = this.f394753g;
            if (str7 != null) {
                iE += gl5.a.j(4, str7);
            }
            int iE2 = iE + gl5.a.e(5, this.f394754h) + gl5.a.e(6, this.f394755i);
            String str8 = this.f394756m;
            if (str8 != null) {
                iE2 += gl5.a.j(7, str8);
            }
            return iE2 + gl5.a.e(8, this.f394757n) + gl5.a.h(9, this.f394758o);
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
                this.f394750d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f394751e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f394752f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f394753g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f394754h = aVar3.g(iIntValue);
                return 0;
            case 6:
                this.f394755i = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f394756m = aVar3.k(iIntValue);
                return 0;
            case 8:
                this.f394757n = aVar3.g(iIntValue);
                return 0;
            case 9:
                this.f394758o = aVar3.i(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
