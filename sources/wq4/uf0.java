package wq4;

/* loaded from: classes4.dex */
public class uf0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f411573d;

    /* renamed from: e, reason: collision with root package name */
    public int f411574e;

    /* renamed from: f, reason: collision with root package name */
    public int f411575f;

    /* renamed from: g, reason: collision with root package name */
    public String f411576g;

    /* renamed from: h, reason: collision with root package name */
    public String f411577h;

    static {
        new uf0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public uf0 parseFrom(byte[] bArr) {
        return (uf0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uf0)) {
            return false;
        }
        uf0 uf0Var = (uf0) fVar;
        return oy0.f.a(this.f411573d, uf0Var.f411573d) && oy0.f.a(Integer.valueOf(this.f411574e), Integer.valueOf(uf0Var.f411574e)) && oy0.f.a(Integer.valueOf(this.f411575f), Integer.valueOf(uf0Var.f411575f)) && oy0.f.a(this.f411576g, uf0Var.f411576g) && oy0.f.a(this.f411577h, uf0Var.f411577h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new uf0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f411573d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f411574e);
            aVar.e(3, this.f411575f);
            String str2 = this.f411576g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f411577h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f411573d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.e(2, this.f411574e) + gl5.a.e(3, this.f411575f);
            String str5 = this.f411576g;
            if (str5 != null) {
                iJ += gl5.a.j(4, str5);
            }
            String str6 = this.f411577h;
            return str6 != null ? iJ + gl5.a.j(5, str6) : iJ;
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
            this.f411573d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f411574e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f411575f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            this.f411576g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f411577h = aVar3.k(iIntValue);
        return 0;
    }
}
