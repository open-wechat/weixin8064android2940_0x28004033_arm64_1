package if5;

/* loaded from: classes13.dex */
public class c extends com.tencent.mm.protobuf.f {

    /* renamed from: m, reason: collision with root package name */
    public static final c f269816m = new c();

    /* renamed from: d, reason: collision with root package name */
    public int f269817d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f269818e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f269819f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f269820g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f269821h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f269822i = 0;

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public c parseFrom(byte[] bArr) {
        return (c) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c)) {
            return false;
        }
        c cVar = (c) fVar;
        return oy0.f.a(Integer.valueOf(this.f269817d), Integer.valueOf(cVar.f269817d)) && oy0.f.a(Integer.valueOf(this.f269818e), Integer.valueOf(cVar.f269818e)) && oy0.f.a(Integer.valueOf(this.f269819f), Integer.valueOf(cVar.f269819f)) && oy0.f.a(Long.valueOf(this.f269820g), Long.valueOf(cVar.f269820g)) && oy0.f.a(Integer.valueOf(this.f269821h), Integer.valueOf(cVar.f269821h)) && oy0.f.a(Integer.valueOf(this.f269822i), Integer.valueOf(cVar.f269822i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new c();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f269817d);
            aVar.e(2, this.f269818e);
            aVar.e(3, this.f269819f);
            aVar.h(4, this.f269820g);
            aVar.e(5, this.f269821h);
            aVar.e(6, this.f269822i);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f269817d) + 0 + gl5.a.e(2, this.f269818e) + gl5.a.e(3, this.f269819f) + gl5.a.h(4, this.f269820g) + gl5.a.e(5, this.f269821h) + gl5.a.e(6, this.f269822i);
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
                this.f269817d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f269818e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f269819f = aVar3.g(iIntValue);
                return 0;
            case 4:
                this.f269820g = aVar3.i(iIntValue);
                return 0;
            case 5:
                this.f269821h = aVar3.g(iIntValue);
                return 0;
            case 6:
                this.f269822i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
