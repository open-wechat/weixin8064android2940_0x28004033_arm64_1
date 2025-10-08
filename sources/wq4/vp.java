package wq4;

/* loaded from: classes7.dex */
public class vp extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f412712d;

    /* renamed from: e, reason: collision with root package name */
    public long f412713e;

    /* renamed from: f, reason: collision with root package name */
    public long f412714f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f412715g;

    /* renamed from: h, reason: collision with root package name */
    public long f412716h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vp)) {
            return false;
        }
        vp vpVar = (vp) fVar;
        return oy0.f.a(this.f412712d, vpVar.f412712d) && oy0.f.a(Long.valueOf(this.f412713e), Long.valueOf(vpVar.f412713e)) && oy0.f.a(Long.valueOf(this.f412714f), Long.valueOf(vpVar.f412714f)) && oy0.f.a(Boolean.valueOf(this.f412715g), Boolean.valueOf(vpVar.f412715g)) && oy0.f.a(Long.valueOf(this.f412716h), Long.valueOf(vpVar.f412716h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            com.tencent.mm.protobuf.g gVar = this.f412712d;
            if (gVar != null) {
                aVar.b(1, gVar);
            }
            aVar.h(2, this.f412713e);
            aVar.h(3, this.f412714f);
            aVar.a(4, this.f412715g);
            aVar.h(5, this.f412716h);
            return 0;
        }
        if (i16 == 1) {
            com.tencent.mm.protobuf.g gVar2 = this.f412712d;
            return (gVar2 != null ? 0 + gl5.a.b(1, gVar2) : 0) + gl5.a.h(2, this.f412713e) + gl5.a.h(3, this.f412714f) + gl5.a.a(4, this.f412715g) + gl5.a.h(5, this.f412716h);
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
        vp vpVar = (vp) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            vpVar.f412712d = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            vpVar.f412713e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            vpVar.f412714f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            vpVar.f412715g = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        vpVar.f412716h = aVar3.i(iIntValue);
        return 0;
    }
}
