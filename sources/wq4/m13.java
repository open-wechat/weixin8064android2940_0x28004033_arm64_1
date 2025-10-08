package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class m13 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f404585d;

    /* renamed from: e, reason: collision with root package name */
    public String f404586e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f404587f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public h60 f404588g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m13)) {
            return false;
        }
        m13 m13Var = (m13) fVar;
        return oy0.f.a(this.BaseResponse, m13Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f404585d), Integer.valueOf(m13Var.f404585d)) && oy0.f.a(this.f404586e, m13Var.f404586e) && oy0.f.a(this.f404587f, m13Var.f404587f) && oy0.f.a(this.f404588g, m13Var.f404588g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f404587f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f404585d);
            String str = this.f404586e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.g(4, 8, linkedList);
            h60 h60Var = this.f404588g;
            if (h60Var != null) {
                aVar.i(5, h60Var.computeSize());
                this.f404588g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f404585d);
            String str2 = this.f404586e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            int iG = i17 + gl5.a.g(4, 8, linkedList);
            h60 h60Var2 = this.f404588g;
            return h60Var2 != null ? iG + gl5.a.i(5, h60Var2.computeSize()) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        m13 m13Var = (m13) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                kd kdVar3 = new kd();
                if (bArr2 != null && bArr2.length > 0) {
                    kdVar3.parseFrom(bArr2);
                }
                m13Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            m13Var.f404585d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            m13Var.f404586e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                lc lcVar = new lc();
                if (bArr3 != null && bArr3.length > 0) {
                    lcVar.parseFrom(bArr3);
                }
                m13Var.f404587f.add(lcVar);
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            h60 h60Var3 = new h60();
            if (bArr4 != null && bArr4.length > 0) {
                h60Var3.parseFrom(bArr4);
            }
            m13Var.f404588g = h60Var3;
        }
        return 0;
    }
}
