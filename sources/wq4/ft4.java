package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class ft4 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f399364d;

    /* renamed from: e, reason: collision with root package name */
    public String f399365e;

    /* renamed from: f, reason: collision with root package name */
    public String f399366f;

    /* renamed from: g, reason: collision with root package name */
    public int f399367g;

    /* renamed from: h, reason: collision with root package name */
    public String f399368h;

    /* renamed from: i, reason: collision with root package name */
    public int f399369i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ft4)) {
            return false;
        }
        ft4 ft4Var = (ft4) fVar;
        return oy0.f.a(this.BaseResponse, ft4Var.BaseResponse) && oy0.f.a(this.f399364d, ft4Var.f399364d) && oy0.f.a(this.f399365e, ft4Var.f399365e) && oy0.f.a(this.f399366f, ft4Var.f399366f) && oy0.f.a(Integer.valueOf(this.f399367g), Integer.valueOf(ft4Var.f399367g)) && oy0.f.a(this.f399368h, ft4Var.f399368h) && oy0.f.a(Integer.valueOf(this.f399369i), Integer.valueOf(ft4Var.f399369i));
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
            String str = this.f399364d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f399365e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f399366f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(6, this.f399367g);
            String str4 = this.f399368h;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            aVar.e(9, this.f399369i);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str5 = this.f399364d;
            if (str5 != null) {
                i17 += gl5.a.j(2, str5);
            }
            String str6 = this.f399365e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            String str7 = this.f399366f;
            if (str7 != null) {
                i17 += gl5.a.j(4, str7);
            }
            int iE = i17 + gl5.a.e(6, this.f399367g);
            String str8 = this.f399368h;
            if (str8 != null) {
                iE += gl5.a.j(8, str8);
            }
            return iE + gl5.a.e(9, this.f399369i);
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
        ft4 ft4Var = (ft4) objArr[1];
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
                ft4Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            ft4Var.f399364d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            ft4Var.f399365e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            ft4Var.f399366f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 6) {
            ft4Var.f399367g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 8) {
            ft4Var.f399368h = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 9) {
            return -1;
        }
        ft4Var.f399369i = aVar3.g(iIntValue);
        return 0;
    }
}
