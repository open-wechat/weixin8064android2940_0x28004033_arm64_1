package gf5;

/* loaded from: classes2.dex */
public class vv extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f245612d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f245613e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f245614f;

    /* renamed from: g, reason: collision with root package name */
    public int f245615g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f245616h = new boolean[5];

    static {
        new vv();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public vv parseFrom(byte[] bArr) {
        return (vv) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vv)) {
            return false;
        }
        vv vvVar = (vv) fVar;
        return oy0.f.a(Boolean.valueOf(this.f245612d), Boolean.valueOf(vvVar.f245612d)) && oy0.f.a(Boolean.valueOf(this.f245613e), Boolean.valueOf(vvVar.f245613e)) && oy0.f.a(Boolean.valueOf(this.f245614f), Boolean.valueOf(vvVar.f245614f)) && oy0.f.a(Integer.valueOf(this.f245615g), Integer.valueOf(vvVar.f245615g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new vv();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245616h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f245612d);
            }
            if (zArr[2]) {
                aVar.a(2, this.f245613e);
            }
            if (zArr[3]) {
                aVar.a(3, this.f245614f);
            }
            if (zArr[4]) {
                aVar.e(4, this.f245615g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = zArr[1] ? 0 + gl5.a.a(1, this.f245612d) : 0;
            if (zArr[2]) {
                iA += gl5.a.a(2, this.f245613e);
            }
            if (zArr[3]) {
                iA += gl5.a.a(3, this.f245614f);
            }
            return zArr[4] ? iA + gl5.a.e(4, this.f245615g) : iA;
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
            this.f245612d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f245613e = aVar3.c(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f245614f = aVar3.c(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f245615g = aVar3.g(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
