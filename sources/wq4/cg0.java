package wq4;

/* loaded from: classes2.dex */
public class cg0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f396374d;

    /* renamed from: e, reason: collision with root package name */
    public String f396375e;

    /* renamed from: f, reason: collision with root package name */
    public String f396376f;

    /* renamed from: g, reason: collision with root package name */
    public String f396377g;

    /* renamed from: h, reason: collision with root package name */
    public String f396378h;

    /* renamed from: i, reason: collision with root package name */
    public int f396379i;

    /* renamed from: m, reason: collision with root package name */
    public int f396380m;

    /* renamed from: n, reason: collision with root package name */
    public String f396381n;

    /* renamed from: o, reason: collision with root package name */
    public int f396382o;

    static {
        new cg0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public cg0 parseFrom(byte[] bArr) {
        return (cg0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cg0)) {
            return false;
        }
        cg0 cg0Var = (cg0) fVar;
        return oy0.f.a(this.f396374d, cg0Var.f396374d) && oy0.f.a(this.f396375e, cg0Var.f396375e) && oy0.f.a(this.f396376f, cg0Var.f396376f) && oy0.f.a(this.f396377g, cg0Var.f396377g) && oy0.f.a(this.f396378h, cg0Var.f396378h) && oy0.f.a(Integer.valueOf(this.f396379i), Integer.valueOf(cg0Var.f396379i)) && oy0.f.a(Integer.valueOf(this.f396380m), Integer.valueOf(cg0Var.f396380m)) && oy0.f.a(this.f396381n, cg0Var.f396381n) && oy0.f.a(Integer.valueOf(this.f396382o), Integer.valueOf(cg0Var.f396382o));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new cg0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396374d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f396375e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f396376f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f396377g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f396378h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            aVar.e(6, this.f396379i);
            aVar.e(7, this.f396380m);
            String str6 = this.f396381n;
            if (str6 != null) {
                aVar.j(8, str6);
            }
            aVar.e(9, this.f396382o);
            return 0;
        }
        if (i16 == 1) {
            String str7 = this.f396374d;
            int iJ = str7 != null ? 0 + gl5.a.j(1, str7) : 0;
            String str8 = this.f396375e;
            if (str8 != null) {
                iJ += gl5.a.j(2, str8);
            }
            String str9 = this.f396376f;
            if (str9 != null) {
                iJ += gl5.a.j(3, str9);
            }
            String str10 = this.f396377g;
            if (str10 != null) {
                iJ += gl5.a.j(4, str10);
            }
            String str11 = this.f396378h;
            if (str11 != null) {
                iJ += gl5.a.j(5, str11);
            }
            int iE = iJ + gl5.a.e(6, this.f396379i) + gl5.a.e(7, this.f396380m);
            String str12 = this.f396381n;
            if (str12 != null) {
                iE += gl5.a.j(8, str12);
            }
            return iE + gl5.a.e(9, this.f396382o);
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
                this.f396374d = aVar3.k(iIntValue);
                return 0;
            case 2:
                this.f396375e = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f396376f = aVar3.k(iIntValue);
                return 0;
            case 4:
                this.f396377g = aVar3.k(iIntValue);
                return 0;
            case 5:
                this.f396378h = aVar3.k(iIntValue);
                return 0;
            case 6:
                this.f396379i = aVar3.g(iIntValue);
                return 0;
            case 7:
                this.f396380m = aVar3.g(iIntValue);
                return 0;
            case 8:
                this.f396381n = aVar3.k(iIntValue);
                return 0;
            case 9:
                this.f396382o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
