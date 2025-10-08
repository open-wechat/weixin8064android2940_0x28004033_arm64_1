package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class n46 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f405379d;

    /* renamed from: e, reason: collision with root package name */
    public String f405380e;

    /* renamed from: f, reason: collision with root package name */
    public int f405381f;

    /* renamed from: g, reason: collision with root package name */
    public String f405382g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n46)) {
            return false;
        }
        n46 n46Var = (n46) fVar;
        return oy0.f.a(this.BaseResponse, n46Var.BaseResponse) && oy0.f.a(this.f405379d, n46Var.f405379d) && oy0.f.a(this.f405380e, n46Var.f405380e) && oy0.f.a(Integer.valueOf(this.f405381f), Integer.valueOf(n46Var.f405381f)) && oy0.f.a(this.f405382g, n46Var.f405382g);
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
            String str = this.f405379d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f405380e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f405381f);
            String str3 = this.f405382g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str4 = this.f405379d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            String str5 = this.f405380e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iE = i17 + gl5.a.e(4, this.f405381f);
            String str6 = this.f405382g;
            return str6 != null ? iE + gl5.a.j(5, str6) : iE;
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
        n46 n46Var = (n46) objArr[1];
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
                n46Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            n46Var.f405379d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            n46Var.f405380e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            n46Var.f405381f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        n46Var.f405382g = aVar3.k(iIntValue);
        return 0;
    }
}
