package wq4;

/* loaded from: classes4.dex */
public class hh extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f400787d;

    /* renamed from: e, reason: collision with root package name */
    public int f400788e;

    /* renamed from: f, reason: collision with root package name */
    public String f400789f;

    /* renamed from: g, reason: collision with root package name */
    public int f400790g;

    /* renamed from: h, reason: collision with root package name */
    public int f400791h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hh)) {
            return false;
        }
        hh hhVar = (hh) fVar;
        return oy0.f.a(this.f400787d, hhVar.f400787d) && oy0.f.a(Integer.valueOf(this.f400788e), Integer.valueOf(hhVar.f400788e)) && oy0.f.a(this.f400789f, hhVar.f400789f) && oy0.f.a(Integer.valueOf(this.f400790g), Integer.valueOf(hhVar.f400790g)) && oy0.f.a(Integer.valueOf(this.f400791h), Integer.valueOf(hhVar.f400791h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400787d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f400788e);
            String str2 = this.f400789f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f400790g);
            aVar.e(5, this.f400791h);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f400787d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.f400788e);
            String str4 = this.f400789f;
            if (str4 != null) {
                iJ += gl5.a.j(3, str4);
            }
            return iJ + gl5.a.e(4, this.f400790g) + gl5.a.e(5, this.f400791h);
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
        hh hhVar = (hh) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            hhVar.f400787d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            hhVar.f400788e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            hhVar.f400789f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            hhVar.f400790g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        hhVar.f400791h = aVar3.g(iIntValue);
        return 0;
    }
}
