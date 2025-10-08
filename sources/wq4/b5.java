package wq4;

/* loaded from: classes8.dex */
public class b5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f395306d;

    /* renamed from: e, reason: collision with root package name */
    public int f395307e;

    /* renamed from: f, reason: collision with root package name */
    public int f395308f;

    /* renamed from: g, reason: collision with root package name */
    public int f395309g;

    /* renamed from: h, reason: collision with root package name */
    public int f395310h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f395311i;

    static {
        new b5();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public b5 parseFrom(byte[] bArr) {
        return (b5) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b5)) {
            return false;
        }
        b5 b5Var = (b5) fVar;
        return oy0.f.a(Integer.valueOf(this.f395306d), Integer.valueOf(b5Var.f395306d)) && oy0.f.a(Integer.valueOf(this.f395307e), Integer.valueOf(b5Var.f395307e)) && oy0.f.a(Integer.valueOf(this.f395308f), Integer.valueOf(b5Var.f395308f)) && oy0.f.a(Integer.valueOf(this.f395309g), Integer.valueOf(b5Var.f395309g)) && oy0.f.a(Integer.valueOf(this.f395310h), Integer.valueOf(b5Var.f395310h)) && oy0.f.a(Boolean.valueOf(this.f395311i), Boolean.valueOf(b5Var.f395311i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new b5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f395306d);
            aVar.e(2, this.f395307e);
            aVar.e(3, this.f395308f);
            aVar.e(4, this.f395309g);
            aVar.e(5, this.f395310h);
            aVar.a(900, this.f395311i);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f395306d) + 0 + gl5.a.e(2, this.f395307e) + gl5.a.e(3, this.f395308f) + gl5.a.e(4, this.f395309g) + gl5.a.e(5, this.f395310h) + gl5.a.a(900, this.f395311i);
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
            this.f395306d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f395307e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f395308f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            this.f395309g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 5) {
            this.f395310h = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 900) {
            return -1;
        }
        this.f395311i = aVar3.c(iIntValue);
        return 0;
    }
}
