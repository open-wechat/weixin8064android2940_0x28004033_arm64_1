package wq4;

/* loaded from: classes10.dex */
public class uy extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f412077d;

    /* renamed from: e */
    public String f412078e;

    /* renamed from: f */
    public String f412079f;

    /* renamed from: g */
    public String f412080g;

    /* renamed from: h */
    public int f412081h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uy)) {
            return false;
        }
        uy uyVar = (uy) fVar;
        return oy0.f.a(this.f412077d, uyVar.f412077d) && oy0.f.a(this.f412078e, uyVar.f412078e) && oy0.f.a(this.f412079f, uyVar.f412079f) && oy0.f.a(this.f412080g, uyVar.f412080g) && oy0.f.a(Integer.valueOf(this.f412081h), Integer.valueOf(uyVar.f412081h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f412077d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f412078e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f412079f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            String str4 = this.f412080g;
            if (str4 != null) {
                aVar.j(4, str4);
            }
            aVar.e(5, this.f412081h);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f412077d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f412078e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f412079f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            String str8 = this.f412080g;
            if (str8 != null) {
                iJ += gl5.a.j(4, str8);
            }
            return iJ + gl5.a.e(5, this.f412081h);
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
        uy uyVar = (uy) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            uyVar.f412077d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            uyVar.f412078e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            uyVar.f412079f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            uyVar.f412080g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        uyVar.f412081h = aVar3.g(iIntValue);
        return 0;
    }
}
