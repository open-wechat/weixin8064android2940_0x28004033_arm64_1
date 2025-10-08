package wq4;

/* loaded from: classes4.dex */
public class cw6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f396838d;

    /* renamed from: e, reason: collision with root package name */
    public long f396839e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f396840f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cw6)) {
            return false;
        }
        cw6 cw6Var = (cw6) fVar;
        return oy0.f.a(this.f396838d, cw6Var.f396838d) && oy0.f.a(Long.valueOf(this.f396839e), Long.valueOf(cw6Var.f396839e)) && oy0.f.a(Boolean.valueOf(this.f396840f), Boolean.valueOf(cw6Var.f396840f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396838d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f396839e);
            aVar.a(3, this.f396840f);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f396838d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f396839e) + gl5.a.a(3, this.f396840f);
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
        cw6 cw6Var = (cw6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            cw6Var.f396838d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            cw6Var.f396839e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        cw6Var.f396840f = aVar3.c(iIntValue);
        return 0;
    }
}
