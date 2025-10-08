package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class n35 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f405353d;

    /* renamed from: e, reason: collision with root package name */
    public nh5 f405354e;

    /* renamed from: f, reason: collision with root package name */
    public int f405355f;

    /* renamed from: g, reason: collision with root package name */
    public int f405356g;

    /* renamed from: h, reason: collision with root package name */
    public String f405357h;

    /* renamed from: i, reason: collision with root package name */
    public nh5 f405358i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n35)) {
            return false;
        }
        n35 n35Var = (n35) fVar;
        return oy0.f.a(this.BaseResponse, n35Var.BaseResponse) && oy0.f.a(this.f405353d, n35Var.f405353d) && oy0.f.a(this.f405354e, n35Var.f405354e) && oy0.f.a(Integer.valueOf(this.f405355f), Integer.valueOf(n35Var.f405355f)) && oy0.f.a(Integer.valueOf(this.f405356g), Integer.valueOf(n35Var.f405356g)) && oy0.f.a(this.f405357h, n35Var.f405357h) && oy0.f.a(this.f405358i, n35Var.f405358i);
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
            String str = this.f405353d;
            if (str != null) {
                aVar.j(2, str);
            }
            nh5 nh5Var = this.f405354e;
            if (nh5Var != null) {
                aVar.i(3, nh5Var.computeSize());
                this.f405354e.writeFields(aVar);
            }
            aVar.e(4, this.f405355f);
            aVar.e(5, this.f405356g);
            String str2 = this.f405357h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            nh5 nh5Var2 = this.f405358i;
            if (nh5Var2 != null) {
                aVar.i(7, nh5Var2.computeSize());
                this.f405358i.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str3 = this.f405353d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            nh5 nh5Var3 = this.f405354e;
            if (nh5Var3 != null) {
                i17 += gl5.a.i(3, nh5Var3.computeSize());
            }
            int iE = i17 + gl5.a.e(4, this.f405355f) + gl5.a.e(5, this.f405356g);
            String str4 = this.f405357h;
            if (str4 != null) {
                iE += gl5.a.j(6, str4);
            }
            nh5 nh5Var4 = this.f405358i;
            return nh5Var4 != null ? iE + gl5.a.i(7, nh5Var4.computeSize()) : iE;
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
        n35 n35Var = (n35) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    n35Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                n35Var.f405353d = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var5 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var5.b(bArr2);
                    }
                    n35Var.f405354e = nh5Var5;
                }
                return 0;
            case 4:
                n35Var.f405355f = aVar3.g(iIntValue);
                return 0;
            case 5:
                n35Var.f405356g = aVar3.g(iIntValue);
                return 0;
            case 6:
                n35Var.f405357h = aVar3.k(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var6 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var6.b(bArr3);
                    }
                    n35Var.f405358i = nh5Var6;
                }
                return 0;
            default:
                return -1;
        }
    }
}
