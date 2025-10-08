package gf5;

/* loaded from: classes9.dex */
public class oc0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f243008d;

    /* renamed from: e */
    public int f243009e;

    /* renamed from: f */
    public int f243010f;

    /* renamed from: g */
    public final boolean[] f243011g = new boolean[4];

    static {
        new oc0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public oc0 parseFrom(byte[] bArr) {
        return (oc0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oc0)) {
            return false;
        }
        oc0 oc0Var = (oc0) fVar;
        return oy0.f.a(Integer.valueOf(this.f243008d), Integer.valueOf(oc0Var.f243008d)) && oy0.f.a(Integer.valueOf(this.f243009e), Integer.valueOf(oc0Var.f243009e)) && oy0.f.a(Integer.valueOf(this.f243010f), Integer.valueOf(oc0Var.f243010f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new oc0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243011g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f243008d);
            }
            if (zArr[2]) {
                aVar.e(2, this.f243009e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f243010f);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f243008d) : 0;
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f243009e);
            }
            return zArr[3] ? iE + gl5.a.e(3, this.f243010f) : iE;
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
            this.f243008d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f243009e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f243010f = aVar3.g(iIntValue);
        zArr[3] = true;
        return 0;
    }
}
