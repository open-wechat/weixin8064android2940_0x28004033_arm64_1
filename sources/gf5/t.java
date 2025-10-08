package gf5;

/* loaded from: classes7.dex */
public class t extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244440d;

    /* renamed from: e, reason: collision with root package name */
    public long f244441e;

    /* renamed from: f, reason: collision with root package name */
    public long f244442f;

    /* renamed from: g, reason: collision with root package name */
    public long f244443g;

    /* renamed from: h, reason: collision with root package name */
    public String f244444h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f244445i = new boolean[6];

    static {
        new t();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t)) {
            return false;
        }
        t tVar = (t) fVar;
        return oy0.f.a(this.f244440d, tVar.f244440d) && oy0.f.a(Long.valueOf(this.f244441e), Long.valueOf(tVar.f244441e)) && oy0.f.a(Long.valueOf(this.f244442f), Long.valueOf(tVar.f244442f)) && oy0.f.a(Long.valueOf(this.f244443g), Long.valueOf(tVar.f244443g)) && oy0.f.a(this.f244444h, tVar.f244444h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new t();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iH = 0;
        boolean[] zArr = this.f244445i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244440d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.h(2, this.f244441e);
            }
            if (zArr[3]) {
                aVar.h(3, this.f244442f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f244443g);
            }
            String str2 = this.f244444h;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f244440d;
            if (str3 != null && zArr[1]) {
                iH = 0 + gl5.a.j(1, str3);
            }
            if (zArr[2]) {
                iH += gl5.a.h(2, this.f244441e);
            }
            if (zArr[3]) {
                iH += gl5.a.h(3, this.f244442f);
            }
            if (zArr[4]) {
                iH += gl5.a.h(4, this.f244443g);
            }
            String str4 = this.f244444h;
            return (str4 == null || !zArr[5]) ? iH : iH + gl5.a.j(5, str4);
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
            this.f244440d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244441e = aVar3.i(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f244442f = aVar3.i(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f244443g = aVar3.i(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f244444h = aVar3.k(iIntValue);
        zArr[5] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (t) super.parseFrom(bArr);
    }
}
