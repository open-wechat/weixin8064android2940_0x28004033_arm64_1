package xq4;

/* loaded from: classes4.dex */
public class b extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f427079d;

    /* renamed from: e, reason: collision with root package name */
    public int f427080e;

    /* renamed from: f, reason: collision with root package name */
    public String f427081f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f427082g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f427083h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f427084i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b)) {
            return false;
        }
        b bVar = (b) fVar;
        return oy0.f.a(this.f427079d, bVar.f427079d) && oy0.f.a(Integer.valueOf(this.f427080e), Integer.valueOf(bVar.f427080e)) && oy0.f.a(this.f427081f, bVar.f427081f) && oy0.f.a(Boolean.valueOf(this.f427082g), Boolean.valueOf(bVar.f427082g)) && oy0.f.a(Boolean.valueOf(this.f427083h), Boolean.valueOf(bVar.f427083h)) && oy0.f.a(Boolean.valueOf(this.f427084i), Boolean.valueOf(bVar.f427084i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f427079d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f427080e);
            String str2 = this.f427081f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.a(5, this.f427082g);
            aVar.a(11, this.f427083h);
            aVar.a(12, this.f427084i);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f427079d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.f427080e);
            String str4 = this.f427081f;
            if (str4 != null) {
                iJ += gl5.a.j(3, str4);
            }
            return iJ + gl5.a.a(5, this.f427082g) + gl5.a.a(11, this.f427083h) + gl5.a.a(12, this.f427084i);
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
        b bVar = (b) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            bVar.f427079d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            bVar.f427080e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            bVar.f427081f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 5) {
            bVar.f427082g = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 11) {
            bVar.f427083h = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 12) {
            return -1;
        }
        bVar.f427084i = aVar3.c(iIntValue);
        return 0;
    }
}
