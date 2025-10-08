package of3;

/* loaded from: classes8.dex */
public class h extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f319341d;

    /* renamed from: e */
    public String f319342e;

    /* renamed from: f */
    public boolean f319343f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h)) {
            return false;
        }
        h hVar = (h) fVar;
        return oy0.f.a(this.f319341d, hVar.f319341d) && oy0.f.a(this.f319342e, hVar.f319342e) && oy0.f.a(Boolean.valueOf(this.f319343f), Boolean.valueOf(hVar.f319343f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f319341d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f319342e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.a(3, this.f319343f);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f319341d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f319342e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.a(3, this.f319343f);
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
        h hVar = (h) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            hVar.f319341d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            hVar.f319342e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        hVar.f319343f = aVar3.c(iIntValue);
        return 0;
    }
}
