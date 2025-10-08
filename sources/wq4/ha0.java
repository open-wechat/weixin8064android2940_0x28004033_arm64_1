package wq4;

/* loaded from: classes4.dex */
public class ha0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f400646d;

    /* renamed from: e, reason: collision with root package name */
    public String f400647e;

    /* renamed from: f, reason: collision with root package name */
    public String f400648f;

    static {
        new ha0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ha0 parseFrom(byte[] bArr) {
        return (ha0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ha0)) {
            return false;
        }
        ha0 ha0Var = (ha0) fVar;
        return oy0.f.a(this.f400646d, ha0Var.f400646d) && oy0.f.a(this.f400647e, ha0Var.f400647e) && oy0.f.a(this.f400648f, ha0Var.f400648f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ha0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400646d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f400647e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f400648f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f400646d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f400647e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f400648f;
            return str6 != null ? iJ + gl5.a.j(3, str6) : iJ;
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
            this.f400646d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f400647e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f400648f = aVar3.k(iIntValue);
        return 0;
    }
}
