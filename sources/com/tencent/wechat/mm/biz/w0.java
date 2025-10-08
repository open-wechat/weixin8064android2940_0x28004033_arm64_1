package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class w0 extends com.tencent.mm.protobuf.f {

    /* renamed from: h, reason: collision with root package name */
    public static final w0 f203595h = new w0();

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f203596d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public boolean f203597e = false;

    /* renamed from: f, reason: collision with root package name */
    public int f203598f = 0;

    /* renamed from: g, reason: collision with root package name */
    public x3 f203599g = x3.f203642g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) fVar;
        return oy0.f.a(this.f203596d, w0Var.f203596d) && oy0.f.a(Boolean.valueOf(this.f203597e), Boolean.valueOf(w0Var.f203597e)) && oy0.f.a(Integer.valueOf(this.f203598f), Integer.valueOf(w0Var.f203598f)) && oy0.f.a(this.f203599g, w0Var.f203599g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new w0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f203596d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            aVar.a(2, this.f203597e);
            aVar.e(3, this.f203598f);
            x3 x3Var = this.f203599g;
            if (x3Var != null) {
                aVar.i(4, x3Var.computeSize());
                this.f203599g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0 + gl5.a.a(2, this.f203597e) + gl5.a.e(3, this.f203598f);
            x3 x3Var2 = this.f203599g;
            return x3Var2 != null ? iG + gl5.a.i(4, x3Var2.computeSize()) : iG;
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
                v0 v0Var = new v0();
                if (bArr != null && bArr.length > 0) {
                    v0Var.parseFrom(bArr);
                }
                linkedList.add(v0Var);
            }
            return 0;
        }
        if (iIntValue == 2) {
            this.f203597e = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            this.f203598f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            x3 x3Var3 = new x3();
            if (bArr2 != null && bArr2.length > 0) {
                x3Var3.parseFrom(bArr2);
            }
            this.f203599g = x3Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (w0) super.parseFrom(bArr);
    }
}
