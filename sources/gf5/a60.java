package gf5;

/* loaded from: classes4.dex */
public class a60 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f238162d;

    /* renamed from: e, reason: collision with root package name */
    public String f238163e;

    /* renamed from: f, reason: collision with root package name */
    public int f238164f;

    /* renamed from: g, reason: collision with root package name */
    public String f238165g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f238166h = new boolean[5];

    static {
        new a60();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public a60 parseFrom(byte[] bArr) {
        return (a60) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a60)) {
            return false;
        }
        a60 a60Var = (a60) fVar;
        return oy0.f.a(this.f238162d, a60Var.f238162d) && oy0.f.a(this.f238163e, a60Var.f238163e) && oy0.f.a(Integer.valueOf(this.f238164f), Integer.valueOf(a60Var.f238164f)) && oy0.f.a(this.f238165g, a60Var.f238165g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new a60();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f238166h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f238162d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f238163e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.e(3, this.f238164f);
            }
            String str3 = this.f238165g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f238162d;
            if (str4 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str4);
            }
            String str5 = this.f238163e;
            if (str5 != null && zArr[2]) {
                iE += gl5.a.j(2, str5);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f238164f);
            }
            String str6 = this.f238165g;
            return (str6 == null || !zArr[4]) ? iE : iE + gl5.a.j(4, str6);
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
            this.f238162d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f238163e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f238164f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f238165g = aVar3.k(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
