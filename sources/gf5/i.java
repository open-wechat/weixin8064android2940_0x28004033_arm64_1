package gf5;

/* loaded from: classes2.dex */
public class i extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f240826d;

    /* renamed from: e, reason: collision with root package name */
    public String f240827e;

    /* renamed from: f, reason: collision with root package name */
    public String f240828f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f240829g = new boolean[4];

    static {
        new i();
    }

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
        return oy0.f.a(Boolean.valueOf(this.f240826d), Boolean.valueOf(iVar.f240826d)) && oy0.f.a(this.f240827e, iVar.f240827e) && oy0.f.a(this.f240828f, iVar.f240828f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new i();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240829g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f240826d);
            }
            String str = this.f240827e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f240828f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f240826d) : 0;
            String str3 = this.f240827e;
            if (str3 != null && zArr[2]) {
                iA += gl5.a.j(2, str3);
            }
            String str4 = this.f240828f;
            return (str4 == null || !zArr[3]) ? iA : iA + gl5.a.j(3, str4);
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
            this.f240826d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f240827e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f240828f = aVar3.k(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
