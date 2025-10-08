package com.tencent.mm.plugin.voipmp.platform;

/* loaded from: classes11.dex */
public class b extends com.tencent.mm.protobuf.f {

    /* renamed from: n */
    public static final b f167260n = new b();

    /* renamed from: d */
    public float f167261d;

    /* renamed from: e */
    public boolean f167262e;

    /* renamed from: f */
    public float f167263f;

    /* renamed from: g */
    public boolean f167264g;

    /* renamed from: h */
    public float f167265h;

    /* renamed from: i */
    public float f167266i;

    /* renamed from: m */
    public final boolean[] f167267m = new boolean[7];

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b)) {
            return false;
        }
        b bVar = (b) fVar;
        return oy0.f.a(Float.valueOf(this.f167261d), Float.valueOf(bVar.f167261d)) && oy0.f.a(Boolean.valueOf(this.f167262e), Boolean.valueOf(bVar.f167262e)) && oy0.f.a(Float.valueOf(this.f167263f), Float.valueOf(bVar.f167263f)) && oy0.f.a(Boolean.valueOf(this.f167264g), Boolean.valueOf(bVar.f167264g)) && oy0.f.a(Float.valueOf(this.f167265h), Float.valueOf(bVar.f167265h)) && oy0.f.a(Float.valueOf(this.f167266i), Float.valueOf(bVar.f167266i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new b();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f167267m;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.d(1, this.f167261d);
            }
            if (zArr[2]) {
                aVar.a(2, this.f167262e);
            }
            if (zArr[3]) {
                aVar.d(3, this.f167263f);
            }
            if (zArr[4]) {
                aVar.a(4, this.f167264g);
            }
            if (zArr[5]) {
                aVar.d(5, this.f167265h);
            }
            if (zArr[6]) {
                aVar.d(6, this.f167266i);
            }
            return 0;
        }
        if (i16 == 1) {
            int iD = zArr[1] ? 0 + gl5.a.d(1, this.f167261d) : 0;
            if (zArr[2]) {
                iD += gl5.a.a(2, this.f167262e);
            }
            if (zArr[3]) {
                iD += gl5.a.d(3, this.f167263f);
            }
            if (zArr[4]) {
                iD += gl5.a.a(4, this.f167264g);
            }
            if (zArr[5]) {
                iD += gl5.a.d(5, this.f167265h);
            }
            return zArr[6] ? iD + gl5.a.d(6, this.f167266i) : iD;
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
                this.f167261d = aVar3.f(iIntValue);
                zArr[1] = true;
                return 0;
            case 2:
                this.f167262e = aVar3.c(iIntValue);
                zArr[2] = true;
                return 0;
            case 3:
                this.f167263f = aVar3.f(iIntValue);
                zArr[3] = true;
                return 0;
            case 4:
                this.f167264g = aVar3.c(iIntValue);
                zArr[4] = true;
                return 0;
            case 5:
                this.f167265h = aVar3.f(iIntValue);
                zArr[5] = true;
                return 0;
            case 6:
                this.f167266i = aVar3.f(iIntValue);
                zArr[6] = true;
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (b) super.parseFrom(bArr);
    }
}
