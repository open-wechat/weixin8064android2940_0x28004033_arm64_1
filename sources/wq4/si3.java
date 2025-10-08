package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class si3 extends yf5 {

    /* renamed from: d */
    public final LinkedList f409883d = new LinkedList();

    /* renamed from: e */
    public String f409884e;

    /* renamed from: f */
    public int f409885f;

    /* renamed from: g */
    public int f409886g;

    /* renamed from: h */
    public dy6 f409887h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof si3)) {
            return false;
        }
        si3 si3Var = (si3) fVar;
        return oy0.f.a(this.BaseResponse, si3Var.BaseResponse) && oy0.f.a(this.f409883d, si3Var.f409883d) && oy0.f.a(this.f409884e, si3Var.f409884e) && oy0.f.a(Integer.valueOf(this.f409885f), Integer.valueOf(si3Var.f409885f)) && oy0.f.a(Integer.valueOf(this.f409886g), Integer.valueOf(si3Var.f409886g)) && oy0.f.a(this.f409887h, si3Var.f409887h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f409883d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            String str = this.f409884e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f409885f);
            aVar.e(5, this.f409886g);
            dy6 dy6Var = this.f409887h;
            if (dy6Var != null) {
                aVar.i(6, dy6Var.computeSize());
                this.f409887h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.g(2, 8, linkedList);
            String str2 = this.f409884e;
            if (str2 != null) {
                i17 += gl5.a.j(3, str2);
            }
            int iE = i17 + gl5.a.e(4, this.f409885f) + gl5.a.e(5, this.f409886g);
            dy6 dy6Var2 = this.f409887h;
            return dy6Var2 != null ? iE + gl5.a.i(6, dy6Var2.computeSize()) : iE;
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
        si3 si3Var = (si3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    si3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    fy6 fy6Var = new fy6();
                    if (bArr3 != null && bArr3.length > 0) {
                        fy6Var.parseFrom(bArr3);
                    }
                    si3Var.f409883d.add(fy6Var);
                }
                return 0;
            case 3:
                si3Var.f409884e = aVar3.k(iIntValue);
                return 0;
            case 4:
                si3Var.f409885f = aVar3.g(iIntValue);
                return 0;
            case 5:
                si3Var.f409886g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    dy6 dy6Var3 = new dy6();
                    if (bArr4 != null && bArr4.length > 0) {
                        dy6Var3.parseFrom(bArr4);
                    }
                    si3Var.f409887h = dy6Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
