package wq4;

/* loaded from: classes4.dex */
public class sr4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f410126d;

    /* renamed from: e, reason: collision with root package name */
    public String f410127e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sr4)) {
            return false;
        }
        sr4 sr4Var = (sr4) fVar;
        return oy0.f.a(Integer.valueOf(this.f410126d), Integer.valueOf(sr4Var.f410126d)) && oy0.f.a(this.f410127e, sr4Var.f410127e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f410126d);
            String str = this.f410127e;
            if (str != null) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f410126d) + 0;
            String str2 = this.f410127e;
            return str2 != null ? iE + gl5.a.j(2, str2) : iE;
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
        sr4 sr4Var = (sr4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            sr4Var.f410126d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        sr4Var.f410127e = aVar3.k(iIntValue);
        return 0;
    }
}
