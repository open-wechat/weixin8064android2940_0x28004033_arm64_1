package wq4;

/* loaded from: classes4.dex */
public class wf0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f413322d;

    /* renamed from: e, reason: collision with root package name */
    public String f413323e;

    /* renamed from: f, reason: collision with root package name */
    public String f413324f;

    /* renamed from: g, reason: collision with root package name */
    public String f413325g;

    /* renamed from: h, reason: collision with root package name */
    public String f413326h;

    static {
        new wf0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public wf0 parseFrom(byte[] bArr) {
        return (wf0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wf0)) {
            return false;
        }
        wf0 wf0Var = (wf0) fVar;
        return oy0.f.a(this.f413322d, wf0Var.f413322d) && oy0.f.a(this.f413323e, wf0Var.f413323e) && oy0.f.a(this.f413324f, wf0Var.f413324f) && oy0.f.a(this.f413325g, wf0Var.f413325g) && oy0.f.a(this.f413326h, wf0Var.f413326h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new wf0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f413322d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f413323e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f413324f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f413325g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            String str5 = this.f413326h;
            if (str5 != null) {
                aVar.j(5, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            String str6 = this.f413322d;
            int iJ = str6 != null ? 0 + gl5.a.j(1, str6) : 0;
            String str7 = this.f413323e;
            if (str7 != null) {
                iJ += gl5.a.j(2, str7);
            }
            String str8 = this.f413324f;
            if (str8 != null) {
                iJ += gl5.a.j(3, str8);
            }
            String str9 = this.f413325g;
            if (str9 != null) {
                iJ += gl5.a.j(4, str9);
            }
            String str10 = this.f413326h;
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
            this.f413322d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f413323e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f413324f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            this.f413325g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f413326h = aVar3.k(iIntValue);
        return 0;
    }
}
