package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class x43 extends yf5 {

    /* renamed from: d */
    public int f413993d;

    /* renamed from: e */
    public String f413994e;

    /* renamed from: f */
    public p96 f413995f;

    /* renamed from: g */
    public m74 f413996g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x43)) {
            return false;
        }
        x43 x43Var = (x43) fVar;
        return oy0.f.a(this.BaseResponse, x43Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f413993d), Integer.valueOf(x43Var.f413993d)) && oy0.f.a(this.f413994e, x43Var.f413994e) && oy0.f.a(this.f413995f, x43Var.f413995f) && oy0.f.a(this.f413996g, x43Var.f413996g);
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
            aVar.e(2, this.f413993d);
            String str = this.f413994e;
            if (str != null) {
                aVar.j(3, str);
            }
            p96 p96Var = this.f413995f;
            if (p96Var != null) {
                aVar.i(4, p96Var.computeSize());
                this.f413995f.writeFields(aVar);
            }
            m74 m74Var = this.f413996g;
            if (m74Var != null) {
                aVar.i(5, m74Var.computeSize());
                this.f413996g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f413993d);
            String str2 = this.f413994e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            p96 p96Var2 = this.f413995f;
            if (p96Var2 != null) {
                i17 += gl5.a.i(4, p96Var2.computeSize());
            }
            m74 m74Var2 = this.f413996g;
            return m74Var2 != null ? i17 + gl5.a.i(5, m74Var2.computeSize()) : i17;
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
        x43 x43Var = (x43) objArr[1];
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
                x43Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            x43Var.f413993d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            x43Var.f413994e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                p96 p96Var3 = new p96();
                if (bArr2 != null && bArr2.length > 0) {
                    p96Var3.parseFrom(bArr2);
                }
                x43Var.f413995f = p96Var3;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
            m74 m74Var3 = new m74();
            if (bArr3 != null && bArr3.length > 0) {
                m74Var3.parseFrom(bArr3);
            }
            x43Var.f413996g = m74Var3;
        }
        return 0;
    }
}
