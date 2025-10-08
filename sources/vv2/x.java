package vv2;

/* loaded from: classes8.dex */
public class x extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f386877d;

    /* renamed from: e */
    public String f386878e;

    /* renamed from: f */
    public String f386879f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x)) {
            return false;
        }
        x xVar = (x) fVar;
        return oy0.f.a(this.f386877d, xVar.f386877d) && oy0.f.a(this.f386878e, xVar.f386878e) && oy0.f.a(this.f386879f, xVar.f386879f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386877d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f386878e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f386879f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f386877d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f386878e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f386879f;
            return str6 != null ? iJ + gl5.a.j(3, str6) : iJ;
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
        x xVar = (x) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            xVar.f386877d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            xVar.f386878e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        xVar.f386879f = aVar3.k(iIntValue);
        return 0;
    }
}
