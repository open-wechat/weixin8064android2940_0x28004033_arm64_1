package gf5;

/* loaded from: classes2.dex */
public class hr extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240780d;

    /* renamed from: e, reason: collision with root package name */
    public int f240781e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f240782f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f240783g = new boolean[4];

    static {
        new hr();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public hr parseFrom(byte[] bArr) {
        return (hr) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hr)) {
            return false;
        }
        hr hrVar = (hr) fVar;
        return oy0.f.a(this.f240780d, hrVar.f240780d) && oy0.f.a(Integer.valueOf(this.f240781e), Integer.valueOf(hrVar.f240781e)) && oy0.f.a(this.f240782f, hrVar.f240782f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new hr();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240783g;
        int iE = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240780d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f240781e);
            }
            com.tencent.mm.protobuf.g gVar = this.f240782f;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f240780d;
            if (str2 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f240781e);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f240782f;
            return (gVar2 == null || !zArr[3]) ? iE : iE + gl5.a.b(3, gVar2);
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
            this.f240780d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f240781e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f240782f = aVar3.d(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
