package gf5;

/* loaded from: classes2.dex */
public class o50 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f242918d;

    /* renamed from: e, reason: collision with root package name */
    public int f242919e;

    /* renamed from: f, reason: collision with root package name */
    public int f242920f;

    /* renamed from: g, reason: collision with root package name */
    public int f242921g;

    /* renamed from: h, reason: collision with root package name */
    public int f242922h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f242923i = new boolean[6];

    static {
        new o50();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public o50 parseFrom(byte[] bArr) {
        return (o50) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o50)) {
            return false;
        }
        o50 o50Var = (o50) fVar;
        return oy0.f.a(this.f242918d, o50Var.f242918d) && oy0.f.a(Integer.valueOf(this.f242919e), Integer.valueOf(o50Var.f242919e)) && oy0.f.a(Integer.valueOf(this.f242920f), Integer.valueOf(o50Var.f242920f)) && oy0.f.a(Integer.valueOf(this.f242921g), Integer.valueOf(o50Var.f242921g)) && oy0.f.a(Integer.valueOf(this.f242922h), Integer.valueOf(o50Var.f242922h));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new o50();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f242923i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f242918d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f242919e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f242920f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f242921g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f242922h);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f242918d;
            if (str2 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f242919e);
            }
            if (zArr[3]) {
                iE += gl5.a.e(3, this.f242920f);
            }
            if (zArr[4]) {
                iE += gl5.a.e(4, this.f242921g);
            }
            return zArr[5] ? iE + gl5.a.e(5, this.f242922h) : iE;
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
            this.f242918d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f242919e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f242920f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue == 4) {
            this.f242921g = aVar3.g(iIntValue);
            zArr[4] = true;
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        this.f242922h = aVar3.g(iIntValue);
        zArr[5] = true;
        return 0;
    }
}
