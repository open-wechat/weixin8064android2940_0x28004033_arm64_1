package gf5;

/* loaded from: classes2.dex */
public class jy extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f241459d;

    /* renamed from: e, reason: collision with root package name */
    public String f241460e;

    /* renamed from: f, reason: collision with root package name */
    public String f241461f;

    /* renamed from: g, reason: collision with root package name */
    public String f241462g;

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f241463h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f241464i = new boolean[6];

    static {
        new jy();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public jy parseFrom(byte[] bArr) {
        return (jy) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jy)) {
            return false;
        }
        jy jyVar = (jy) fVar;
        return oy0.f.a(Integer.valueOf(this.f241459d), Integer.valueOf(jyVar.f241459d)) && oy0.f.a(this.f241460e, jyVar.f241460e) && oy0.f.a(this.f241461f, jyVar.f241461f) && oy0.f.a(this.f241462g, jyVar.f241462g) && oy0.f.a(this.f241463h, jyVar.f241463h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new jy();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241464i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f241459d);
            }
            String str = this.f241460e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f241461f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            String str3 = this.f241462g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            com.tencent.mm.protobuf.g gVar = this.f241463h;
            if (gVar != null && zArr[5]) {
                aVar.b(5, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f241459d) : 0;
            String str4 = this.f241460e;
            if (str4 != null && zArr[2]) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f241461f;
            if (str5 != null && zArr[3]) {
                iE += gl5.a.j(3, str5);
            }
            String str6 = this.f241462g;
            if (str6 != null && zArr[4]) {
                iE += gl5.a.j(4, str6);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f241463h;
            return (gVar2 == null || !zArr[5]) ? iE : iE + gl5.a.b(5, gVar2);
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
            this.f241459d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f241460e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f241461f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f241462g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f241463h = aVar3.d(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
