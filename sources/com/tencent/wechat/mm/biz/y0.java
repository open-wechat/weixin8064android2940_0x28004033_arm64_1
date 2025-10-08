package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class y0 extends com.tencent.mm.protobuf.f {

    /* renamed from: f, reason: collision with root package name */
    public static final y0 f203646f = new y0();

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f203647d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public a4 f203648e = a4.f203032u;

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public y0 parseFrom(byte[] bArr) {
        return (y0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) fVar;
        return oy0.f.a(this.f203647d, y0Var.f203647d) && oy0.f.a(this.f203648e, y0Var.f203648e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new y0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f203647d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            a4 a4Var = this.f203648e;
            if (a4Var != null) {
                aVar.i(2, a4Var.computeSize());
                this.f203648e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            a4 a4Var2 = this.f203648e;
            return a4Var2 != null ? iG + gl5.a.i(2, a4Var2.computeSize()) : iG;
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
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                x0 x0Var = new x0();
                if (bArr != null && bArr.length > 0) {
                    x0Var.parseFrom(bArr);
                }
                linkedList.add(x0Var);
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            a4 a4Var3 = new a4();
            if (bArr2 != null && bArr2.length > 0) {
                a4Var3.parseFrom(bArr2);
            }
            this.f203648e = a4Var3;
        }
        return 0;
    }
}
