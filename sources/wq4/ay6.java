package wq4;

/* loaded from: classes7.dex */
public class ay6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f395171d;

    /* renamed from: e, reason: collision with root package name */
    public int f395172e;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ay6)) {
            return false;
        }
        ay6 ay6Var = (ay6) fVar;
        return oy0.f.a(this.f395171d, ay6Var.f395171d) && oy0.f.a(Integer.valueOf(this.f395172e), Integer.valueOf(ay6Var.f395172e));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f395171d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f395172e);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f395171d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f395172e);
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
        ay6 ay6Var = (ay6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ay6Var.f395171d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        ay6Var.f395172e = aVar3.g(iIntValue);
        return 0;
    }
}
