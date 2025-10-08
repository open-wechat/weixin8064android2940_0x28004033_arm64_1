package com.tencent.wechat.iam.biz;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class g extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public int f203013d = 0;

    /* renamed from: e */
    public f0 f203014e = new f0();

    static {
        new g();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public g parseFrom(byte[] bArr) {
        return (g) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g)) {
            return false;
        }
        g gVar = (g) fVar;
        return oy0.f.a(Integer.valueOf(this.f203013d), Integer.valueOf(gVar.f203013d)) && oy0.f.a(this.f203014e, gVar.f203014e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new g();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f203013d);
            f0 f0Var = this.f203014e;
            if (f0Var != null) {
                aVar.i(2, f0Var.computeSize());
                this.f203014e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f203013d) + 0;
            f0 f0Var2 = this.f203014e;
            return f0Var2 != null ? iE + gl5.a.i(2, f0Var2.computeSize()) : iE;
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
            this.f203013d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            f0 f0Var3 = new f0();
            if (bArr != null && bArr.length > 0) {
                f0Var3.parseFrom(bArr);
            }
            this.f203014e = f0Var3;
        }
        return 0;
    }
}
