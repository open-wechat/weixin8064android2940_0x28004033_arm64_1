package mv0;

/* loaded from: classes8.dex */
public class l extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f307261d;

    /* renamed from: e */
    public int f307262e;

    /* renamed from: f */
    public double f307263f;

    /* renamed from: g */
    public String f307264g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l)) {
            return false;
        }
        l lVar = (l) fVar;
        return oy0.f.a(Integer.valueOf(this.f307261d), Integer.valueOf(lVar.f307261d)) && oy0.f.a(Integer.valueOf(this.f307262e), Integer.valueOf(lVar.f307262e)) && oy0.f.a(Double.valueOf(this.f307263f), Double.valueOf(lVar.f307263f)) && oy0.f.a(this.f307264g, lVar.f307264g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f307261d);
            aVar.e(2, this.f307262e);
            aVar.c(3, this.f307263f);
            String str = this.f307264g;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f307261d) + 0 + gl5.a.e(2, this.f307262e) + gl5.a.c(3, this.f307263f);
            String str2 = this.f307264g;
            return str2 != null ? iE + gl5.a.j(4, str2) : iE;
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
        l lVar = (l) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            lVar.f307261d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            lVar.f307262e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            lVar.f307263f = aVar3.e(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        lVar.f307264g = aVar3.k(iIntValue);
        return 0;
    }
}
