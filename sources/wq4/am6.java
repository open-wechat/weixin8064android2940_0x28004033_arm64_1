package wq4;

/* loaded from: classes2.dex */
public class am6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f394903d;

    /* renamed from: e, reason: collision with root package name */
    public String f394904e;

    /* renamed from: f, reason: collision with root package name */
    public String f394905f;

    /* renamed from: g, reason: collision with root package name */
    public int f394906g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof am6)) {
            return false;
        }
        am6 am6Var = (am6) fVar;
        return oy0.f.a(this.f394903d, am6Var.f394903d) && oy0.f.a(this.f394904e, am6Var.f394904e) && oy0.f.a(this.f394905f, am6Var.f394905f) && oy0.f.a(Integer.valueOf(this.f394906g), Integer.valueOf(am6Var.f394906g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f394903d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f394904e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f394905f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f394906g);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f394903d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f394904e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f394905f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.e(4, this.f394906g);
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
        am6 am6Var = (am6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            am6Var.f394903d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            am6Var.f394904e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            am6Var.f394905f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        am6Var.f394906g = aVar3.g(iIntValue);
        return 0;
    }
}
