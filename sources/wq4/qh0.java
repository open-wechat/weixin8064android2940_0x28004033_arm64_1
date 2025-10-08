package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class qh0 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public tf0 f408271d;

    /* renamed from: e, reason: collision with root package name */
    public bt4 f408272e;

    static {
        new qh0();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qh0)) {
            return false;
        }
        qh0 qh0Var = (qh0) fVar;
        return oy0.f.a(this.BaseResponse, qh0Var.BaseResponse) && oy0.f.a(this.f408271d, qh0Var.f408271d) && oy0.f.a(this.f408272e, qh0Var.f408272e);
    }

    @Override // wq4.yf5, wq4.mo3
    public kd getBaseResponse() {
        return this.BaseResponse;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new qh0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            tf0 tf0Var = this.f408271d;
            if (tf0Var != null) {
                aVar.i(2, tf0Var.computeSize());
                this.f408271d.writeFields(aVar);
            }
            bt4 bt4Var = this.f408272e;
            if (bt4Var != null) {
                aVar.i(3, bt4Var.computeSize());
                this.f408272e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            tf0 tf0Var2 = this.f408271d;
            if (tf0Var2 != null) {
                i17 += gl5.a.i(2, tf0Var2.computeSize());
            }
            bt4 bt4Var2 = this.f408272e;
            return bt4Var2 != null ? i17 + gl5.a.i(3, bt4Var2.computeSize()) : i17;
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
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr != null && bArr.length > 0) {
                    kdVar3.parseFrom(bArr);
                }
                this.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                tf0 tf0Var3 = new tf0();
                if (bArr2 != null && bArr2.length > 0) {
                    tf0Var3.parseFrom(bArr2);
                }
                this.f408271d = tf0Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            bt4 bt4Var3 = new bt4();
            if (bArr3 != null && bArr3.length > 0) {
                bt4Var3.parseFrom(bArr3);
            }
            this.f408272e = bt4Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (qh0) super.parseFrom(bArr);
    }

    @Override // wq4.yf5, wq4.mo3
    public mo3 setBaseResponse(kd kdVar) {
        this.BaseResponse = kdVar;
        return this;
    }
}
