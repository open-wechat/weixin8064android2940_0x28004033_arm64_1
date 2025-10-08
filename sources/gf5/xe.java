package gf5;

/* loaded from: classes2.dex */
public class xe extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f246133d;

    /* renamed from: e, reason: collision with root package name */
    public String f246134e;

    /* renamed from: f, reason: collision with root package name */
    public String f246135f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f246136g;

    /* renamed from: h, reason: collision with root package name */
    public int f246137h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f246138i = new boolean[6];

    static {
        new xe();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public xe parseFrom(byte[] bArr) {
        return (xe) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xe)) {
            return false;
        }
        xe xeVar = (xe) fVar;
        return oy0.f.a(this.f246133d, xeVar.f246133d) && oy0.f.a(this.f246134e, xeVar.f246134e) && oy0.f.a(this.f246135f, xeVar.f246135f) && oy0.f.a(Boolean.valueOf(this.f246136g), Boolean.valueOf(xeVar.f246136g)) && oy0.f.a(Integer.valueOf(this.f246137h), Integer.valueOf(xeVar.f246137h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new xe();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iA = 0;
        boolean[] zArr = this.f246138i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f246133d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f246134e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f246135f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            if (zArr[4]) {
                aVar.a(4, this.f246136g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f246137h);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f246133d;
            if (str4 != null && zArr[1]) {
                iA = 0 + gl5.a.j(1, str4);
            }
            String str5 = this.f246134e;
            if (str5 != null && zArr[2]) {
                iA += gl5.a.j(2, str5);
            }
            String str6 = this.f246135f;
            if (str6 != null && zArr[3]) {
                iA += gl5.a.j(3, str6);
            }
            if (zArr[4]) {
                iA += gl5.a.a(4, this.f246136g);
            }
            return zArr[5] ? iA + gl5.a.e(5, this.f246137h) : iA;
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
            this.f246133d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f246134e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f246135f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f246136g = aVar3.c(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f246137h = aVar3.g(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
