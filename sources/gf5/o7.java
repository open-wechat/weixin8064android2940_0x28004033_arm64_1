package gf5;

/* loaded from: classes4.dex */
public class o7 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f242931d;

    /* renamed from: e, reason: collision with root package name */
    public String f242932e;

    /* renamed from: f, reason: collision with root package name */
    public int f242933f;

    /* renamed from: g, reason: collision with root package name */
    public int f242934g;

    /* renamed from: h, reason: collision with root package name */
    public String f242935h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f242936i = new boolean[7];

    static {
        new o7();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public o7 parseFrom(byte[] bArr) {
        return (o7) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o7)) {
            return false;
        }
        o7 o7Var = (o7) fVar;
        return oy0.f.a(this.f242931d, o7Var.f242931d) && oy0.f.a(this.f242932e, o7Var.f242932e) && oy0.f.a(Integer.valueOf(this.f242933f), Integer.valueOf(o7Var.f242933f)) && oy0.f.a(Integer.valueOf(this.f242934g), Integer.valueOf(o7Var.f242934g)) && oy0.f.a(this.f242935h, o7Var.f242935h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new o7();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f242936i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f242931d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f242932e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.e(3, this.f242933f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f242934g);
            }
            String str3 = this.f242935h;
            if (str3 != null && zArr[6]) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f242931d;
            if (str4 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str4);
            }
            String str5 = this.f242932e;
            if (str5 != null && zArr[2]) {
                iE += gl5.a.j(2, str5);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f242933f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f242934g);
            }
            String str6 = this.f242935h;
            return (str6 == null || !zArr[6]) ? iE : iE + gl5.a.j(6, str6);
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
            this.f242931d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f242932e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f242933f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f242934g = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 6) {
            return -1;
        }
        this.f242935h = aVar3.k(iIntValue);
        zArr[6] = true;
        return 0;
    }
}
