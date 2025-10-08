package com.tencent.mm.storage;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class z3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f184815d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f184816e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f184817f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f184818g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f184819h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public LinkedList f184820i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public LinkedList f184821m = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z3)) {
            return false;
        }
        z3 z3Var = (z3) fVar;
        return oy0.f.a(Integer.valueOf(this.f184815d), Integer.valueOf(z3Var.f184815d)) && oy0.f.a(this.f184816e, z3Var.f184816e) && oy0.f.a(this.f184817f, z3Var.f184817f) && oy0.f.a(this.f184818g, z3Var.f184818g) && oy0.f.a(this.f184819h, z3Var.f184819h) && oy0.f.a(this.f184820i, z3Var.f184820i) && oy0.f.a(this.f184821m, z3Var.f184821m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f184819h;
        LinkedList linkedList2 = this.f184818g;
        LinkedList linkedList3 = this.f184817f;
        LinkedList linkedList4 = this.f184816e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f184815d);
            aVar.g(2, 2, linkedList4);
            aVar.g(3, 2, linkedList3);
            aVar.g(4, 2, linkedList2);
            aVar.g(5, 3, linkedList);
            aVar.g(6, 3, this.f184820i);
            aVar.g(7, 3, this.f184821m);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f184815d) + 0 + gl5.a.g(2, 2, linkedList4) + gl5.a.g(3, 2, linkedList3) + gl5.a.g(4, 2, linkedList2) + gl5.a.g(5, 3, linkedList) + gl5.a.g(6, 3, this.f184820i) + gl5.a.g(7, 3, this.f184821m);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList4.clear();
            linkedList3.clear();
            linkedList2.clear();
            linkedList.clear();
            this.f184820i.clear();
            this.f184821m.clear();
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
        z3 z3Var = (z3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                z3Var.f184815d = aVar3.g(iIntValue);
                return 0;
            case 2:
                z3Var.f184816e.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 3:
                z3Var.f184817f.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 4:
                z3Var.f184818g.add(Integer.valueOf(aVar3.g(iIntValue)));
                return 0;
            case 5:
                z3Var.f184819h.add(Long.valueOf(aVar3.i(iIntValue)));
                return 0;
            case 6:
                z3Var.f184820i.add(Long.valueOf(aVar3.i(iIntValue)));
                return 0;
            case 7:
                z3Var.f184821m.add(Long.valueOf(aVar3.i(iIntValue)));
                return 0;
            default:
                return -1;
        }
    }
}
