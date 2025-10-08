package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class t55 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f410511d;

    /* renamed from: e, reason: collision with root package name */
    public String f410512e;

    /* renamed from: f, reason: collision with root package name */
    public int f410513f;

    /* renamed from: g, reason: collision with root package name */
    public jt6 f410514g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t55)) {
            return false;
        }
        t55 t55Var = (t55) fVar;
        return oy0.f.a(this.BaseResponse, t55Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f410511d), Integer.valueOf(t55Var.f410511d)) && oy0.f.a(this.f410512e, t55Var.f410512e) && oy0.f.a(Integer.valueOf(this.f410513f), Integer.valueOf(t55Var.f410513f)) && oy0.f.a(this.f410514g, t55Var.f410514g);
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
            aVar.e(2, this.f410511d);
            String str = this.f410512e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f410513f);
            jt6 jt6Var = this.f410514g;
            if (jt6Var != null) {
                aVar.i(5, jt6Var.computeSize());
                this.f410514g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f410511d);
            String str2 = this.f410512e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            int iE = i17 + gl5.a.e(4, this.f410513f);
            jt6 jt6Var2 = this.f410514g;
            return jt6Var2 != null ? iE + gl5.a.i(5, jt6Var2.computeSize()) : iE;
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
        t55 t55Var = (t55) objArr[1];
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
                t55Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            t55Var.f410511d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            t55Var.f410512e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            t55Var.f410513f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            jt6 jt6Var3 = new jt6();
            if (bArr2 != null && bArr2.length > 0) {
                jt6Var3.parseFrom(bArr2);
            }
            t55Var.f410514g = jt6Var3;
        }
        return 0;
    }
}
