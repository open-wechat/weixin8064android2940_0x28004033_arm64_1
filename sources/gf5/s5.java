package gf5;

/* loaded from: classes7.dex */
public class s5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f244160d;

    /* renamed from: e, reason: collision with root package name */
    public String f244161e;

    /* renamed from: f, reason: collision with root package name */
    public String f244162f;

    /* renamed from: g, reason: collision with root package name */
    public String f244163g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f244164h = new boolean[5];

    static {
        new s5();
    }

    public String b() {
        return this.f244164h[3] ? this.f244162f : "";
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public s5 parseFrom(byte[] bArr) {
        return (s5) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s5)) {
            return false;
        }
        s5 s5Var = (s5) fVar;
        return oy0.f.a(this.f244160d, s5Var.f244160d) && oy0.f.a(this.f244161e, s5Var.f244161e) && oy0.f.a(this.f244162f, s5Var.f244162f) && oy0.f.a(this.f244163g, s5Var.f244163g);
    }

    public String getAppid() {
        return this.f244164h[1] ? this.f244160d : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new s5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f244164h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f244160d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f244161e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            String str3 = this.f244162f;
            if (str3 != null && zArr[3]) {
                aVar.j(3, str3);
            }
            String str4 = this.f244163g;
            if (str4 != null && zArr[4]) {
                aVar.j(4, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f244160d;
            if (str5 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str5);
            }
            String str6 = this.f244161e;
            if (str6 != null && zArr[2]) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f244162f;
            if (str7 != null && zArr[3]) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f244163g;
            return (str8 == null || !zArr[4]) ? iJ : iJ + gl5.a.j(4, str8);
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
            this.f244160d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f244161e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f244162f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f244163g = aVar3.k(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
