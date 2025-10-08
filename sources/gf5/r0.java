package gf5;

/* loaded from: classes2.dex */
public class r0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f243845d;

    /* renamed from: e, reason: collision with root package name */
    public String f243846e;

    /* renamed from: f, reason: collision with root package name */
    public String f243847f;

    /* renamed from: g, reason: collision with root package name */
    public long f243848g;

    /* renamed from: h, reason: collision with root package name */
    public String f243849h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f243850i = new boolean[6];

    static {
        new r0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public r0 parseFrom(byte[] bArr) {
        return (r0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) fVar;
        return oy0.f.a(Integer.valueOf(this.f243845d), Integer.valueOf(r0Var.f243845d)) && oy0.f.a(this.f243846e, r0Var.f243846e) && oy0.f.a(this.f243847f, r0Var.f243847f) && oy0.f.a(Long.valueOf(this.f243848g), Long.valueOf(r0Var.f243848g)) && oy0.f.a(this.f243849h, r0Var.f243849h);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new r0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243850i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f243845d);
            }
            String str = this.f243846e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            String str2 = this.f243847f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            if (zArr[4]) {
                aVar.h(4, this.f243848g);
            }
            String str3 = this.f243849h;
            if (str3 != null && zArr[5]) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f243845d) : 0;
            String str4 = this.f243846e;
            if (str4 != null && zArr[2]) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f243847f;
            if (str5 != null && zArr[3]) {
                iE += gl5.a.j(3, str5);
            }
            if (zArr[4]) {
                iE += gl5.a.h(4, this.f243848g);
            }
            String str6 = this.f243849h;
            return (str6 == null || !zArr[5]) ? iE : iE + gl5.a.j(5, str6);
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
            this.f243845d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243846e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f243847f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f243848g = aVar3.i(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f243849h = aVar3.k(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
