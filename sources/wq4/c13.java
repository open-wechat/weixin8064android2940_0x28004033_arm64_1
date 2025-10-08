package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class c13 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f396071d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f396072e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f396073f;

    /* renamed from: g, reason: collision with root package name */
    public String f396074g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c13)) {
            return false;
        }
        c13 c13Var = (c13) fVar;
        return oy0.f.a(this.BaseResponse, c13Var.BaseResponse) && oy0.f.a(this.f396071d, c13Var.f396071d) && oy0.f.a(this.f396072e, c13Var.f396072e) && oy0.f.a(this.f396073f, c13Var.f396073f) && oy0.f.a(this.f396074g, c13Var.f396074g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f396072e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f396071d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 1, linkedList);
            String str2 = this.f396073f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f396074g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str4 = this.f396071d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            int iG = i17 + gl5.a.g(3, 1, linkedList);
            String str5 = this.f396073f;
            if (str5 != null) {
                iG += gl5.a.j(4, str5);
            }
            String str6 = this.f396074g;
            return str6 != null ? iG + gl5.a.j(5, str6) : iG;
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
        c13 c13Var = (c13) objArr[1];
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
                c13Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            c13Var.f396071d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            c13Var.f396072e.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue == 4) {
            c13Var.f396073f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        c13Var.f396074g = aVar3.k(iIntValue);
        return 0;
    }
}
