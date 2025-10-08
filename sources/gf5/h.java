package gf5;

/* loaded from: classes9.dex */
public class h extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f240481d;

    /* renamed from: e, reason: collision with root package name */
    public String f240482e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f240483f = new boolean[3];

    static {
        new h();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public h parseFrom(byte[] bArr) {
        return (h) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h)) {
            return false;
        }
        h hVar = (h) fVar;
        return oy0.f.a(Integer.valueOf(this.f240481d), Integer.valueOf(hVar.f240481d)) && oy0.f.a(this.f240482e, hVar.f240482e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new h();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240483f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f240481d);
            }
            String str = this.f240482e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f240481d) : 0;
            String str2 = this.f240482e;
            return (str2 == null || !zArr[2]) ? iE : iE + gl5.a.j(2, str2);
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
            this.f240481d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f240482e = aVar3.k(iIntValue);
        zArr[2] = true;
        return 0;
    }
}
