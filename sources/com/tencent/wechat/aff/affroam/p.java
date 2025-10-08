package com.tencent.wechat.aff.affroam;

/* loaded from: classes7.dex */
public class p extends com.tencent.mm.protobuf.f {

    /* renamed from: h, reason: collision with root package name */
    public static final p f202528h = new p();

    /* renamed from: d, reason: collision with root package name */
    public String f202529d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f202530e = "";

    /* renamed from: f, reason: collision with root package name */
    public w f202531f = w.AFFROAM_DEVICE_TYPE_UNKNOWN;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f202532g = com.tencent.mm.protobuf.g.f181695b;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof p)) {
            return false;
        }
        p pVar = (p) fVar;
        return oy0.f.a(this.f202529d, pVar.f202529d) && oy0.f.a(this.f202530e, pVar.f202530e) && oy0.f.a(this.f202531f, pVar.f202531f) && oy0.f.a(this.f202532g, pVar.f202532g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new p();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f202529d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f202530e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            w wVar = this.f202531f;
            if (wVar != null) {
                aVar.e(3, wVar.f202624d);
            }
            com.tencent.mm.protobuf.g gVar = this.f202532g;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f202529d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f202530e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            w wVar2 = this.f202531f;
            if (wVar2 != null) {
                iJ += gl5.a.e(3, wVar2.f202624d);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f202532g;
            return gVar2 != null ? iJ + gl5.a.b(4, gVar2) : iJ;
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
            this.f202529d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f202530e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            int iG = aVar3.g(iIntValue);
            this.f202531f = iG != 0 ? iG != 1 ? iG != 2 ? iG != 3 ? iG != 4 ? iG != 5 ? null : w.AFFROAM_DEVICE_TYPE_PORTABLE_DISK : w.AFFROAM_DEVICE_TYPE_MAC : w.AFFROAM_DEVICE_TYPE_WINDOWS : w.AFFROAM_DEVICE_TYPE_ICLOUD : w.AFFROAM_DEVICE_TYPE_NAS : w.AFFROAM_DEVICE_TYPE_UNKNOWN;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        this.f202532g = aVar3.d(iIntValue);
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (p) super.parseFrom(bArr);
    }
}
