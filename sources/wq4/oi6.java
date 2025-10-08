package wq4;

/* loaded from: classes3.dex */
public class oi6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f406589d;

    /* renamed from: e */
    public String f406590e;

    /* renamed from: f */
    public int f406591f;

    /* renamed from: g */
    public int f406592g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oi6)) {
            return false;
        }
        oi6 oi6Var = (oi6) fVar;
        return oy0.f.a(this.f406589d, oi6Var.f406589d) && oy0.f.a(this.f406590e, oi6Var.f406590e) && oy0.f.a(Integer.valueOf(this.f406591f), Integer.valueOf(oi6Var.f406591f)) && oy0.f.a(Integer.valueOf(this.f406592g), Integer.valueOf(oi6Var.f406592g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f406589d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f406590e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f406591f);
            aVar.e(4, this.f406592g);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f406589d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f406590e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f406591f) + gl5.a.e(4, this.f406592g);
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
        oi6 oi6Var = (oi6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            oi6Var.f406589d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            oi6Var.f406590e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            oi6Var.f406591f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        oi6Var.f406592g = aVar3.g(iIntValue);
        return 0;
    }
}
