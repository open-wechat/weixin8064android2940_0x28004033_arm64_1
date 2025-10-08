package gf5;

/* loaded from: classes4.dex */
public class x1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f245968d;

    /* renamed from: e, reason: collision with root package name */
    public int f245969e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f245970f = new boolean[3];

    static {
        new x1();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public x1 parseFrom(byte[] bArr) {
        return (x1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x1)) {
            return false;
        }
        x1 x1Var = (x1) fVar;
        return oy0.f.a(Integer.valueOf(this.f245968d), Integer.valueOf(x1Var.f245968d)) && oy0.f.a(Integer.valueOf(this.f245969e), Integer.valueOf(x1Var.f245969e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new x1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245970f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f245968d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f245969e);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f245968d) : 0;
            return zArr[2] ? iE + gl5.a.e(2, this.f245969e) : iE;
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
            this.f245968d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f245969e = aVar3.g(iIntValue);
        zArr[2] = true;
        return 0;
    }
}
