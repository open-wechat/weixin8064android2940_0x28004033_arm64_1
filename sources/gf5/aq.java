package gf5;

/* loaded from: classes2.dex */
public class aq extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public zp f238365d;

    /* renamed from: e, reason: collision with root package name */
    public String f238366e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f238367f = new boolean[3];

    static {
        new aq();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public aq parseFrom(byte[] bArr) {
        return (aq) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof aq)) {
            return false;
        }
        aq aqVar = (aq) fVar;
        return oy0.f.a(this.f238365d, aqVar.f238365d) && oy0.f.a(this.f238366e, aqVar.f238366e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new aq();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f238367f;
        int iE = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            zp zpVar = this.f238365d;
            if (zpVar != null && zArr[1]) {
                aVar.e(1, zpVar.f246731d);
            }
            String str = this.f238366e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            zp zpVar2 = this.f238365d;
            if (zpVar2 != null && zArr[1]) {
                iE = 0 + gl5.a.e(1, zpVar2.f246731d);
            }
            String str2 = this.f238366e;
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
            int iG = aVar3.g(iIntValue);
            this.f238365d = iG != 0 ? iG != 1 ? iG != 2 ? iG != 30000 ? null : zp.Invalid : zp.Origin : zp.English : zp.Chinese;
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f238366e = aVar3.k(iIntValue);
        zArr[2] = true;
        return 0;
    }
}
