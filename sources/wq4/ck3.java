package wq4;

/* loaded from: classes2.dex */
public class ck3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f396499d;

    /* renamed from: e */
    public int f396500e;

    /* renamed from: f */
    public boolean f396501f;

    /* renamed from: g */
    public boolean f396502g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ck3)) {
            return false;
        }
        ck3 ck3Var = (ck3) fVar;
        return oy0.f.a(Integer.valueOf(this.f396499d), Integer.valueOf(ck3Var.f396499d)) && oy0.f.a(Integer.valueOf(this.f396500e), Integer.valueOf(ck3Var.f396500e)) && oy0.f.a(Boolean.valueOf(this.f396501f), Boolean.valueOf(ck3Var.f396501f)) && oy0.f.a(Boolean.valueOf(this.f396502g), Boolean.valueOf(ck3Var.f396502g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f396499d);
            aVar.e(2, this.f396500e);
            aVar.a(3, this.f396501f);
            aVar.a(4, this.f396502g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f396499d) + 0 + gl5.a.e(2, this.f396500e) + gl5.a.a(3, this.f396501f) + gl5.a.a(4, this.f396502g);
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
        ck3 ck3Var = (ck3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ck3Var.f396499d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ck3Var.f396500e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ck3Var.f396501f = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        ck3Var.f396502g = aVar3.c(iIntValue);
        return 0;
    }
}
