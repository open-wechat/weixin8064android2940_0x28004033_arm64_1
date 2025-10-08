package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class v55 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public r66 f412279d;

    /* renamed from: e, reason: collision with root package name */
    public jh5 f412280e;

    /* renamed from: f, reason: collision with root package name */
    public pu6 f412281f;

    /* renamed from: g, reason: collision with root package name */
    public long f412282g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v55)) {
            return false;
        }
        v55 v55Var = (v55) fVar;
        return oy0.f.a(this.BaseResponse, v55Var.BaseResponse) && oy0.f.a(this.f412279d, v55Var.f412279d) && oy0.f.a(this.f412280e, v55Var.f412280e) && oy0.f.a(this.f412281f, v55Var.f412281f) && oy0.f.a(Long.valueOf(this.f412282g), Long.valueOf(v55Var.f412282g));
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
            r66 r66Var = this.f412279d;
            if (r66Var != null) {
                aVar.i(2, r66Var.computeSize());
                this.f412279d.writeFields(aVar);
            }
            jh5 jh5Var = this.f412280e;
            if (jh5Var != null) {
                aVar.i(3, jh5Var.computeSize());
                this.f412280e.writeFields(aVar);
            }
            pu6 pu6Var = this.f412281f;
            if (pu6Var != null) {
                aVar.i(4, pu6Var.computeSize());
                this.f412281f.writeFields(aVar);
            }
            aVar.h(5, this.f412282g);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            r66 r66Var2 = this.f412279d;
            if (r66Var2 != null) {
                i17 += gl5.a.i(2, r66Var2.computeSize());
            }
            jh5 jh5Var2 = this.f412280e;
            if (jh5Var2 != null) {
                i17 += gl5.a.i(3, jh5Var2.computeSize());
            }
            pu6 pu6Var2 = this.f412281f;
            if (pu6Var2 != null) {
                i17 += gl5.a.i(4, pu6Var2.computeSize());
            }
            return i17 + gl5.a.h(5, this.f412282g);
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
        v55 v55Var = (v55) objArr[1];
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
                v55Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                r66 r66Var3 = new r66();
                if (bArr2 != null && bArr2.length > 0) {
                    r66Var3.parseFrom(bArr2);
                }
                v55Var.f412279d = r66Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                jh5 jh5Var3 = new jh5();
                if (bArr3 != null && bArr3.length > 0) {
                    jh5Var3.parseFrom(bArr3);
                }
                v55Var.f412280e = jh5Var3;
            }
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            v55Var.f412282g = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i27 = 0; i27 < size4; i27++) {
            byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
            pu6 pu6Var3 = new pu6();
            if (bArr4 != null && bArr4.length > 0) {
                pu6Var3.parseFrom(bArr4);
            }
            v55Var.f412281f = pu6Var3;
        }
        return 0;
    }
}
