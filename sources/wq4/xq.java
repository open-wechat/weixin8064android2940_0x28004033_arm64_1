package wq4;

/* loaded from: classes9.dex */
public class xq extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f414545d;

    /* renamed from: e */
    public String f414546e;

    /* renamed from: f */
    public String f414547f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xq)) {
            return false;
        }
        xq xqVar = (xq) fVar;
        return oy0.f.a(Integer.valueOf(this.f414545d), Integer.valueOf(xqVar.f414545d)) && oy0.f.a(this.f414546e, xqVar.f414546e) && oy0.f.a(this.f414547f, xqVar.f414547f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f414545d);
            String str = this.f414546e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f414547f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f414545d) + 0;
            String str3 = this.f414546e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f414547f;
            return str4 != null ? iE + gl5.a.j(3, str4) : iE;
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
        xq xqVar = (xq) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            xqVar.f414545d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            xqVar.f414546e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        xqVar.f414547f = aVar3.k(iIntValue);
        return 0;
    }
}
