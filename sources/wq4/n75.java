package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class n75 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f405460d;

    /* renamed from: e, reason: collision with root package name */
    public String f405461e;

    /* renamed from: f, reason: collision with root package name */
    public int f405462f;

    /* renamed from: g, reason: collision with root package name */
    public jh5 f405463g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n75)) {
            return false;
        }
        n75 n75Var = (n75) fVar;
        return oy0.f.a(this.BaseResponse, n75Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f405460d), Integer.valueOf(n75Var.f405460d)) && oy0.f.a(this.f405461e, n75Var.f405461e) && oy0.f.a(Integer.valueOf(this.f405462f), Integer.valueOf(n75Var.f405462f)) && oy0.f.a(this.f405463g, n75Var.f405463g);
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
            aVar.e(2, this.f405460d);
            String str = this.f405461e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f405462f);
            jh5 jh5Var = this.f405463g;
            if (jh5Var != null) {
                aVar.i(5, jh5Var.computeSize());
                this.f405463g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f405460d);
            String str2 = this.f405461e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            int iE = i17 + gl5.a.e(4, this.f405462f);
            jh5 jh5Var2 = this.f405463g;
            return jh5Var2 != null ? iE + gl5.a.i(5, jh5Var2.computeSize()) : iE;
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
        n75 n75Var = (n75) objArr[1];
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
                n75Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            n75Var.f405460d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            n75Var.f405461e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            n75Var.f405462f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            jh5 jh5Var3 = new jh5();
            if (bArr2 != null && bArr2.length > 0) {
                jh5Var3.parseFrom(bArr2);
            }
            n75Var.f405463g = jh5Var3;
        }
        return 0;
    }
}
