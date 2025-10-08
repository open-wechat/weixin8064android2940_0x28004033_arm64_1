package gf5;

/* loaded from: classes2.dex */
public class zc0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f246633d;

    /* renamed from: e */
    public int f246634e;

    /* renamed from: f */
    public boolean f246635f;

    /* renamed from: g */
    public final boolean[] f246636g = new boolean[4];

    static {
        new zc0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zc0)) {
            return false;
        }
        zc0 zc0Var = (zc0) fVar;
        return oy0.f.a(this.f246633d, zc0Var.f246633d) && oy0.f.a(Integer.valueOf(this.f246634e), Integer.valueOf(zc0Var.f246634e)) && oy0.f.a(Boolean.valueOf(this.f246635f), Boolean.valueOf(zc0Var.f246635f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new zc0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246636g;
        int iE = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f246633d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            if (zArr[2]) {
                aVar.e(2, this.f246634e);
            }
            if (zArr[3]) {
                aVar.a(3, this.f246635f);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f246633d;
            if (str2 != null && zArr[1]) {
                iE = 0 + gl5.a.j(1, str2);
            }
            if (zArr[2]) {
                iE += gl5.a.e(2, this.f246634e);
            }
            return zArr[3] ? iE + gl5.a.a(3, this.f246635f) : iE;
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
            this.f246633d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f246634e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f246635f = aVar3.c(iIntValue);
        zArr[3] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (zc0) super.parseFrom(bArr);
    }
}
