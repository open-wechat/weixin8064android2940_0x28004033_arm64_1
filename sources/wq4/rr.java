package wq4;

/* loaded from: classes13.dex */
public class rr extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f409229d;

    /* renamed from: e */
    public String f409230e;

    /* renamed from: f */
    public String f409231f;

    /* renamed from: g */
    public int f409232g;

    /* renamed from: h */
    public int f409233h;

    /* renamed from: i */
    public String f409234i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rr)) {
            return false;
        }
        rr rrVar = (rr) fVar;
        return oy0.f.a(Integer.valueOf(this.f409229d), Integer.valueOf(rrVar.f409229d)) && oy0.f.a(this.f409230e, rrVar.f409230e) && oy0.f.a(this.f409231f, rrVar.f409231f) && oy0.f.a(Integer.valueOf(this.f409232g), Integer.valueOf(rrVar.f409232g)) && oy0.f.a(Integer.valueOf(this.f409233h), Integer.valueOf(rrVar.f409233h)) && oy0.f.a(this.f409234i, rrVar.f409234i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f409229d);
            String str = this.f409230e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f409231f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f409232g);
            aVar.e(5, this.f409233h);
            String str3 = this.f409234i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f409229d) + 0;
            String str4 = this.f409230e;
            if (str4 != null) {
                iE += gl5.a.j(2, str4);
            }
            String str5 = this.f409231f;
            if (str5 != null) {
                iE += gl5.a.j(3, str5);
            }
            int iE2 = iE + gl5.a.e(4, this.f409232g) + gl5.a.e(5, this.f409233h);
            String str6 = this.f409234i;
            return str6 != null ? iE2 + gl5.a.j(6, str6) : iE2;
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
        rr rrVar = (rr) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                rrVar.f409229d = aVar3.g(iIntValue);
                return 0;
            case 2:
                rrVar.f409230e = aVar3.k(iIntValue);
                return 0;
            case 3:
                rrVar.f409231f = aVar3.k(iIntValue);
                return 0;
            case 4:
                rrVar.f409232g = aVar3.g(iIntValue);
                return 0;
            case 5:
                rrVar.f409233h = aVar3.g(iIntValue);
                return 0;
            case 6:
                rrVar.f409234i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
