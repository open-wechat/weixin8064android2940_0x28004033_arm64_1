package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class d07 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f396950d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public xz6 f396951e;

    /* renamed from: f, reason: collision with root package name */
    public String f396952f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d07)) {
            return false;
        }
        d07 d07Var = (d07) fVar;
        return oy0.f.a(this.BaseResponse, d07Var.BaseResponse) && oy0.f.a(this.f396950d, d07Var.f396950d) && oy0.f.a(this.f396951e, d07Var.f396951e) && oy0.f.a(this.f396952f, d07Var.f396952f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f396950d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            xz6 xz6Var = this.f396951e;
            if (xz6Var != null) {
                aVar.i(3, xz6Var.computeSize());
                this.f396951e.writeFields(aVar);
            }
            String str = this.f396952f;
            if (str != null) {
                aVar.j(4, str);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
            xz6 xz6Var2 = this.f396951e;
            if (xz6Var2 != null) {
                i17 += gl5.a.i(3, xz6Var2.computeSize());
            }
            String str2 = this.f396952f;
            return str2 != null ? i17 + gl5.a.j(4, str2) : i17;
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
        d07 d07Var = (d07) objArr[1];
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
                d07Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                r07 r07Var = new r07();
                if (bArr3 != null && bArr3.length > 0) {
                    r07Var.parseFrom(bArr3);
                }
                d07Var.f396950d.add(r07Var);
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue != 4) {
                return -1;
            }
            d07Var.f396952f = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            xz6 xz6Var3 = new xz6();
            if (bArr4 != null && bArr4.length > 0) {
                xz6Var3.parseFrom(bArr4);
            }
            d07Var.f396951e = xz6Var3;
        }
        return 0;
    }
}
