package gf5;

/* loaded from: classes2.dex */
public class cc extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f238917d;

    /* renamed from: e, reason: collision with root package name */
    public String f238918e;

    /* renamed from: f, reason: collision with root package name */
    public String f238919f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f238920g = new boolean[4];

    static {
        new cc();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public cc parseFrom(byte[] bArr) {
        return (cc) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cc)) {
            return false;
        }
        cc ccVar = (cc) fVar;
        return oy0.f.a(this.f238917d, ccVar.f238917d) && oy0.f.a(this.f238918e, ccVar.f238918e) && oy0.f.a(this.f238919f, ccVar.f238919f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new cc();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238920g;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f238917d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f238918e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f238919f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f238917d;
            if (str4 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str4);
            }
            String str5 = this.f238918e;
            if (str5 != null && zArr[2]) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f238919f;
            return (str6 == null || !zArr[3]) ? iJ : iJ + gl5.a.j(3, str6);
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
            this.f238917d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f238918e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f238919f = aVar3.k(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
