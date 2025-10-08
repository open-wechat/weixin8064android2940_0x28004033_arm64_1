package gf5;

/* loaded from: classes2.dex */
public class wj extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f245835d;

    /* renamed from: e, reason: collision with root package name */
    public String f245836e;

    /* renamed from: f, reason: collision with root package name */
    public int f245837f;

    /* renamed from: g, reason: collision with root package name */
    public long f245838g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f245839h = new boolean[5];

    static {
        new wj();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public wj parseFrom(byte[] bArr) {
        return (wj) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wj)) {
            return false;
        }
        wj wjVar = (wj) fVar;
        return oy0.f.a(Long.valueOf(this.f245835d), Long.valueOf(wjVar.f245835d)) && oy0.f.a(this.f245836e, wjVar.f245836e) && oy0.f.a(Integer.valueOf(this.f245837f), Integer.valueOf(wjVar.f245837f)) && oy0.f.a(Long.valueOf(this.f245838g), Long.valueOf(wjVar.f245838g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new wj();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f245839h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f245835d);
            }
            String str = this.f245836e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            if (zArr[3]) {
                aVar.e(3, this.f245837f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f245838g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f245835d) : 0;
            String str2 = this.f245836e;
            if (str2 != null && zArr[2]) {
                iH += gl5.a.j(2, str2);
            }
            if (zArr[3]) {
                iH += gl5.a.e(3, this.f245837f);
            }
            return zArr[4] ? iH + gl5.a.h(4, this.f245838g) : iH;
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
            this.f245835d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f245836e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f245837f = aVar3.g(iIntValue);
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f245838g = aVar3.i(iIntValue);
        zArr[4] = true;
        return 0;
    }
}
