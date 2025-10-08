package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class pg3 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public String f407353d;

    /* renamed from: e, reason: collision with root package name */
    public int f407354e;

    /* renamed from: f, reason: collision with root package name */
    public String f407355f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f407356g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pg3)) {
            return false;
        }
        pg3 pg3Var = (pg3) fVar;
        return oy0.f.a(this.BaseResponse, pg3Var.BaseResponse) && oy0.f.a(this.f407353d, pg3Var.f407353d) && oy0.f.a(Integer.valueOf(this.f407354e), Integer.valueOf(pg3Var.f407354e)) && oy0.f.a(this.f407355f, pg3Var.f407355f) && oy0.f.a(this.f407356g, pg3Var.f407356g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407356g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f407353d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f407354e);
            String str2 = this.f407355f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.g(5, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str3 = this.f407353d;
            if (str3 != null) {
                i17 += gl5.a.j(2, str3);
            }
            int iE = i17 + gl5.a.e(3, this.f407354e);
            String str4 = this.f407355f;
            if (str4 != null) {
                iE += gl5.a.j(4, str4);
            }
            return iE + gl5.a.g(5, 1, linkedList);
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
        pg3 pg3Var = (pg3) objArr[1];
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
                pg3Var.BaseResponse = kdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            pg3Var.f407353d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            pg3Var.f407354e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            pg3Var.f407355f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        pg3Var.f407356g.add(aVar3.k(iIntValue));
        return 0;
    }
}
