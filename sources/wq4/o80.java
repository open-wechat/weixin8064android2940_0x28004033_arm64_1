package wq4;

/* loaded from: classes3.dex */
public class o80 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f406369d;

    /* renamed from: e, reason: collision with root package name */
    public int f406370e;

    /* renamed from: f, reason: collision with root package name */
    public String f406371f;

    /* renamed from: g, reason: collision with root package name */
    public int f406372g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o80)) {
            return false;
        }
        o80 o80Var = (o80) fVar;
        return oy0.f.a(Integer.valueOf(this.f406369d), Integer.valueOf(o80Var.f406369d)) && oy0.f.a(Integer.valueOf(this.f406370e), Integer.valueOf(o80Var.f406370e)) && oy0.f.a(this.f406371f, o80Var.f406371f) && oy0.f.a(Integer.valueOf(this.f406372g), Integer.valueOf(o80Var.f406372g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f406369d);
            aVar.e(2, this.f406370e);
            String str = this.f406371f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f406372g);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f406369d) + 0 + gl5.a.e(2, this.f406370e);
            String str2 = this.f406371f;
            if (str2 != null) {
                iE += gl5.a.j(3, str2);
            }
            return iE + gl5.a.e(4, this.f406372g);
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
        o80 o80Var = (o80) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            o80Var.f406369d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            o80Var.f406370e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            o80Var.f406371f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        o80Var.f406372g = aVar3.g(iIntValue);
        return 0;
    }
}
