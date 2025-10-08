package com.tencent.mm.plugin.vqm;

/* loaded from: classes2.dex */
public class y extends com.tencent.mm.protobuf.f {

    /* renamed from: n, reason: collision with root package name */
    public static final y f167504n = new y();

    /* renamed from: d, reason: collision with root package name */
    public long f167505d;

    /* renamed from: e, reason: collision with root package name */
    public long f167506e;

    /* renamed from: f, reason: collision with root package name */
    public int f167507f;

    /* renamed from: g, reason: collision with root package name */
    public long f167508g;

    /* renamed from: h, reason: collision with root package name */
    public long f167509h;

    /* renamed from: i, reason: collision with root package name */
    public int f167510i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f167511m = new boolean[7];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y)) {
            return false;
        }
        y yVar = (y) fVar;
        return oy0.f.a(Long.valueOf(this.f167505d), Long.valueOf(yVar.f167505d)) && oy0.f.a(Long.valueOf(this.f167506e), Long.valueOf(yVar.f167506e)) && oy0.f.a(Integer.valueOf(this.f167507f), Integer.valueOf(yVar.f167507f)) && oy0.f.a(Long.valueOf(this.f167508g), Long.valueOf(yVar.f167508g)) && oy0.f.a(Long.valueOf(this.f167509h), Long.valueOf(yVar.f167509h)) && oy0.f.a(Integer.valueOf(this.f167510i), Integer.valueOf(yVar.f167510i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new y();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f167511m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f167505d);
            }
            if (zArr[2]) {
                aVar.h(2, this.f167506e);
            }
            if (zArr[3]) {
                aVar.e(3, this.f167507f);
            }
            if (zArr[4]) {
                aVar.h(4, this.f167508g);
            }
            if (zArr[5]) {
                aVar.h(5, this.f167509h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f167510i);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f167505d) : 0;
            if (zArr[2]) {
                iH += gl5.a.h(2, this.f167506e);
            }
            if (zArr[3]) {
                iH += gl5.a.e(3, this.f167507f);
            }
            if (zArr[4]) {
                iH += gl5.a.h(4, this.f167508g);
            }
            if (zArr[5]) {
                iH += gl5.a.h(5, this.f167509h);
            }
            return zArr[6] ? iH + gl5.a.e(6, this.f167510i) : iH;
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
        switch (iIntValue) {
            case 1:
                this.f167505d = aVar3.i(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f167506e = aVar3.i(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f167507f = aVar3.g(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f167508g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f167509h = aVar3.i(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f167510i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (y) super.parseFrom(bArr);
    }
}
