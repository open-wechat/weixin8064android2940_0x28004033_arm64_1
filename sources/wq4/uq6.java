package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class uq6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f411884d;

    /* renamed from: e, reason: collision with root package name */
    public nh5 f411885e;

    /* renamed from: f, reason: collision with root package name */
    public hp6 f411886f;

    /* renamed from: g, reason: collision with root package name */
    public int f411887g;

    /* renamed from: h, reason: collision with root package name */
    public long f411888h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof uq6)) {
            return false;
        }
        uq6 uq6Var = (uq6) fVar;
        return oy0.f.a(this.BaseResponse, uq6Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f411884d), Integer.valueOf(uq6Var.f411884d)) && oy0.f.a(this.f411885e, uq6Var.f411885e) && oy0.f.a(this.f411886f, uq6Var.f411886f) && oy0.f.a(Integer.valueOf(this.f411887g), Integer.valueOf(uq6Var.f411887g)) && oy0.f.a(Long.valueOf(this.f411888h), Long.valueOf(uq6Var.f411888h));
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
            aVar.e(3, this.f411884d);
            nh5 nh5Var = this.f411885e;
            if (nh5Var != null) {
                aVar.i(4, nh5Var.computeSize());
                this.f411885e.writeFields(aVar);
            }
            hp6 hp6Var = this.f411886f;
            if (hp6Var != null) {
                aVar.i(5, hp6Var.computeSize());
                this.f411886f.writeFields(aVar);
            }
            aVar.e(7, this.f411887g);
            aVar.h(8, this.f411888h);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(3, this.f411884d);
            nh5 nh5Var2 = this.f411885e;
            if (nh5Var2 != null) {
                i17 += gl5.a.i(4, nh5Var2.computeSize());
            }
            hp6 hp6Var2 = this.f411886f;
            if (hp6Var2 != null) {
                i17 += gl5.a.i(5, hp6Var2.computeSize());
            }
            return i17 + gl5.a.e(7, this.f411887g) + gl5.a.h(8, this.f411888h);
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
        uq6 uq6Var = (uq6) objArr[1];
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
                uq6Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            uq6Var.f411884d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                nh5 nh5Var3 = new nh5();
                if (bArr2 != null && bArr2.length > 0) {
                    nh5Var3.b(bArr2);
                }
                uq6Var.f411885e = nh5Var3;
            }
            return 0;
        }
        if (iIntValue != 5) {
            if (iIntValue == 7) {
                uq6Var.f411887g = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 8) {
                return -1;
            }
            uq6Var.f411888h = aVar3.i(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            hp6 hp6Var3 = new hp6();
            if (bArr3 != null && bArr3.length > 0) {
                hp6Var3.parseFrom(bArr3);
            }
            uq6Var.f411886f = hp6Var3;
        }
        return 0;
    }
}
