package gf5;

/* loaded from: classes2.dex */
public class s70 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f244188d;

    /* renamed from: e, reason: collision with root package name */
    public long f244189e;

    /* renamed from: f, reason: collision with root package name */
    public String f244190f;

    /* renamed from: g, reason: collision with root package name */
    public long f244191g;

    /* renamed from: h, reason: collision with root package name */
    public String f244192h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f244193i = new boolean[6];

    static {
        new s70();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public s70 parseFrom(byte[] bArr) {
        return (s70) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s70)) {
            return false;
        }
        s70 s70Var = (s70) fVar;
        return oy0.f.a(Long.valueOf(this.f244188d), Long.valueOf(s70Var.f244188d)) && oy0.f.a(Long.valueOf(this.f244189e), Long.valueOf(s70Var.f244189e)) && oy0.f.a(this.f244190f, s70Var.f244190f) && oy0.f.a(Long.valueOf(this.f244191g), Long.valueOf(s70Var.f244191g)) && oy0.f.a(this.f244192h, s70Var.f244192h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new s70();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f244193i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f244188d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f244189e);
            }
            String str = this.f244190f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            if (zArr[4]) {
                aVar.h(4, this.f244191g);
            }
            String str2 = this.f244192h;
            if (str2 != null && zArr[5]) {
                aVar.j(5, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f244188d) : 0;
            if (zArr[2]) {
                iH += gl5.a.h(2, this.f244189e);
            }
            String str3 = this.f244190f;
            if (str3 != null && zArr[3]) {
                iH += gl5.a.j(3, str3);
            }
            if (zArr[4]) {
                iH += gl5.a.h(4, this.f244191g);
            }
            String str4 = this.f244192h;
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
            this.f244188d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244189e = aVar3.i(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f244190f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f244191g = aVar3.i(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f244192h = aVar3.k(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
