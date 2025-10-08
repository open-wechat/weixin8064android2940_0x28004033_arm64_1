package wq4;

/* loaded from: classes4.dex */
public class ol6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f406662d;

    /* renamed from: e, reason: collision with root package name */
    public String f406663e;

    /* renamed from: f, reason: collision with root package name */
    public long f406664f;

    /* renamed from: g, reason: collision with root package name */
    public long f406665g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ol6)) {
            return false;
        }
        ol6 ol6Var = (ol6) fVar;
        return oy0.f.a(Integer.valueOf(this.f406662d), Integer.valueOf(ol6Var.f406662d)) && oy0.f.a(this.f406663e, ol6Var.f406663e) && oy0.f.a(Long.valueOf(this.f406664f), Long.valueOf(ol6Var.f406664f)) && oy0.f.a(Long.valueOf(this.f406665g), Long.valueOf(ol6Var.f406665g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f406662d);
            String str = this.f406663e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.f406664f);
            aVar.h(4, this.f406665g);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f406662d) + 0;
            String str2 = this.f406663e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.h(3, this.f406664f) + gl5.a.h(4, this.f406665g);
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
        ol6 ol6Var = (ol6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            ol6Var.f406662d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            ol6Var.f406663e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ol6Var.f406664f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        ol6Var.f406665g = aVar3.i(iIntValue);
        return 0;
    }
}
