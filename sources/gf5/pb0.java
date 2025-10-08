package gf5;

/* loaded from: classes4.dex */
public class pb0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public double f243336d;

    /* renamed from: e */
    public double f243337e;

    /* renamed from: f */
    public String f243338f;

    /* renamed from: g */
    public String f243339g;

    /* renamed from: h */
    public final boolean[] f243340h = new boolean[5];

    static {
        new pb0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pb0)) {
            return false;
        }
        pb0 pb0Var = (pb0) fVar;
        return oy0.f.a(Double.valueOf(this.f243336d), Double.valueOf(pb0Var.f243336d)) && oy0.f.a(Double.valueOf(this.f243337e), Double.valueOf(pb0Var.f243337e)) && oy0.f.a(this.f243338f, pb0Var.f243338f) && oy0.f.a(this.f243339g, pb0Var.f243339g);
    }

    public String getText() {
        return this.f243340h[3] ? this.f243338f : "";
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new pb0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243340h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.c(1, this.f243336d);
            }
            if (zArr[2]) {
                aVar.c(2, this.f243337e);
            }
            String str = this.f243338f;
            if (str != null && zArr[3]) {
                aVar.j(3, str);
            }
            String str2 = this.f243339g;
            if (str2 != null && zArr[4]) {
                aVar.j(4, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iC = zArr[1] ? 0 + gl5.a.c(1, this.f243336d) : 0;
            if (zArr[2]) {
                iC += gl5.a.c(2, this.f243337e);
            }
            String str3 = this.f243338f;
            if (str3 != null && zArr[3]) {
                iC += gl5.a.j(3, str3);
            }
            String str4 = this.f243339g;
            return (str4 == null || !zArr[4]) ? iC : iC + gl5.a.j(4, str4);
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
            this.f243336d = aVar3.e(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243337e = aVar3.e(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f243338f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f243339g = aVar3.k(iIntValue);
        zArr[4] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (pb0) super.parseFrom(bArr);
    }
}
