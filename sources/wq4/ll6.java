package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ll6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public xn6 f404207d;

    /* renamed from: e, reason: collision with root package name */
    public int f404208e;

    /* renamed from: f, reason: collision with root package name */
    public int f404209f;

    /* renamed from: g, reason: collision with root package name */
    public String f404210g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ll6)) {
            return false;
        }
        ll6 ll6Var = (ll6) fVar;
        return oy0.f.a(this.BaseResponse, ll6Var.BaseResponse) && oy0.f.a(this.f404207d, ll6Var.f404207d) && oy0.f.a(Integer.valueOf(this.f404208e), Integer.valueOf(ll6Var.f404208e)) && oy0.f.a(Integer.valueOf(this.f404209f), Integer.valueOf(ll6Var.f404209f)) && oy0.f.a(this.f404210g, ll6Var.f404210g);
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
            xn6 xn6Var = this.f404207d;
            if (xn6Var != null) {
                aVar.i(2, xn6Var.computeSize());
                this.f404207d.writeFields(aVar);
            }
            aVar.e(3, this.f404208e);
            aVar.e(4, this.f404209f);
            String str = this.f404210g;
            if (str != null) {
                aVar.j(5, str);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            xn6 xn6Var2 = this.f404207d;
            if (xn6Var2 != null) {
                i17 += gl5.a.i(2, xn6Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(3, this.f404208e) + gl5.a.e(4, this.f404209f);
            String str2 = this.f404210g;
            return str2 != null ? iE + gl5.a.j(5, str2) : iE;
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
        ll6 ll6Var = (ll6) objArr[1];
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
                ll6Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                ll6Var.f404208e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue == 4) {
                ll6Var.f404209f = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            ll6Var.f404210g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            xn6 xn6Var3 = new xn6();
            if (bArr2 != null && bArr2.length > 0) {
                xn6Var3.parseFrom(bArr2);
            }
            ll6Var.f404207d = xn6Var3;
        }
        return 0;
    }
}
