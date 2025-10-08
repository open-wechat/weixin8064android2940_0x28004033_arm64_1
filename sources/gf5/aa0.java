package gf5;

/* loaded from: classes2.dex */
public class aa0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f238234d;

    /* renamed from: e, reason: collision with root package name */
    public String f238235e;

    /* renamed from: f, reason: collision with root package name */
    public String f238236f;

    /* renamed from: g, reason: collision with root package name */
    public int f238237g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f238238h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f238239i = new boolean[6];

    static {
        new aa0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public aa0 parseFrom(byte[] bArr) {
        return (aa0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof aa0)) {
            return false;
        }
        aa0 aa0Var = (aa0) fVar;
        return oy0.f.a(this.f238234d, aa0Var.f238234d) && oy0.f.a(this.f238235e, aa0Var.f238235e) && oy0.f.a(this.f238236f, aa0Var.f238236f) && oy0.f.a(Integer.valueOf(this.f238237g), Integer.valueOf(aa0Var.f238237g)) && oy0.f.a(Boolean.valueOf(this.f238238h), Boolean.valueOf(aa0Var.f238238h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new aa0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f238239i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f238234d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f238235e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f238236f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            if (zArr[4]) {
                aVar.e(4, this.f238237g);
            }
            if (zArr[5]) {
                aVar.a(5, this.f238238h);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f238234d;
            if (str4 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str4);
            }
            String str5 = this.f238235e;
            if (str5 != null && zArr[2]) {
                iE += gl5.a.j(2, str5);
            }
            String str6 = this.f238236f;
            if (str6 != null && zArr[3]) {
                iE += gl5.a.j(3, str6);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f238237g);
            }
            return zArr[5] ? iE + gl5.a.a(5, this.f238238h) : iE;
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
            this.f238234d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f238235e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f238236f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f238237g = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f238238h = aVar3.c(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
