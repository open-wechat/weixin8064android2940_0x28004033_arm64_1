package vv2;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class r1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public boolean f386713d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f386714e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f386715f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public boolean f386716g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r1)) {
            return false;
        }
        r1 r1Var = (r1) fVar;
        return oy0.f.a(Boolean.valueOf(this.f386713d), Boolean.valueOf(r1Var.f386713d)) && oy0.f.a(Boolean.valueOf(this.f386714e), Boolean.valueOf(r1Var.f386714e)) && oy0.f.a(this.f386715f, r1Var.f386715f) && oy0.f.a(Boolean.valueOf(this.f386716g), Boolean.valueOf(r1Var.f386716g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386715f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f386713d);
            aVar.a(2, this.f386714e);
            aVar.g(3, 1, linkedList);
            aVar.a(4, this.f386716g);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.a(1, this.f386713d) + 0 + gl5.a.a(2, this.f386714e) + gl5.a.g(3, 1, linkedList) + gl5.a.a(4, this.f386716g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        r1 r1Var = (r1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            r1Var.f386713d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            r1Var.f386714e = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            r1Var.f386715f.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        r1Var.f386716g = aVar3.c(iIntValue);
        return 0;
    }
}
