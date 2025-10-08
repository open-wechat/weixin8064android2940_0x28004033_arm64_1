package wq4;

/* loaded from: classes7.dex */
public class xs extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f414604d;

    /* renamed from: e, reason: collision with root package name */
    public int f414605e;

    /* renamed from: f, reason: collision with root package name */
    public String f414606f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xs)) {
            return false;
        }
        xs xsVar = (xs) fVar;
        return oy0.f.a(Integer.valueOf(this.f414604d), Integer.valueOf(xsVar.f414604d)) && oy0.f.a(Integer.valueOf(this.f414605e), Integer.valueOf(xsVar.f414605e)) && oy0.f.a(this.f414606f, xsVar.f414606f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f414604d);
            aVar.e(2, this.f414605e);
            String str = this.f414606f;
            if (str != null) {
                aVar.j(3, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f414604d) + 0 + gl5.a.e(2, this.f414605e);
            String str2 = this.f414606f;
            return str2 != null ? iE + gl5.a.j(3, str2) : iE;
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
        xs xsVar = (xs) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            xsVar.f414604d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            xsVar.f414605e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        xsVar.f414606f = aVar3.k(iIntValue);
        return 0;
    }
}
