package wq4;

/* loaded from: classes7.dex */
public class ro4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f409203d;

    /* renamed from: e, reason: collision with root package name */
    public String f409204e;

    /* renamed from: f, reason: collision with root package name */
    public String f409205f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ro4)) {
            return false;
        }
        ro4 ro4Var = (ro4) fVar;
        return oy0.f.a(Integer.valueOf(this.f409203d), Integer.valueOf(ro4Var.f409203d)) && oy0.f.a(this.f409204e, ro4Var.f409204e) && oy0.f.a(this.f409205f, ro4Var.f409205f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f409203d);
            String str = this.f409204e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f409205f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f409203d) + 0;
            String str3 = this.f409204e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            String str4 = this.f409205f;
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
        ro4 ro4Var = (ro4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ro4Var.f409203d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ro4Var.f409204e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        ro4Var.f409205f = aVar3.k(iIntValue);
        return 0;
    }
}
