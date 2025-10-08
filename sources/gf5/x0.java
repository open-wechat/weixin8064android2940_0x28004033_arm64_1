package gf5;

/* loaded from: classes8.dex */
public class x0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f245961d;

    /* renamed from: e */
    public String f245962e;

    /* renamed from: f */
    public com.tencent.mm.protobuf.g f245963f;

    /* renamed from: g */
    public final boolean[] f245964g = new boolean[4];

    static {
        new x0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) fVar;
        return oy0.f.a(Long.valueOf(this.f245961d), Long.valueOf(x0Var.f245961d)) && oy0.f.a(this.f245962e, x0Var.f245962e) && oy0.f.a(this.f245963f, x0Var.f245963f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new x0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245964g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f245961d);
            }
            String str = this.f245962e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            com.tencent.mm.protobuf.g gVar = this.f245963f;
            if (gVar != null && zArr[3]) {
                aVar.b(3, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f245961d) : 0;
            String str2 = this.f245962e;
            if (str2 != null && zArr[2]) {
                iH += gl5.a.j(2, str2);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f245963f;
            return (gVar2 == null || !zArr[3]) ? iH : iH + gl5.a.b(3, gVar2);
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
            this.f245961d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f245962e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f245963f = aVar3.d(iIntValue);
        zArr[3] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (x0) super.parseFrom(bArr);
    }
}
