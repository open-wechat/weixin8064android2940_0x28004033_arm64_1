package vv2;

/* loaded from: classes8.dex */
public class q1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f386693d;

    /* renamed from: e, reason: collision with root package name */
    public long f386694e;

    /* renamed from: f, reason: collision with root package name */
    public long f386695f;

    /* renamed from: g, reason: collision with root package name */
    public long f386696g;

    /* renamed from: h, reason: collision with root package name */
    public long f386697h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q1)) {
            return false;
        }
        q1 q1Var = (q1) fVar;
        return oy0.f.a(Long.valueOf(this.f386693d), Long.valueOf(q1Var.f386693d)) && oy0.f.a(Long.valueOf(this.f386694e), Long.valueOf(q1Var.f386694e)) && oy0.f.a(Long.valueOf(this.f386695f), Long.valueOf(q1Var.f386695f)) && oy0.f.a(Long.valueOf(this.f386696g), Long.valueOf(q1Var.f386696g)) && oy0.f.a(Long.valueOf(this.f386697h), Long.valueOf(q1Var.f386697h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f386693d);
            aVar.h(2, this.f386694e);
            aVar.h(3, this.f386695f);
            aVar.h(4, this.f386696g);
            aVar.h(5, this.f386697h);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f386693d) + 0 + gl5.a.h(2, this.f386694e) + gl5.a.h(3, this.f386695f) + gl5.a.h(4, this.f386696g) + gl5.a.h(5, this.f386697h);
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
        q1 q1Var = (q1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            q1Var.f386693d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            q1Var.f386694e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            q1Var.f386695f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            q1Var.f386696g = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        q1Var.f386697h = aVar3.i(iIntValue);
        return 0;
    }
}
