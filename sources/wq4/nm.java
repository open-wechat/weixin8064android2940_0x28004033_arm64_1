package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class nm extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public vn5 f405750d;

    /* renamed from: e, reason: collision with root package name */
    public wn5 f405751e;

    /* renamed from: f, reason: collision with root package name */
    public un5 f405752f;

    /* renamed from: g, reason: collision with root package name */
    public int f405753g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof nm)) {
            return false;
        }
        nm nmVar = (nm) fVar;
        return oy0.f.a(this.BaseResponse, nmVar.BaseResponse) && oy0.f.a(this.f405750d, nmVar.f405750d) && oy0.f.a(this.f405751e, nmVar.f405751e) && oy0.f.a(this.f405752f, nmVar.f405752f) && oy0.f.a(Integer.valueOf(this.f405753g), Integer.valueOf(nmVar.f405753g));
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
            vn5 vn5Var = this.f405750d;
            if (vn5Var != null) {
                aVar.i(2, vn5Var.computeSize());
                this.f405750d.writeFields(aVar);
            }
            wn5 wn5Var = this.f405751e;
            if (wn5Var != null) {
                aVar.i(3, wn5Var.computeSize());
                this.f405751e.writeFields(aVar);
            }
            un5 un5Var = this.f405752f;
            if (un5Var != null) {
                aVar.i(4, un5Var.computeSize());
                this.f405752f.writeFields(aVar);
            }
            aVar.e(5, this.f405753g);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            vn5 vn5Var2 = this.f405750d;
            if (vn5Var2 != null) {
                i17 += gl5.a.i(2, vn5Var2.computeSize());
            }
            wn5 wn5Var2 = this.f405751e;
            if (wn5Var2 != null) {
                i17 += gl5.a.i(3, wn5Var2.computeSize());
            }
            un5 un5Var2 = this.f405752f;
            if (un5Var2 != null) {
                i17 += gl5.a.i(4, un5Var2.computeSize());
            }
            return i17 + gl5.a.e(5, this.f405753g);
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
        nm nmVar = (nm) objArr[1];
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
                nmVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                vn5 vn5Var3 = new vn5();
                if (bArr2 != null && bArr2.length > 0) {
                    vn5Var3.parseFrom(bArr2);
                }
                nmVar.f405750d = vn5Var3;
            }
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ3 = aVar3.j(iIntValue);
            int size3 = linkedListJ3.size();
            for (int i26 = 0; i26 < size3; i26++) {
                byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                wn5 wn5Var3 = new wn5();
                if (bArr3 != null && bArr3.length > 0) {
                    wn5Var3.parseFrom(bArr3);
                }
                nmVar.f405751e = wn5Var3;
            }
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            nmVar.f405753g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ4 = aVar3.j(iIntValue);
        int size4 = linkedListJ4.size();
        for (int i27 = 0; i27 < size4; i27++) {
            byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
            un5 un5Var3 = new un5();
            if (bArr4 != null && bArr4.length > 0) {
                un5Var3.parseFrom(bArr4);
            }
            nmVar.f405752f = un5Var3;
        }
        return 0;
    }
}
