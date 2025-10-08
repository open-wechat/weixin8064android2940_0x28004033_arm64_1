package gf5;

/* loaded from: classes2.dex */
public class sf extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f244253d;

    /* renamed from: e, reason: collision with root package name */
    public float f244254e;

    /* renamed from: f, reason: collision with root package name */
    public int f244255f;

    /* renamed from: g, reason: collision with root package name */
    public int f244256g;

    /* renamed from: h, reason: collision with root package name */
    public float f244257h;

    /* renamed from: i, reason: collision with root package name */
    public int f244258i;

    /* renamed from: m, reason: collision with root package name */
    public int f244259m;

    /* renamed from: n, reason: collision with root package name */
    public long f244260n;

    /* renamed from: o, reason: collision with root package name */
    public String f244261o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean[] f244262p = new boolean[22];

    static {
        new sf();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public sf parseFrom(byte[] bArr) {
        return (sf) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sf)) {
            return false;
        }
        sf sfVar = (sf) fVar;
        return oy0.f.a(Integer.valueOf(this.f244253d), Integer.valueOf(sfVar.f244253d)) && oy0.f.a(Float.valueOf(this.f244254e), Float.valueOf(sfVar.f244254e)) && oy0.f.a(Integer.valueOf(this.f244255f), Integer.valueOf(sfVar.f244255f)) && oy0.f.a(Integer.valueOf(this.f244256g), Integer.valueOf(sfVar.f244256g)) && oy0.f.a(Float.valueOf(this.f244257h), Float.valueOf(sfVar.f244257h)) && oy0.f.a(Integer.valueOf(this.f244258i), Integer.valueOf(sfVar.f244258i)) && oy0.f.a(Integer.valueOf(this.f244259m), Integer.valueOf(sfVar.f244259m)) && oy0.f.a(Long.valueOf(this.f244260n), Long.valueOf(sfVar.f244260n)) && oy0.f.a(this.f244261o, sfVar.f244261o);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new sf();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244262p;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f244253d);
            }
            if (zArr[2]) {
                aVar.d(2, this.f244254e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f244255f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f244256g);
            }
            if (zArr[5]) {
                aVar.d(5, this.f244257h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f244258i);
            }
            if (zArr[7]) {
                aVar.e(7, this.f244259m);
            }
            if (zArr[11]) {
                aVar.h(11, this.f244260n);
            }
            String str = this.f244261o;
            if (str != null && zArr[21]) {
                aVar.j(21, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f244253d) : 0;
            if (zArr[2]) {
                iE += gl5.a.d(2, this.f244254e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f244255f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f244256g);
            }
            if (zArr[5]) {
                iE += gl5.a.d(5, this.f244257h);
            }
            if (zArr[6]) {
                iE += gl5.a.e(6, this.f244258i);
            }
            if (zArr[7]) {
                iE += gl5.a.e(7, this.f244259m);
            }
            if (zArr[11]) {
                iE += gl5.a.h(11, this.f244260n);
            }
            String str2 = this.f244261o;
            return (str2 == null || !zArr[21]) ? iE : iE + gl5.a.j(21, str2);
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
        if (iIntValue == 11) {
            this.f244260n = aVar3.i(iIntValue);
            zArr[11] = true;
            return 0;
        }
        if (iIntValue == 21) {
            this.f244261o = aVar3.k(iIntValue);
            zArr[21] = true;
            return 0;
        }
        switch (iIntValue) {
            case 1:
                this.f244253d = aVar3.g(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f244254e = aVar3.f(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f244255f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f244256g = aVar3.g(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f244257h = aVar3.f(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f244258i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            case 7:
                this.f244259m = aVar3.g(iIntValue);
                zArr[7] = true;
                return 0;
            default:
                return -1;
        }
    }
}
