package wq4;

/* loaded from: classes2.dex */
public class rx4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f409380d;

    /* renamed from: e, reason: collision with root package name */
    public String f409381e;

    /* renamed from: f, reason: collision with root package name */
    public int f409382f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rx4)) {
            return false;
        }
        rx4 rx4Var = (rx4) fVar;
        return oy0.f.a(this.f409380d, rx4Var.f409380d) && oy0.f.a(this.f409381e, rx4Var.f409381e) && oy0.f.a(Integer.valueOf(this.f409382f), Integer.valueOf(rx4Var.f409382f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f409380d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f409381e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f409382f);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f409380d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f409381e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f409382f);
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
        rx4 rx4Var = (rx4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            rx4Var.f409380d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            rx4Var.f409381e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        rx4Var.f409382f = aVar3.g(iIntValue);
        return 0;
    }
}
