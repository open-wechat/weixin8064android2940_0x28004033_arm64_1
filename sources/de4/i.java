package de4;

/* loaded from: classes4.dex */
public class i extends com.tencent.mm.protobuf.f {

    /* renamed from: i, reason: collision with root package name */
    public static final i f210682i = new i();

    /* renamed from: d, reason: collision with root package name */
    public long f210683d;

    /* renamed from: e, reason: collision with root package name */
    public String f210684e;

    /* renamed from: f, reason: collision with root package name */
    public t f210685f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f210686g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean[] f210687h = new boolean[5];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i)) {
            return false;
        }
        i iVar = (i) fVar;
        return oy0.f.a(Long.valueOf(this.f210683d), Long.valueOf(iVar.f210683d)) && oy0.f.a(this.f210684e, iVar.f210684e) && oy0.f.a(this.f210685f, iVar.f210685f) && oy0.f.a(Boolean.valueOf(this.f210686g), Boolean.valueOf(iVar.f210686g));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new i();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f210687h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f210683d);
            }
            String str = this.f210684e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            t tVar = this.f210685f;
            if (tVar != null && zArr[3]) {
                aVar.e(3, tVar.f210766d);
            }
            if (zArr[4]) {
                aVar.a(4, this.f210686g);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = zArr[1] ? 0 + gl5.a.h(1, this.f210683d) : 0;
            String str2 = this.f210684e;
            if (str2 != null && zArr[2]) {
                iH += gl5.a.j(2, str2);
            }
            t tVar2 = this.f210685f;
            if (tVar2 != null && zArr[3]) {
                iH += gl5.a.e(3, tVar2.f210766d);
            }
            return zArr[4] ? iH + gl5.a.a(4, this.f210686g) : iH;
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
            this.f210683d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            this.f210684e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            this.f210685f = t.a(aVar3.g(iIntValue));
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f210686g = aVar3.c(iIntValue);
        zArr[4] = true;
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (i) super.parseFrom(bArr);
    }
}
