package gf5;

/* loaded from: classes9.dex */
public class d20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public c20 f239177d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f239178e;

    /* renamed from: f, reason: collision with root package name */
    public int f239179f;

    /* renamed from: g, reason: collision with root package name */
    public int f239180g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f239181h = new boolean[5];

    static {
        new d20();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public d20 parseFrom(byte[] bArr) {
        return (d20) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d20)) {
            return false;
        }
        d20 d20Var = (d20) fVar;
        return oy0.f.a(this.f239177d, d20Var.f239177d) && oy0.f.a(this.f239178e, d20Var.f239178e) && oy0.f.a(Integer.valueOf(this.f239179f), Integer.valueOf(d20Var.f239179f)) && oy0.f.a(Integer.valueOf(this.f239180g), Integer.valueOf(d20Var.f239180g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new d20();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        c20 c20Var;
        int iE = 0;
        boolean[] zArr = this.f239181h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            c20 c20Var2 = this.f239177d;
            if (c20Var2 != null && zArr[1]) {
                aVar.e(1, c20Var2.f238769d);
            }
            com.tencent.mm.protobuf.g gVar = this.f239178e;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            if (zArr[3]) {
                aVar.e(3, this.f239179f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f239180g);
            }
            return 0;
        }
        if (i16 == 1) {
            c20 c20Var3 = this.f239177d;
            if (c20Var3 != null && zArr[1]) {
                iE = 0 + gl5.a.e(1, c20Var3.f238769d);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f239178e;
            if (gVar2 != null && zArr[2]) {
                iE += gl5.a.b(2, gVar2);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f239179f);
            }
            return zArr[4] ? iE + gl5.a.e(4, this.f239180g) : iE;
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
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                this.f239178e = aVar3.d(iIntValue);
                zArr[2] = true;
                return 0;
            }
            if (iIntValue == 3) {
                this.f239179f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            this.f239180g = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        switch (aVar3.g(iIntValue)) {
            case 0:
                c20Var = c20.kUnknown;
                break;
            case 1:
                c20Var = c20.kMusicDiscoverPreLoad;
                break;
            case 2:
                c20Var = c20.kAudioDiscoverInsertion;
                break;
            case 3:
                c20Var = c20.kMusicRecentList;
                break;
            case 4:
                c20Var = c20.kMusicCategoryPreLoad;
                break;
            case 5:
                c20Var = c20.kMusicClientInsertion;
                break;
            case 6:
                c20Var = c20.kMusicClientInsertionSyncRecentList;
                break;
            case 7:
                c20Var = c20.kMusicRefreshDiscoverLine;
                break;
            default:
                c20Var = null;
                break;
        }
        this.f239177d = c20Var;
        zArr[1] = true;
        return 0;
    }
}
