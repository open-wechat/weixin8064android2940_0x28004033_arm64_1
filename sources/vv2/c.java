package vv2;

/* loaded from: classes8.dex */
public class c extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f386301d;

    /* renamed from: e, reason: collision with root package name */
    public String f386302e;

    /* renamed from: f, reason: collision with root package name */
    public String f386303f;

    /* renamed from: g, reason: collision with root package name */
    public String f386304g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c)) {
            return false;
        }
        c cVar = (c) fVar;
        return oy0.f.a(this.f386301d, cVar.f386301d) && oy0.f.a(this.f386302e, cVar.f386302e) && oy0.f.a(this.f386303f, cVar.f386303f) && oy0.f.a(this.f386304g, cVar.f386304g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386301d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f386302e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f386303f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f386304g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f386301d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f386302e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f386303f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f386304g;
            return str8 != null ? iJ + gl5.a.j(4, str8) : iJ;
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
        c cVar = (c) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            cVar.f386301d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            cVar.f386302e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            cVar.f386303f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        cVar.f386304g = aVar3.k(iIntValue);
        return 0;
    }
}
