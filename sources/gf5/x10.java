package gf5;

/* loaded from: classes2.dex */
public class x10 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f245971d;

    /* renamed from: e, reason: collision with root package name */
    public long f245972e;

    /* renamed from: f, reason: collision with root package name */
    public long f245973f;

    /* renamed from: g, reason: collision with root package name */
    public String f245974g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f245975h = new boolean[5];

    static {
        new x10();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public x10 parseFrom(byte[] bArr) {
        return (x10) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x10)) {
            return false;
        }
        x10 x10Var = (x10) fVar;
        return oy0.f.a(Integer.valueOf(this.f245971d), Integer.valueOf(x10Var.f245971d)) && oy0.f.a(Long.valueOf(this.f245972e), Long.valueOf(x10Var.f245972e)) && oy0.f.a(Long.valueOf(this.f245973f), Long.valueOf(x10Var.f245973f)) && oy0.f.a(this.f245974g, x10Var.f245974g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new x10();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245975h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f245971d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f245972e);
            }
            if (zArr[3]) {
                aVar.h(3, this.f245973f);
            }
            String str = this.f245974g;
            if (str != null && zArr[4]) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f245971d) : 0;
            if (zArr[2]) {
                iE += gl5.a.h(2, this.f245972e);
            }
            if (zArr[3]) {
                iE += gl5.a.h(3, this.f245973f);
            }
            String str2 = this.f245974g;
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
            this.f245971d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f245972e = aVar3.i(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f245973f = aVar3.i(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f245974g = aVar3.k(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
