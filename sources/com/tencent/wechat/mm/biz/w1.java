package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class w1 extends com.tencent.mm.protobuf.f {

    /* renamed from: m, reason: collision with root package name */
    public static final w1 f203600m = new w1();

    /* renamed from: d, reason: collision with root package name */
    public int f203601d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f203602e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f203603f = 0;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f203604g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public int f203605h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f203606i = 0;

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public w1 parseFrom(byte[] bArr) {
        return (w1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w1)) {
            return false;
        }
        w1 w1Var = (w1) fVar;
        return oy0.f.a(Integer.valueOf(this.f203601d), Integer.valueOf(w1Var.f203601d)) && oy0.f.a(Integer.valueOf(this.f203602e), Integer.valueOf(w1Var.f203602e)) && oy0.f.a(Integer.valueOf(this.f203603f), Integer.valueOf(w1Var.f203603f)) && oy0.f.a(this.f203604g, w1Var.f203604g) && oy0.f.a(Integer.valueOf(this.f203605h), Integer.valueOf(w1Var.f203605h)) && oy0.f.a(Integer.valueOf(this.f203606i), Integer.valueOf(w1Var.f203606i));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new w1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f203604g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f203601d);
            aVar.e(2, this.f203602e);
            aVar.e(3, this.f203603f);
            aVar.g(4, 8, linkedList);
            aVar.e(5, this.f203605h);
            aVar.e(6, this.f203606i);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f203601d) + 0 + gl5.a.e(2, this.f203602e) + gl5.a.e(3, this.f203603f) + gl5.a.g(4, 8, linkedList) + gl5.a.e(5, this.f203605h) + gl5.a.e(6, this.f203606i);
        }
        if (i16 == 2) {
            linkedList.clear();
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                this.f203601d = aVar3.g(iIntValue);
                return 0;
            case 2:
                this.f203602e = aVar3.g(iIntValue);
                return 0;
            case 3:
                this.f203603f = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    x1 x1Var = new x1();
                    if (bArr != null && bArr.length > 0) {
                        x1Var.parseFrom(bArr);
                    }
                    linkedList.add(x1Var);
                }
                return 0;
            case 5:
                this.f203605h = aVar3.g(iIntValue);
                return 0;
            case 6:
                this.f203606i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
