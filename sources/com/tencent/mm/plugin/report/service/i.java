package com.tencent.mm.plugin.report.service;

/* loaded from: classes8.dex */
public class i extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f148944d;

    /* renamed from: e, reason: collision with root package name */
    public int f148945e;

    /* renamed from: f, reason: collision with root package name */
    public int f148946f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f148947g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f148948h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i)) {
            return false;
        }
        i iVar = (i) fVar;
        return oy0.f.a(Integer.valueOf(this.f148944d), Integer.valueOf(iVar.f148944d)) && oy0.f.a(Integer.valueOf(this.f148945e), Integer.valueOf(iVar.f148945e)) && oy0.f.a(Integer.valueOf(this.f148946f), Integer.valueOf(iVar.f148946f)) && oy0.f.a(Boolean.valueOf(this.f148947g), Boolean.valueOf(iVar.f148947g)) && oy0.f.a(Boolean.valueOf(this.f148948h), Boolean.valueOf(iVar.f148948h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f148944d);
            aVar.e(2, this.f148945e);
            aVar.e(3, this.f148946f);
            aVar.a(4, this.f148947g);
            aVar.a(5, this.f148948h);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f148944d) + 0 + gl5.a.e(2, this.f148945e) + gl5.a.e(3, this.f148946f) + gl5.a.a(4, this.f148947g) + gl5.a.a(5, this.f148948h);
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
        i iVar = (i) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            iVar.f148944d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            iVar.f148945e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            iVar.f148946f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            iVar.f148947g = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        iVar.f148948h = aVar3.c(iIntValue);
        return 0;
    }
}
