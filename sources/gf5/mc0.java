package gf5;

/* loaded from: classes9.dex */
public class mc0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public float f242300d;

    /* renamed from: e, reason: collision with root package name */
    public float f242301e;

    /* renamed from: f, reason: collision with root package name */
    public float f242302f;

    /* renamed from: g, reason: collision with root package name */
    public float f242303g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f242304h = new boolean[5];

    static {
        new mc0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public mc0 parseFrom(byte[] bArr) {
        return (mc0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mc0)) {
            return false;
        }
        mc0 mc0Var = (mc0) fVar;
        return oy0.f.a(Float.valueOf(this.f242300d), Float.valueOf(mc0Var.f242300d)) && oy0.f.a(Float.valueOf(this.f242301e), Float.valueOf(mc0Var.f242301e)) && oy0.f.a(Float.valueOf(this.f242302f), Float.valueOf(mc0Var.f242302f)) && oy0.f.a(Float.valueOf(this.f242303g), Float.valueOf(mc0Var.f242303g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new mc0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242304h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.d(1, this.f242300d);
            }
            if (zArr[2]) {
                aVar.d(2, this.f242301e);
            }
            if (zArr[3]) {
                aVar.d(3, this.f242302f);
            }
            if (zArr[4]) {
                aVar.d(4, this.f242303g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iD = zArr[1] ? 0 + gl5.a.d(1, this.f242300d) : 0;
            if (zArr[2]) {
                iD += gl5.a.d(2, this.f242301e);
            }
            if (zArr[3]) {
                iD += gl5.a.d(3, this.f242302f);
            }
            return zArr[4] ? iD + gl5.a.d(4, this.f242303g) : iD;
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
            this.f242300d = aVar3.f(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f242301e = aVar3.f(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f242302f = aVar3.f(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f242303g = aVar3.f(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
