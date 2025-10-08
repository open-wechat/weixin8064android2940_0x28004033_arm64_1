package if5;

/* loaded from: classes13.dex */
public class i extends com.tencent.mm.protobuf.f {

    /* renamed from: h, reason: collision with root package name */
    public static final i f269843h = new i();

    /* renamed from: d, reason: collision with root package name */
    public int f269844d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f269845e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f269846f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f269847g = 0;

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public i parseFrom(byte[] bArr) {
        return (i) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i)) {
            return false;
        }
        i iVar = (i) fVar;
        return oy0.f.a(Integer.valueOf(this.f269844d), Integer.valueOf(iVar.f269844d)) && oy0.f.a(Integer.valueOf(this.f269845e), Integer.valueOf(iVar.f269845e)) && oy0.f.a(Integer.valueOf(this.f269846f), Integer.valueOf(iVar.f269846f)) && oy0.f.a(Integer.valueOf(this.f269847g), Integer.valueOf(iVar.f269847g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new i();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f269844d);
            aVar.e(2, this.f269845e);
            aVar.e(3, this.f269846f);
            aVar.e(4, this.f269847g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f269844d) + 0 + gl5.a.e(2, this.f269845e) + gl5.a.e(3, this.f269846f) + gl5.a.e(4, this.f269847g);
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
            this.f269844d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f269845e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f269846f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f269847g = aVar3.g(iIntValue);
        return 0;
    }
}
