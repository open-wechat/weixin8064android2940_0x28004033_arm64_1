package wq4;

/* loaded from: classes2.dex */
public class b64 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f395338d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f395339e = true;

    /* renamed from: f, reason: collision with root package name */
    public boolean f395340f = true;

    /* renamed from: g, reason: collision with root package name */
    public boolean f395341g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b64)) {
            return false;
        }
        b64 b64Var = (b64) fVar;
        return oy0.f.a(Boolean.valueOf(this.f395338d), Boolean.valueOf(b64Var.f395338d)) && oy0.f.a(Boolean.valueOf(this.f395339e), Boolean.valueOf(b64Var.f395339e)) && oy0.f.a(Boolean.valueOf(this.f395340f), Boolean.valueOf(b64Var.f395340f)) && oy0.f.a(Boolean.valueOf(this.f395341g), Boolean.valueOf(b64Var.f395341g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f395338d);
            aVar.a(2, this.f395339e);
            aVar.a(3, this.f395340f);
            aVar.a(4, this.f395341g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.f395338d) + 0 + gl5.a.a(2, this.f395339e) + gl5.a.a(3, this.f395340f) + gl5.a.a(4, this.f395341g);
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
        b64 b64Var = (b64) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            b64Var.f395338d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            b64Var.f395339e = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            b64Var.f395340f = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        b64Var.f395341g = aVar3.c(iIntValue);
        return 0;
    }
}
