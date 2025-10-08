package wq4;

/* loaded from: classes2.dex */
public class la extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public float f403883d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f403884e;

    /* renamed from: f, reason: collision with root package name */
    public float f403885f;

    /* renamed from: g, reason: collision with root package name */
    public float f403886g;

    /* renamed from: h, reason: collision with root package name */
    public long f403887h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof la)) {
            return false;
        }
        la laVar = (la) fVar;
        return oy0.f.a(Float.valueOf(this.f403883d), Float.valueOf(laVar.f403883d)) && oy0.f.a(this.f403884e, laVar.f403884e) && oy0.f.a(Float.valueOf(this.f403885f), Float.valueOf(laVar.f403885f)) && oy0.f.a(Float.valueOf(this.f403886g), Float.valueOf(laVar.f403886g)) && oy0.f.a(Long.valueOf(this.f403887h), Long.valueOf(laVar.f403887h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.d(1, this.f403883d);
            com.tencent.mm.protobuf.g gVar = this.f403884e;
            if (gVar != null) {
                aVar.b(2, gVar);
            }
            aVar.d(3, this.f403885f);
            aVar.d(4, this.f403886g);
            aVar.h(5, this.f403887h);
            return 0;
        }
        if (i16 == 1) {
            int iD = gl5.a.d(1, this.f403883d) + 0;
            com.tencent.mm.protobuf.g gVar2 = this.f403884e;
            if (gVar2 != null) {
                iD += gl5.a.b(2, gVar2);
            }
            return iD + gl5.a.d(3, this.f403885f) + gl5.a.d(4, this.f403886g) + gl5.a.h(5, this.f403887h);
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
        la laVar = (la) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            laVar.f403883d = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            laVar.f403884e = aVar3.d(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            laVar.f403885f = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            laVar.f403886g = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        laVar.f403887h = aVar3.i(iIntValue);
        return 0;
    }
}
