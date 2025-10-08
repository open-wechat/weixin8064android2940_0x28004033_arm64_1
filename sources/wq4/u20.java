package wq4;

/* loaded from: classes8.dex */
public class u20 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f411237d;

    /* renamed from: e */
    public boolean f411238e;

    /* renamed from: f */
    public int f411239f;

    /* renamed from: g */
    public int f411240g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u20)) {
            return false;
        }
        u20 u20Var = (u20) fVar;
        return oy0.f.a(Integer.valueOf(this.f411237d), Integer.valueOf(u20Var.f411237d)) && oy0.f.a(Boolean.valueOf(this.f411238e), Boolean.valueOf(u20Var.f411238e)) && oy0.f.a(Integer.valueOf(this.f411239f), Integer.valueOf(u20Var.f411239f)) && oy0.f.a(Integer.valueOf(this.f411240g), Integer.valueOf(u20Var.f411240g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f411237d);
            aVar.a(2, this.f411238e);
            aVar.e(3, this.f411239f);
            aVar.e(4, this.f411240g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f411237d) + 0 + gl5.a.a(2, this.f411238e) + gl5.a.e(3, this.f411239f) + gl5.a.e(4, this.f411240g);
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
        u20 u20Var = (u20) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            u20Var.f411237d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            u20Var.f411238e = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            u20Var.f411239f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        u20Var.f411240g = aVar3.g(iIntValue);
        return 0;
    }
}
