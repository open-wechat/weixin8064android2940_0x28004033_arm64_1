package gf5;

/* loaded from: classes2.dex */
public class f60 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f239845d;

    /* renamed from: e, reason: collision with root package name */
    public String f239846e;

    /* renamed from: f, reason: collision with root package name */
    public int f239847f;

    /* renamed from: g, reason: collision with root package name */
    public String f239848g;

    /* renamed from: h, reason: collision with root package name */
    public int f239849h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f239850i = new boolean[6];

    static {
        new f60();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof f60)) {
            return false;
        }
        f60 f60Var = (f60) fVar;
        return oy0.f.a(this.f239845d, f60Var.f239845d) && oy0.f.a(this.f239846e, f60Var.f239846e) && oy0.f.a(Integer.valueOf(this.f239847f), Integer.valueOf(f60Var.f239847f)) && oy0.f.a(this.f239848g, f60Var.f239848g) && oy0.f.a(Integer.valueOf(this.f239849h), Integer.valueOf(f60Var.f239849h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new f60();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iJ = 0;
        boolean[] zArr = this.f239850i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f239845d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            String str2 = this.f239846e;
            if (str2 != null && zArr[2]) {
                aVar.j(2, str2);
            }
            if (zArr[3]) {
                aVar.e(3, this.f239847f);
            }
            String str3 = this.f239848g;
            if (str3 != null && zArr[4]) {
                aVar.j(4, str3);
            }
            if (zArr[5]) {
                aVar.e(5, this.f239849h);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f239845d;
            if (str4 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str4);
            }
            String str5 = this.f239846e;
            if (str5 != null && zArr[2]) {
                iJ += gl5.a.j(2, str5);
            }
            if (zArr[3]) {
                iJ += gl5.a.e(3, this.f239847f);
            }
            String str6 = this.f239848g;
            if (str6 != null && zArr[4]) {
                iJ += gl5.a.j(4, str6);
            }
            return zArr[5] ? iJ + gl5.a.e(5, this.f239849h) : iJ;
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
            this.f239845d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f239846e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f239847f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f239848g = aVar3.k(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f239849h = aVar3.g(iIntValue);
        zArr[5] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (f60) super.parseFrom(bArr);
    }
}
