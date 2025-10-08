package qg1;

/* loaded from: classes2.dex */
public class h0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f336775d;

    /* renamed from: e, reason: collision with root package name */
    public long f336776e;

    /* renamed from: f, reason: collision with root package name */
    public String f336777f;

    /* renamed from: g, reason: collision with root package name */
    public int f336778g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) fVar;
        return oy0.f.a(Long.valueOf(this.f336775d), Long.valueOf(h0Var.f336775d)) && oy0.f.a(Long.valueOf(this.f336776e), Long.valueOf(h0Var.f336776e)) && oy0.f.a(this.f336777f, h0Var.f336777f) && oy0.f.a(Integer.valueOf(this.f336778g), Integer.valueOf(h0Var.f336778g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f336775d);
            aVar.h(2, this.f336776e);
            String str = this.f336777f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f336778g);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f336775d) + 0 + gl5.a.h(2, this.f336776e);
            String str2 = this.f336777f;
            if (str2 != null) {
                iH += gl5.a.j(3, str2);
            }
            return iH + gl5.a.e(4, this.f336778g);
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
        h0 h0Var = (h0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            h0Var.f336775d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            h0Var.f336776e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            h0Var.f336777f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        h0Var.f336778g = aVar3.g(iIntValue);
        return 0;
    }
}
