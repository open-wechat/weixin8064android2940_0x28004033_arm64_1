package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ob6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public boolean f406433d;

    /* renamed from: e, reason: collision with root package name */
    public y44 f406434e;

    /* renamed from: f, reason: collision with root package name */
    public z44 f406435f;

    /* renamed from: g, reason: collision with root package name */
    public qh5 f406436g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ob6)) {
            return false;
        }
        ob6 ob6Var = (ob6) fVar;
        return oy0.f.a(this.BaseResponse, ob6Var.BaseResponse) && oy0.f.a(Boolean.valueOf(this.f406433d), Boolean.valueOf(ob6Var.f406433d)) && oy0.f.a(this.f406434e, ob6Var.f406434e) && oy0.f.a(this.f406435f, ob6Var.f406435f) && oy0.f.a(this.f406436g, ob6Var.f406436g);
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
            aVar.a(2, this.f406433d);
            y44 y44Var = this.f406434e;
            if (y44Var != null) {
                aVar.i(3, y44Var.computeSize());
                this.f406434e.writeFields(aVar);
            }
            z44 z44Var = this.f406435f;
            if (z44Var != null) {
                aVar.i(4, z44Var.computeSize());
                this.f406435f.writeFields(aVar);
            }
            qh5 qh5Var = this.f406436g;
            if (qh5Var != null) {
                aVar.i(5, qh5Var.computeSize());
                this.f406436g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.a(2, this.f406433d);
            y44 y44Var2 = this.f406434e;
            if (y44Var2 != null) {
                i17 += gl5.a.i(3, y44Var2.computeSize());
            }
            z44 z44Var2 = this.f406435f;
            if (z44Var2 != null) {
                i17 += gl5.a.i(4, z44Var2.computeSize());
            }
            qh5 qh5Var2 = this.f406436g;
            return qh5Var2 != null ? i17 + gl5.a.i(5, qh5Var2.computeSize()) : i17;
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
        ob6 ob6Var = (ob6) objArr[1];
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
                ob6Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            ob6Var.f406433d = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                y44 y44Var3 = new y44();
                if (bArr2 != null && bArr2.length > 0) {
                    y44Var3.parseFrom(bArr2);
                }
                ob6Var.f406434e = y44Var3;
            }
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                z44 z44Var3 = new z44();
                if (bArr3 != null && bArr3.length > 0) {
                    z44Var3.parseFrom(bArr3);
                }
                ob6Var.f406435f = z44Var3;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i27 = 0; i27 < size4; i27++) {
            byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
            qh5 qh5Var3 = new qh5();
            if (bArr4 != null && bArr4.length > 0) {
                qh5Var3.parseFrom(bArr4);
            }
            ob6Var.f406436g = qh5Var3;
        }
        return 0;
    }
}
