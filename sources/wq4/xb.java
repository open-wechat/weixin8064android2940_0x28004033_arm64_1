package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class xb extends yf5 {

    /* renamed from: d */
    public nh5 f414177d;

    /* renamed from: e */
    public nh5 f414178e;

    /* renamed from: f */
    public rn3 f414179f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xb)) {
            return false;
        }
        xb xbVar = (xb) fVar;
        return oy0.f.a(this.BaseResponse, xbVar.BaseResponse) && oy0.f.a(this.f414177d, xbVar.f414177d) && oy0.f.a(this.f414178e, xbVar.f414178e) && oy0.f.a(this.f414179f, xbVar.f414179f);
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
            nh5 nh5Var = this.f414177d;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f414177d.writeFields(aVar);
            }
            nh5 nh5Var2 = this.f414178e;
            if (nh5Var2 != null) {
                aVar.i(3, nh5Var2.computeSize());
                this.f414178e.writeFields(aVar);
            }
            rn3 rn3Var = this.f414179f;
            if (rn3Var != null) {
                aVar.i(4, rn3Var.computeSize());
                this.f414179f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            nh5 nh5Var3 = this.f414177d;
            if (nh5Var3 != null) {
                i17 += gl5.a.i(2, nh5Var3.computeSize());
            }
            nh5 nh5Var4 = this.f414178e;
            if (nh5Var4 != null) {
                i17 += gl5.a.i(3, nh5Var4.computeSize());
            }
            rn3 rn3Var2 = this.f414179f;
            return rn3Var2 != null ? i17 + gl5.a.i(4, rn3Var2.computeSize()) : i17;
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
        xb xbVar = (xb) objArr[1];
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
                xbVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                nh5 nh5Var5 = new nh5();
                if (bArr2 != null && bArr2.length > 0) {
                    nh5Var5.b(bArr2);
                }
                xbVar.f414177d = nh5Var5;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                nh5 nh5Var6 = new nh5();
                if (bArr3 != null && bArr3.length > 0) {
                    nh5Var6.b(bArr3);
                }
                xbVar.f414178e = nh5Var6;
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i27 = 0; i27 < size4; i27++) {
            byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
            rn3 rn3Var3 = new rn3();
            if (bArr4 != null && bArr4.length > 0) {
                rn3Var3.parseFrom(bArr4);
            }
            xbVar.f414179f = rn3Var3;
        }
        return 0;
    }
}
