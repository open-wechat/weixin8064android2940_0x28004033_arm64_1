package wq4;

/* loaded from: classes3.dex */
public class aq3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f394999d;

    /* renamed from: e */
    public String f395000e;

    /* renamed from: f */
    public int f395001f;

    /* renamed from: g */
    public int f395002g;

    /* renamed from: h */
    public String f395003h;

    /* renamed from: i */
    public long f395004i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof aq3)) {
            return false;
        }
        aq3 aq3Var = (aq3) fVar;
        return oy0.f.a(this.f394999d, aq3Var.f394999d) && oy0.f.a(this.f395000e, aq3Var.f395000e) && oy0.f.a(Integer.valueOf(this.f395001f), Integer.valueOf(aq3Var.f395001f)) && oy0.f.a(Integer.valueOf(this.f395002g), Integer.valueOf(aq3Var.f395002g)) && oy0.f.a(this.f395003h, aq3Var.f395003h) && oy0.f.a(Long.valueOf(this.f395004i), Long.valueOf(aq3Var.f395004i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f394999d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f395000e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f395001f);
            aVar.e(4, this.f395002g);
            String str3 = this.f395003h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.h(99, this.f395004i);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f394999d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f395000e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            int iE = iJ + gl5.a.e(3, this.f395001f) + gl5.a.e(4, this.f395002g);
            String str6 = this.f395003h;
            if (str6 != null) {
                iE += gl5.a.j(5, str6);
            }
            return iE + gl5.a.h(99, this.f395004i);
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
        aq3 aq3Var = (aq3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            aq3Var.f394999d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            aq3Var.f395000e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            aq3Var.f395001f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            aq3Var.f395002g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 5) {
            aq3Var.f395003h = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 99) {
            return -1;
        }
        aq3Var.f395004i = aVar3.i(iIntValue);
        return 0;
    }
}
