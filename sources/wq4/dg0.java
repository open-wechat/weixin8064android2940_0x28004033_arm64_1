package wq4;

/* loaded from: classes4.dex */
public class dg0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f397352d;

    /* renamed from: e, reason: collision with root package name */
    public String f397353e;

    /* renamed from: f, reason: collision with root package name */
    public String f397354f;

    /* renamed from: g, reason: collision with root package name */
    public String f397355g;

    /* renamed from: h, reason: collision with root package name */
    public String f397356h;

    static {
        new dg0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public dg0 parseFrom(byte[] bArr) {
        return (dg0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dg0)) {
            return false;
        }
        dg0 dg0Var = (dg0) fVar;
        return oy0.f.a(this.f397352d, dg0Var.f397352d) && oy0.f.a(this.f397353e, dg0Var.f397353e) && oy0.f.a(this.f397354f, dg0Var.f397354f) && oy0.f.a(this.f397355g, dg0Var.f397355g) && oy0.f.a(this.f397356h, dg0Var.f397356h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new dg0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f397352d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f397353e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f397354f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f397355g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f397356h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f397352d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f397353e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f397354f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f397355g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f397356h;
            return str10 != null ? iJ + gl5.a.j(5, str10) : iJ;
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
        if (iIntValue == 1) {
            this.f397352d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f397353e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f397354f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            this.f397355g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f397356h = aVar3.k(iIntValue);
        return 0;
    }
}
