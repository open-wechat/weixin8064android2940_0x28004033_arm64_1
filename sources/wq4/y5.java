package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class y5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public g17 f414933d;

    /* renamed from: e, reason: collision with root package name */
    public f17 f414934e;

    /* renamed from: f, reason: collision with root package name */
    public int f414935f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y5)) {
            return false;
        }
        y5 y5Var = (y5) fVar;
        return oy0.f.a(this.BaseResponse, y5Var.BaseResponse) && oy0.f.a(this.f414933d, y5Var.f414933d) && oy0.f.a(this.f414934e, y5Var.f414934e) && oy0.f.a(Integer.valueOf(this.f414935f), Integer.valueOf(y5Var.f414935f));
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
            g17 g17Var = this.f414933d;
            if (g17Var != null) {
                aVar.i(2, g17Var.computeSize());
                this.f414933d.writeFields(aVar);
            }
            f17 f17Var = this.f414934e;
            if (f17Var != null) {
                aVar.i(3, f17Var.computeSize());
                this.f414934e.writeFields(aVar);
            }
            aVar.e(4, this.f414935f);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            g17 g17Var2 = this.f414933d;
            if (g17Var2 != null) {
                i17 += gl5.a.i(2, g17Var2.computeSize());
            }
            f17 f17Var2 = this.f414934e;
            if (f17Var2 != null) {
                i17 += gl5.a.i(3, f17Var2.computeSize());
            }
            return i17 + gl5.a.e(4, this.f414935f);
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
        y5 y5Var = (y5) objArr[1];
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
                y5Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                g17 g17Var3 = new g17();
                if (bArr2 != null && bArr2.length > 0) {
                    g17Var3.parseFrom(bArr2);
                }
                y5Var.f414933d = g17Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            y5Var.f414935f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            f17 f17Var3 = new f17();
            if (bArr3 != null && bArr3.length > 0) {
                f17Var3.parseFrom(bArr3);
            }
            y5Var.f414934e = f17Var3;
        }
        return 0;
    }
}
