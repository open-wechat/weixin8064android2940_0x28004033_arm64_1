package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class d0 extends com.tencent.mm.protobuf.f {

    /* renamed from: f, reason: collision with root package name */
    public static final d0 f203106f = new d0();

    /* renamed from: d, reason: collision with root package name */
    public int f203107d = 0;

    /* renamed from: e, reason: collision with root package name */
    public w3 f203108e = new w3();

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public d0 parseFrom(byte[] bArr) {
        return (d0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) fVar;
        return oy0.f.a(Integer.valueOf(this.f203107d), Integer.valueOf(d0Var.f203107d)) && oy0.f.a(this.f203108e, d0Var.f203108e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new d0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f203107d);
            w3 w3Var = this.f203108e;
            if (w3Var != null) {
                aVar.i(2, w3Var.computeSize());
                this.f203108e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f203107d) + 0;
            w3 w3Var2 = this.f203108e;
            return w3Var2 != null ? iE + gl5.a.i(2, w3Var2.computeSize()) : iE;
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            this.f203107d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            w3 w3Var3 = new w3();
            if (bArr != null && bArr.length > 0) {
                w3Var3.parseFrom(bArr);
            }
            this.f203108e = w3Var3;
        }
        return 0;
    }
}
