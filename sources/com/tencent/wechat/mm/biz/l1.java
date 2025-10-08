package com.tencent.wechat.mm.biz;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class l1 extends com.tencent.mm.protobuf.f {

    /* renamed from: g, reason: collision with root package name */
    public static final l1 f203288g = new l1();

    /* renamed from: d, reason: collision with root package name */
    public boolean f203289d = false;

    /* renamed from: e, reason: collision with root package name */
    public u0 f203290e = u0.f203522m;

    /* renamed from: f, reason: collision with root package name */
    public a2 f203291f = a2.f203026f;

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public l1 parseFrom(byte[] bArr) {
        return (l1) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof l1)) {
            return false;
        }
        l1 l1Var = (l1) fVar;
        return oy0.f.a(Boolean.valueOf(this.f203289d), Boolean.valueOf(l1Var.f203289d)) && oy0.f.a(this.f203290e, l1Var.f203290e) && oy0.f.a(this.f203291f, l1Var.f203291f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new l1();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.a(1, this.f203289d);
            u0 u0Var = this.f203290e;
            if (u0Var != null) {
                aVar.i(2, u0Var.computeSize());
                this.f203290e.writeFields(aVar);
            }
            a2 a2Var = this.f203291f;
            if (a2Var != null) {
                aVar.i(3, a2Var.computeSize());
                this.f203291f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iA = gl5.a.a(1, this.f203289d) + 0;
            u0 u0Var2 = this.f203290e;
            if (u0Var2 != null) {
                iA += gl5.a.i(2, u0Var2.computeSize());
            }
            a2 a2Var2 = this.f203291f;
            return a2Var2 != null ? iA + gl5.a.i(3, a2Var2.computeSize()) : iA;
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
            this.f203289d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                u0 u0Var3 = new u0();
                if (bArr != null && bArr.length > 0) {
                    u0Var3.parseFrom(bArr);
                }
                this.f203290e = u0Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            a2 a2Var3 = new a2();
            if (bArr2 != null && bArr2.length > 0) {
                a2Var3.parseFrom(bArr2);
            }
            this.f203291f = a2Var3;
        }
        return 0;
    }
}
