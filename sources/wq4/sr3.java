package wq4;

/* loaded from: classes2.dex */
public class sr3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f410122d;

    /* renamed from: e, reason: collision with root package name */
    public int f410123e;

    /* renamed from: f, reason: collision with root package name */
    public int f410124f;

    /* renamed from: g, reason: collision with root package name */
    public int f410125g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sr3)) {
            return false;
        }
        sr3 sr3Var = (sr3) fVar;
        return oy0.f.a(Integer.valueOf(this.f410122d), Integer.valueOf(sr3Var.f410122d)) && oy0.f.a(Integer.valueOf(this.f410123e), Integer.valueOf(sr3Var.f410123e)) && oy0.f.a(Integer.valueOf(this.f410124f), Integer.valueOf(sr3Var.f410124f)) && oy0.f.a(Integer.valueOf(this.f410125g), Integer.valueOf(sr3Var.f410125g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f410122d);
            aVar.e(2, this.f410123e);
            aVar.e(3, this.f410124f);
            aVar.e(4, this.f410125g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f410122d) + 0 + gl5.a.e(2, this.f410123e) + gl5.a.e(3, this.f410124f) + gl5.a.e(4, this.f410125g);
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
        sr3 sr3Var = (sr3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            sr3Var.f410122d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            sr3Var.f410123e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            sr3Var.f410124f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        sr3Var.f410125g = aVar3.g(iIntValue);
        return 0;
    }
}
