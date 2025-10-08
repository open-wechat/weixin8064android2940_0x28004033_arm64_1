package wq4;

/* loaded from: classes4.dex */
public class nh extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public float f405650d;

    /* renamed from: e */
    public float f405651e;

    /* renamed from: f */
    public float f405652f;

    /* renamed from: g */
    public boolean f405653g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nh)) {
            return false;
        }
        nh nhVar = (nh) fVar;
        return oy0.f.a(Float.valueOf(this.f405650d), Float.valueOf(nhVar.f405650d)) && oy0.f.a(Float.valueOf(this.f405651e), Float.valueOf(nhVar.f405651e)) && oy0.f.a(Float.valueOf(this.f405652f), Float.valueOf(nhVar.f405652f)) && oy0.f.a(Boolean.valueOf(this.f405653g), Boolean.valueOf(nhVar.f405653g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.d(1, this.f405650d);
            aVar.d(2, this.f405651e);
            aVar.d(3, this.f405652f);
            aVar.a(4, this.f405653g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.d(1, this.f405650d) + 0 + gl5.a.d(2, this.f405651e) + gl5.a.d(3, this.f405652f) + gl5.a.a(4, this.f405653g);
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
        nh nhVar = (nh) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            nhVar.f405650d = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            nhVar.f405651e = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            nhVar.f405652f = aVar3.f(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        nhVar.f405653g = aVar3.c(iIntValue);
        return 0;
    }
}
