package gf5;

/* loaded from: classes2.dex */
public class ue extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f245033d;

    /* renamed from: e, reason: collision with root package name */
    public String f245034e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f245035f = new boolean[3];

    static {
        new ue();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ue parseFrom(byte[] bArr) {
        return (ue) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ue)) {
            return false;
        }
        ue ueVar = (ue) fVar;
        return oy0.f.a(Integer.valueOf(this.f245033d), Integer.valueOf(ueVar.f245033d)) && oy0.f.a(this.f245034e, ueVar.f245034e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ue();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245035f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f245033d);
            }
            String str = this.f245034e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = zArr[1] ? 0 + gl5.a.e(1, this.f245033d) : 0;
            String str2 = this.f245034e;
            return (str2 == null || !zArr[2]) ? iE : iE + gl5.a.j(2, str2);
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
            this.f245033d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        this.f245034e = aVar3.k(iIntValue);
        zArr[2] = true;
        return 0;
    }
}
