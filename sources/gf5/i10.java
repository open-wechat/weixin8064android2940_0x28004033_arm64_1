package gf5;

/* loaded from: classes2.dex */
public class i10 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240845d;

    /* renamed from: e, reason: collision with root package name */
    public h10 f240846e;

    /* renamed from: f, reason: collision with root package name */
    public String f240847f;

    /* renamed from: g, reason: collision with root package name */
    public String f240848g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f240849h = new boolean[5];

    static {
        new i10();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public i10 parseFrom(byte[] bArr) {
        return (i10) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i10)) {
            return false;
        }
        i10 i10Var = (i10) fVar;
        return oy0.f.a(this.f240845d, i10Var.f240845d) && oy0.f.a(this.f240846e, i10Var.f240846e) && oy0.f.a(this.f240847f, i10Var.f240847f) && oy0.f.a(this.f240848g, i10Var.f240848g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new i10();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        h10 h10Var;
        int iJ = 0;
        boolean[] zArr = this.f240849h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240845d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            h10 h10Var2 = this.f240846e;
            if (h10Var2 != null && zArr[2]) {
                aVar.e(2, h10Var2.f240508d);
            }
            String str2 = this.f240847f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f240848g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f240845d;
            if (str4 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str4);
            }
            h10 h10Var3 = this.f240846e;
            if (h10Var3 != null && zArr[2]) {
                iJ += gl5.a.e(2, h10Var3.f240508d);
            }
            String str5 = this.f240847f;
            if (str5 != null && zArr[3]) {
                iJ += gl5.a.j(3, str5);
            }
            String str6 = this.f240848g;
            return (str6 == null || !zArr[4]) ? iJ : iJ + gl5.a.j(4, str6);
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
            this.f240845d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                this.f240847f = aVar3.k(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.f240848g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        switch (aVar3.g(iIntValue)) {
            case 0:
                h10Var = h10.MMLISTEN_PLAY_QUALITY_UNKNOWN;
                break;
            case 1:
                h10Var = h10.MMLISTEN_PLAY_QUALITY_STANDARD;
                break;
            case 2:
                h10Var = h10.MMLISTEN_PLAY_QUALITY_HQ;
                break;
            case 3:
                h10Var = h10.MMLISTEN_PLAY_QUALITY_SQ;
                break;
            case 4:
                h10Var = h10.MMLISTEN_PLAY_QUALITY_HIRES;
                break;
            case 5:
                h10Var = h10.MMLISTEN_PLAY_QUALITY_TTS_HLS;
                break;
            case 6:
                h10Var = h10.MMLISTEN_PLAY_QUALITY_TTS_FULL;
                break;
            default:
                h10Var = null;
                break;
        }
        this.f240846e = h10Var;
        zArr[2] = true;
        return 0;
    }
}
