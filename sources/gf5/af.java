package gf5;

/* loaded from: classes2.dex */
public class af extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f238296d;

    /* renamed from: e, reason: collision with root package name */
    public String f238297e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f238298f = new boolean[3];

    static {
        new af();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public af parseFrom(byte[] bArr) {
        return (af) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof af)) {
            return false;
        }
        af afVar = (af) fVar;
        return oy0.f.a(Boolean.valueOf(this.f238296d), Boolean.valueOf(afVar.f238296d)) && oy0.f.a(this.f238297e, afVar.f238297e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new af();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238298f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f238296d);
            }
            String str = this.f238297e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f238296d) : 0;
            String str2 = this.f238297e;
            return (str2 == null || !zArr[2]) ? iA : iA + gl5.a.j(2, str2);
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
            this.f238296d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f238297e = aVar3.k(iIntValue);
        zArr[2] = true;
        return 0;
    }
}
