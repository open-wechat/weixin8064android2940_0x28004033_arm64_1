package wq4;

/* loaded from: classes4.dex */
public class vt3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f412839d = -1;

    /* renamed from: e, reason: collision with root package name */
    public String f412840e;

    /* renamed from: f, reason: collision with root package name */
    public String f412841f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vt3)) {
            return false;
        }
        vt3 vt3Var = (vt3) fVar;
        return oy0.f.a(Integer.valueOf(this.f412839d), Integer.valueOf(vt3Var.f412839d)) && oy0.f.a(this.f412840e, vt3Var.f412840e) && oy0.f.a(this.f412841f, vt3Var.f412841f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f412839d);
            String str = this.f412840e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f412841f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f412839d) + 0;
            String str3 = this.f412840e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f412841f;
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
        vt3 vt3Var = (vt3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            vt3Var.f412839d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            vt3Var.f412840e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        vt3Var.f412841f = aVar3.k(iIntValue);
        return 0;
    }
}
