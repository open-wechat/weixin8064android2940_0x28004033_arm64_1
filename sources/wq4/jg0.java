package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class jg0 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public lg0 f402351d;

    /* renamed from: e, reason: collision with root package name */
    public jy6 f402352e;

    /* renamed from: f, reason: collision with root package name */
    public dg5 f402353f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jg0)) {
            return false;
        }
        jg0 jg0Var = (jg0) fVar;
        return oy0.f.a(this.BaseResponse, jg0Var.BaseResponse) && oy0.f.a(this.f402351d, jg0Var.f402351d) && oy0.f.a(this.f402352e, jg0Var.f402352e) && oy0.f.a(this.f402353f, jg0Var.f402353f);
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
            lg0 lg0Var = this.f402351d;
            if (lg0Var != null) {
                aVar.i(2, lg0Var.computeSize());
                this.f402351d.writeFields(aVar);
            }
            jy6 jy6Var = this.f402352e;
            if (jy6Var != null) {
                aVar.i(3, jy6Var.computeSize());
                this.f402352e.writeFields(aVar);
            }
            dg5 dg5Var = this.f402353f;
            if (dg5Var != null) {
                aVar.i(100, dg5Var.computeSize());
                this.f402353f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            lg0 lg0Var2 = this.f402351d;
            if (lg0Var2 != null) {
                i17 += gl5.a.i(2, lg0Var2.computeSize());
            }
            jy6 jy6Var2 = this.f402352e;
            if (jy6Var2 != null) {
                i17 += gl5.a.i(3, jy6Var2.computeSize());
            }
            dg5 dg5Var2 = this.f402353f;
            return dg5Var2 != null ? i17 + gl5.a.i(100, dg5Var2.computeSize()) : i17;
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
        jg0 jg0Var = (jg0) objArr[1];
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
                jg0Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                lg0 lg0Var3 = new lg0();
                if (bArr2 != null && bArr2.length > 0) {
                    lg0Var3.parseFrom(bArr2);
                }
                jg0Var.f402351d = lg0Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                jy6 jy6Var3 = new jy6();
                if (bArr3 != null && bArr3.length > 0) {
                    jy6Var3.parseFrom(bArr3);
                }
                jg0Var.f402352e = jy6Var3;
            }
            return 0;
        }
        if (iIntValue != 100) {
            return -1;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i27 = 0; i27 < size4; i27++) {
            byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
            dg5 dg5Var3 = new dg5();
            if (bArr4 != null && bArr4.length > 0) {
                dg5Var3.parseFrom(bArr4);
            }
            jg0Var.f402353f = dg5Var3;
        }
        return 0;
    }
}
