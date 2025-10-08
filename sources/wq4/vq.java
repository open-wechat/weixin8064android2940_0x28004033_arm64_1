package wq4;

/* loaded from: classes7.dex */
public class vq extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f412730d;

    /* renamed from: e */
    public String f412731e;

    /* renamed from: f */
    public int f412732f;

    /* renamed from: g */
    public int f412733g;

    /* renamed from: h */
    public String f412734h;

    /* renamed from: i */
    public String f412735i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vq)) {
            return false;
        }
        vq vqVar = (vq) fVar;
        return oy0.f.a(this.f412730d, vqVar.f412730d) && oy0.f.a(this.f412731e, vqVar.f412731e) && oy0.f.a(Integer.valueOf(this.f412732f), Integer.valueOf(vqVar.f412732f)) && oy0.f.a(Integer.valueOf(this.f412733g), Integer.valueOf(vqVar.f412733g)) && oy0.f.a(this.f412734h, vqVar.f412734h) && oy0.f.a(this.f412735i, vqVar.f412735i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f412730d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f412731e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f412732f);
            aVar.e(4, this.f412733g);
            String str3 = this.f412734h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f412735i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f412730d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f412731e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            int iE = iJ + gl5.a.e(3, this.f412732f) + gl5.a.e(4, this.f412733g);
            String str7 = this.f412734h;
            if (str7 != null) {
                iE += gl5.a.j(5, str7);
            }
            String str8 = this.f412735i;
            return str8 != null ? iE + gl5.a.j(6, str8) : iE;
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
        vq vqVar = (vq) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                vqVar.f412730d = aVar3.k(iIntValue);
                return 0;
            case 2:
                vqVar.f412731e = aVar3.k(iIntValue);
                return 0;
            case 3:
                vqVar.f412732f = aVar3.g(iIntValue);
                return 0;
            case 4:
                vqVar.f412733g = aVar3.g(iIntValue);
                return 0;
            case 5:
                vqVar.f412734h = aVar3.k(iIntValue);
                return 0;
            case 6:
                vqVar.f412735i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
