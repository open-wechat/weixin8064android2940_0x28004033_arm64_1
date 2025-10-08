package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class fb5 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f398955d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f398956e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f398957f;

    /* renamed from: g, reason: collision with root package name */
    public int f398958g;

    /* renamed from: h, reason: collision with root package name */
    public xa6 f398959h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fb5)) {
            return false;
        }
        fb5 fb5Var = (fb5) fVar;
        return oy0.f.a(this.BaseResponse, fb5Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f398955d), Integer.valueOf(fb5Var.f398955d)) && oy0.f.a(this.f398956e, fb5Var.f398956e) && oy0.f.a(this.f398957f, fb5Var.f398957f) && oy0.f.a(Integer.valueOf(this.f398958g), Integer.valueOf(fb5Var.f398958g)) && oy0.f.a(this.f398959h, fb5Var.f398959h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398956e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f398955d);
            aVar.g(3, 8, linkedList);
            String str = this.f398957f;
            if (str != null) {
                aVar.j(4, str);
            }
            aVar.e(5, this.f398958g);
            xa6 xa6Var = this.f398959h;
            if (xa6Var != null) {
                aVar.i(6, xa6Var.computeSize());
                this.f398959h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f398955d) + gl5.a.g(3, 8, linkedList);
            String str2 = this.f398957f;
            if (str2 != null) {
                i17 += gl5.a.j(4, str2);
            }
            int iE = i17 + gl5.a.e(5, this.f398958g);
            xa6 xa6Var2 = this.f398959h;
            return xa6Var2 != null ? iE + gl5.a.i(6, xa6Var2.computeSize()) : iE;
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
        fb5 fb5Var = (fb5) objArr[1];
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
                    fb5Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                fb5Var.f398955d = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    lj6 lj6Var = new lj6();
                    if (bArr3 != null && bArr3.length > 0) {
                        lj6Var.parseFrom(bArr3);
                    }
                    fb5Var.f398956e.add(lj6Var);
                }
                return 0;
            case 4:
                fb5Var.f398957f = aVar3.k(iIntValue);
                return 0;
            case 5:
                fb5Var.f398958g = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    xa6 xa6Var3 = new xa6();
                    if (bArr4 != null && bArr4.length > 0) {
                        xa6Var3.parseFrom(bArr4);
                    }
                    fb5Var.f398959h = xa6Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
