package gf5;

/* renamed from: gf5.if, reason: invalid class name */
/* loaded from: classes2.dex */
public class Cif extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f241007d;

    /* renamed from: e, reason: collision with root package name */
    public long f241008e;

    /* renamed from: f, reason: collision with root package name */
    public long f241009f;

    /* renamed from: g, reason: collision with root package name */
    public String f241010g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f241011h = new boolean[5];

    static {
        new Cif();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Cif parseFrom(byte[] bArr) {
        return (Cif) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof Cif)) {
            return false;
        }
        Cif cif = (Cif) fVar;
        return oy0.f.a(Integer.valueOf(this.f241007d), Integer.valueOf(cif.f241007d)) && oy0.f.a(Long.valueOf(this.f241008e), Long.valueOf(cif.f241008e)) && oy0.f.a(Long.valueOf(this.f241009f), Long.valueOf(cif.f241009f)) && oy0.f.a(this.f241010g, cif.f241010g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new Cif();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241011h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f241007d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f241008e);
            }
            if (zArr[3]) {
                aVar.h(3, this.f241009f);
            }
            String str = this.f241010g;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f241007d) : 0;
            if (zArr[2]) {
                iE += gl5.a.h(2, this.f241008e);
            }
            if (zArr[3]) {
                iE += gl5.a.h(3, this.f241009f);
            }
            String str2 = this.f241010g;
            return (str2 == null || !zArr[4]) ? iE : iE + gl5.a.j(4, str2);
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
            this.f241007d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f241008e = aVar3.i(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f241009f = aVar3.i(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f241010g = aVar3.k(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
