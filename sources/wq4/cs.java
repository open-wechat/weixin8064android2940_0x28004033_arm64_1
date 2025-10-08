package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class cs extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public c20 f396724d;

    /* renamed from: e, reason: collision with root package name */
    public nh5 f396725e;

    /* renamed from: f, reason: collision with root package name */
    public int f396726f;

    /* renamed from: g, reason: collision with root package name */
    public int f396727g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cs)) {
            return false;
        }
        cs csVar = (cs) fVar;
        return oy0.f.a(this.BaseResponse, csVar.BaseResponse) && oy0.f.a(this.f396724d, csVar.f396724d) && oy0.f.a(this.f396725e, csVar.f396725e) && oy0.f.a(Integer.valueOf(this.f396726f), Integer.valueOf(csVar.f396726f)) && oy0.f.a(Integer.valueOf(this.f396727g), Integer.valueOf(csVar.f396727g));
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
            c20 c20Var = this.f396724d;
            if (c20Var != null) {
                aVar.i(2, c20Var.computeSize());
                this.f396724d.writeFields(aVar);
            }
            nh5 nh5Var = this.f396725e;
            if (nh5Var != null) {
                aVar.i(3, nh5Var.computeSize());
                this.f396725e.writeFields(aVar);
            }
            aVar.e(4, this.f396726f);
            aVar.e(5, this.f396727g);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            c20 c20Var2 = this.f396724d;
            if (c20Var2 != null) {
                i17 += gl5.a.i(2, c20Var2.computeSize());
            }
            nh5 nh5Var2 = this.f396725e;
            if (nh5Var2 != null) {
                i17 += gl5.a.i(3, nh5Var2.computeSize());
            }
            return i17 + gl5.a.e(4, this.f396726f) + gl5.a.e(5, this.f396727g);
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
        cs csVar = (cs) objArr[1];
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
                csVar.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                c20 c20Var3 = new c20();
                if (bArr2 != null && bArr2.length > 0) {
                    c20Var3.parseFrom(bArr2);
                }
                csVar.f396724d = c20Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                csVar.f396726f = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            csVar.f396727g = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            nh5 nh5Var3 = new nh5();
            if (bArr3 != null && bArr3.length > 0) {
                nh5Var3.b(bArr3);
            }
            csVar.f396725e = nh5Var3;
        }
        return 0;
    }
}
