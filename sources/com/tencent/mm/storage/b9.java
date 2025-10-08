package com.tencent.mm.storage;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class b9 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f183285d;

    /* renamed from: e, reason: collision with root package name */
    public long f183286e;

    /* renamed from: f, reason: collision with root package name */
    public int f183287f;

    /* renamed from: g, reason: collision with root package name */
    public int f183288g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f183289h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof b9)) {
            return false;
        }
        b9 b9Var = (b9) fVar;
        return oy0.f.a(this.f183285d, b9Var.f183285d) && oy0.f.a(Long.valueOf(this.f183286e), Long.valueOf(b9Var.f183286e)) && oy0.f.a(Integer.valueOf(this.f183287f), Integer.valueOf(b9Var.f183287f)) && oy0.f.a(Integer.valueOf(this.f183288g), Integer.valueOf(b9Var.f183288g)) && oy0.f.a(this.f183289h, b9Var.f183289h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f183289h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f183285d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f183286e);
            aVar.e(3, this.f183287f);
            aVar.e(4, this.f183288g);
            aVar.g(5, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f183285d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f183286e) + gl5.a.e(3, this.f183287f) + gl5.a.e(4, this.f183288g) + gl5.a.g(5, 8, linkedList);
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
        b9 b9Var = (b9) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            b9Var.f183285d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            b9Var.f183286e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            b9Var.f183287f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            b9Var.f183288g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            x6 x6Var = new x6();
            if (bArr2 != null && bArr2.length > 0) {
                x6Var.parseFrom(bArr2);
            }
            b9Var.f183289h.add(x6Var);
        }
        return 0;
    }
}
