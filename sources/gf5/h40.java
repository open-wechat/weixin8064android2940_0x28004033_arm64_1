package gf5;

/* loaded from: classes4.dex */
public class h40 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f240553d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f240554e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f240555f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f240556g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f240557h = new boolean[5];

    static {
        new h40();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public h40 parseFrom(byte[] bArr) {
        return (h40) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h40)) {
            return false;
        }
        h40 h40Var = (h40) fVar;
        return oy0.f.a(Integer.valueOf(this.f240553d), Integer.valueOf(h40Var.f240553d)) && oy0.f.a(this.f240554e, h40Var.f240554e) && oy0.f.a(this.f240555f, h40Var.f240555f) && oy0.f.a(this.f240556g, h40Var.f240556g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new h40();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f240557h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f240553d);
            }
            com.tencent.mm.protobuf.g gVar = this.f240554e;
            if (gVar != null && zArr[2]) {
                aVar.b(2, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f240555f;
            if (gVar2 != null && zArr[3]) {
                aVar.b(3, gVar2);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f240556g;
            if (gVar3 != null && zArr[4]) {
                aVar.b(4, gVar3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f240553d) : 0;
            com.tencent.mm.protobuf.g gVar4 = this.f240554e;
            if (gVar4 != null && zArr[2]) {
                iE += gl5.a.b(2, gVar4);
            }
            com.tencent.mm.protobuf.g gVar5 = this.f240555f;
            if (gVar5 != null && zArr[3]) {
                iE += gl5.a.b(3, gVar5);
            }
            com.tencent.mm.protobuf.g gVar6 = this.f240556g;
            return (gVar6 == null || !zArr[4]) ? iE : iE + gl5.a.b(4, gVar6);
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
            this.f240553d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f240554e = aVar3.d(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f240555f = aVar3.d(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f240556g = aVar3.d(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
