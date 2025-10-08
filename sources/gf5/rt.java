package gf5;

/* loaded from: classes2.dex */
public class rt extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f244091d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f244092e;

    /* renamed from: f, reason: collision with root package name */
    public String f244093f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f244094g = new boolean[5];

    static {
        new rt();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public rt parseFrom(byte[] bArr) {
        return (rt) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rt)) {
            return false;
        }
        rt rtVar = (rt) fVar;
        return oy0.f.a(Integer.valueOf(this.f244091d), Integer.valueOf(rtVar.f244091d)) && oy0.f.a(this.f244092e, rtVar.f244092e) && oy0.f.a(this.f244093f, rtVar.f244093f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new rt();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244094g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f244091d);
            }
            com.tencent.mm.protobuf.g gVar = this.f244092e;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            String str = this.f244093f;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f244091d) : 0;
            com.tencent.mm.protobuf.g gVar2 = this.f244092e;
            if (gVar2 != null && zArr[2]) {
                iE += gl5.a.b(2, gVar2);
            }
            String str2 = this.f244093f;
            return (str2 == null || !zArr[4]) ? iE : iE + gl5.a.j(4, str2);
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
            this.f244091d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244092e = aVar3.d(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f244093f = aVar3.k(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
