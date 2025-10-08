package gf5;

/* loaded from: classes9.dex */
public class k extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f241467d;

    /* renamed from: e */
    public int f241468e;

    /* renamed from: f */
    public String f241469f;

    /* renamed from: g */
    public com.tencent.mm.protobuf.g f241470g;

    /* renamed from: h */
    public long f241471h;

    /* renamed from: i */
    public final boolean[] f241472i = new boolean[6];

    static {
        new k();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof k)) {
            return false;
        }
        k kVar = (k) fVar;
        return oy0.f.a(Integer.valueOf(this.f241467d), Integer.valueOf(kVar.f241467d)) && oy0.f.a(Integer.valueOf(this.f241468e), Integer.valueOf(kVar.f241468e)) && oy0.f.a(this.f241469f, kVar.f241469f) && oy0.f.a(this.f241470g, kVar.f241470g) && oy0.f.a(Long.valueOf(this.f241471h), Long.valueOf(kVar.f241471h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new k();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241472i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f241467d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f241468e);
            }
            String str = this.f241469f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f241470g;
            if (gVar != null && zArr[4]) {
                aVar.b(4, gVar);
            }
            if (zArr[5]) {
                aVar.h(5, this.f241471h);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f241467d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f241468e);
            }
            String str2 = this.f241469f;
            if (str2 != null && zArr[3]) {
                iE += gl5.a.j(3, str2);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f241470g;
            if (gVar2 != null && zArr[4]) {
                iE += gl5.a.b(4, gVar2);
            }
            return zArr[5] ? iE + gl5.a.h(5, this.f241471h) : iE;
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
            this.f241467d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f241468e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f241469f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f241470g = aVar3.d(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f241471h = aVar3.i(iIntValue);
        zArr[5] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (k) super.parseFrom(bArr);
    }
}
