package gf5;

/* loaded from: classes14.dex */
public class df extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public cf f239323d;

    /* renamed from: e, reason: collision with root package name */
    public String f239324e;

    /* renamed from: f, reason: collision with root package name */
    public int f239325f;

    /* renamed from: g, reason: collision with root package name */
    public String f239326g;

    /* renamed from: h, reason: collision with root package name */
    public String f239327h;

    /* renamed from: i, reason: collision with root package name */
    public int f239328i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f239329m = new boolean[7];

    static {
        new df();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public df parseFrom(byte[] bArr) {
        return (df) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof df)) {
            return false;
        }
        df dfVar = (df) fVar;
        return oy0.f.a(this.f239323d, dfVar.f239323d) && oy0.f.a(this.f239324e, dfVar.f239324e) && oy0.f.a(Integer.valueOf(this.f239325f), Integer.valueOf(dfVar.f239325f)) && oy0.f.a(this.f239326g, dfVar.f239326g) && oy0.f.a(this.f239327h, dfVar.f239327h) && oy0.f.a(Integer.valueOf(this.f239328i), Integer.valueOf(dfVar.f239328i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new df();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        cf cfVar;
        int iJ = 0;
        boolean[] zArr = this.f239329m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            cf cfVar2 = this.f239323d;
            if (cfVar2 != null && zArr[1]) {
                aVar.e(1, cfVar2.f238988d);
            }
            String str = this.f239324e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.e(3, this.f239325f);
            }
            String str2 = this.f239326g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            String str3 = this.f239327h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            if (zArr[6]) {
                aVar.e(6, this.f239328i);
            }
            return 0;
        }
        if (i16 == 1) {
            cf cfVar3 = this.f239323d;
            if (cfVar3 != null && zArr[1]) {
                iJ = 0 + gl5.a.e(1, cfVar3.f238988d);
            }
            String str4 = this.f239324e;
            if (str4 != null && zArr[2]) {
                iJ += gl5.a.j(2, str4);
            }
            if (zArr[3]) {
                iJ += gl5.a.e(3, this.f239325f);
            }
            String str5 = this.f239326g;
            if (str5 != null && zArr[4]) {
                iJ += gl5.a.j(4, str5);
            }
            String str6 = this.f239327h;
            if (str6 != null && zArr[5]) {
                iJ += gl5.a.j(5, str6);
            }
            return zArr[6] ? iJ + gl5.a.e(6, this.f239328i) : iJ;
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
                switch (aVar3.g(iIntValue)) {
                    case 0:
                        cfVar = cf.Unknown;
                        break;
                    case 1:
                        cfVar = cf.Reward;
                        break;
                    case 2:
                        cfVar = cf.GlobalReward;
                        break;
                    case 3:
                        cfVar = cf.GameRank;
                        break;
                    case 4:
                        cfVar = cf.Intimacy;
                        break;
                    case 5:
                        cfVar = cf.Role;
                        break;
                    case 6:
                        cfVar = cf.GameEsport;
                        break;
                    case 7:
                        cfVar = cf.Concert;
                        break;
                    case 8:
                        cfVar = cf.Invisiable;
                        break;
                    case 9:
                        cfVar = cf.Member;
                        break;
                    case 10:
                        cfVar = cf.Mysterious;
                        break;
                    case 11:
                        cfVar = cf.GloryList;
                        break;
                    case 12:
                        cfVar = cf.SuperFans;
                        break;
                    case 13:
                        cfVar = cf.PayCnt;
                        break;
                    case 14:
                        cfVar = cf.OrdinaryBuyer;
                        break;
                    case 15:
                        cfVar = cf.Follower;
                        break;
                    case 16:
                        cfVar = cf.FrequentWatch;
                        break;
                    case 17:
                        cfVar = cf.SeniorBuyer;
                        break;
                    case 18:
                        cfVar = cf.Anonymity;
                        break;
                    case 19:
                        cfVar = cf.Location;
                        break;
                    default:
                        cfVar = null;
                        break;
                }
                this.f239323d = cfVar;
                zArr[1] = true;
                return 0;
            case 2:
                this.f239324e = aVar3.k(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f239325f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f239326g = aVar3.k(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f239327h = aVar3.k(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f239328i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }
}
