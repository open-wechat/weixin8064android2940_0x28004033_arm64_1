package wq4;

/* loaded from: classes2.dex */
public class ii extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f401597d;

    /* renamed from: e, reason: collision with root package name */
    public int f401598e;

    /* renamed from: f, reason: collision with root package name */
    public String f401599f;

    /* renamed from: g, reason: collision with root package name */
    public int f401600g;

    /* renamed from: h, reason: collision with root package name */
    public int f401601h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ii)) {
            return false;
        }
        ii iiVar = (ii) fVar;
        return oy0.f.a(this.f401597d, iiVar.f401597d) && oy0.f.a(Integer.valueOf(this.f401598e), Integer.valueOf(iiVar.f401598e)) && oy0.f.a(this.f401599f, iiVar.f401599f) && oy0.f.a(Integer.valueOf(this.f401600g), Integer.valueOf(iiVar.f401600g)) && oy0.f.a(Integer.valueOf(this.f401601h), Integer.valueOf(iiVar.f401601h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f401597d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f401598e);
            String str2 = this.f401599f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f401600g);
            aVar.e(5, this.f401601h);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f401597d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.f401598e);
            String str4 = this.f401599f;
            if (str4 != null) {
                iJ += gl5.a.j(3, str4);
            }
            return iJ + gl5.a.e(4, this.f401600g) + gl5.a.e(5, this.f401601h);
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
        ii iiVar = (ii) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            iiVar.f401597d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            iiVar.f401598e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            iiVar.f401599f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            iiVar.f401600g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        iiVar.f401601h = aVar3.g(iIntValue);
        return 0;
    }
}
