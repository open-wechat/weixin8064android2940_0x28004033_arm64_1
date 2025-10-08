package com.tencent.mm.plugin.vqm;

/* loaded from: classes11.dex */
public class h extends com.tencent.mm.protobuf.f {

    /* renamed from: n, reason: collision with root package name */
    public static final h f167322n = new h();

    /* renamed from: d, reason: collision with root package name */
    public i f167323d;

    /* renamed from: e, reason: collision with root package name */
    public i f167324e;

    /* renamed from: f, reason: collision with root package name */
    public i f167325f;

    /* renamed from: g, reason: collision with root package name */
    public long f167326g;

    /* renamed from: h, reason: collision with root package name */
    public int f167327h;

    /* renamed from: i, reason: collision with root package name */
    public int f167328i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean[] f167329m = new boolean[7];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h)) {
            return false;
        }
        h hVar = (h) fVar;
        return oy0.f.a(this.f167323d, hVar.f167323d) && oy0.f.a(this.f167324e, hVar.f167324e) && oy0.f.a(this.f167325f, hVar.f167325f) && oy0.f.a(Long.valueOf(this.f167326g), Long.valueOf(hVar.f167326g)) && oy0.f.a(Integer.valueOf(this.f167327h), Integer.valueOf(hVar.f167327h)) && oy0.f.a(Integer.valueOf(this.f167328i), Integer.valueOf(hVar.f167328i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new h();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        int iE = 0;
        boolean[] zArr = this.f167329m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            i iVar = this.f167323d;
            if (iVar != null && zArr[1]) {
                aVar.e(1, iVar.f167335d);
            }
            i iVar2 = this.f167324e;
            if (iVar2 != null && zArr[2]) {
                aVar.e(2, iVar2.f167335d);
            }
            i iVar3 = this.f167325f;
            if (iVar3 != null && zArr[3]) {
                aVar.e(3, iVar3.f167335d);
            }
            if (zArr[4]) {
                aVar.h(4, this.f167326g);
            }
            if (zArr[5]) {
                aVar.e(5, this.f167327h);
            }
            if (zArr[6]) {
                aVar.e(6, this.f167328i);
            }
            return 0;
        }
        if (i16 == 1) {
            i iVar4 = this.f167323d;
            if (iVar4 != null && zArr[1]) {
                iE = 0 + gl5.a.e(1, iVar4.f167335d);
            }
            i iVar5 = this.f167324e;
            if (iVar5 != null && zArr[2]) {
                iE += gl5.a.e(2, iVar5.f167335d);
            }
            i iVar6 = this.f167325f;
            if (iVar6 != null && zArr[3]) {
                iE += gl5.a.e(3, iVar6.f167335d);
            }
            if (zArr[4]) {
                iE += gl5.a.h(4, this.f167326g);
            }
            if (zArr[5]) {
                iE += gl5.a.e(5, this.f167327h);
            }
            return zArr[6] ? iE + gl5.a.e(6, this.f167328i) : iE;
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
                this.f167323d = i.a(aVar3.g(iIntValue));
                zArr[1] = true;
                return 0;
            case 2:
                this.f167324e = i.a(aVar3.g(iIntValue));
                zArr[2] = true;
                return 0;
            case 3:
                this.f167325f = i.a(aVar3.g(iIntValue));
                zArr[3] = true;
                return 0;
            case 4:
                this.f167326g = aVar3.i(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f167327h = aVar3.g(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f167328i = aVar3.g(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (h) super.parseFrom(bArr);
    }
}
