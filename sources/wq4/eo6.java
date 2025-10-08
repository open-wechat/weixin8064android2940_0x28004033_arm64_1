package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class eo6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public nh5 f398350d;

    /* renamed from: e, reason: collision with root package name */
    public String f398351e;

    /* renamed from: f, reason: collision with root package name */
    public int f398352f;

    /* renamed from: g, reason: collision with root package name */
    public int f398353g;

    /* renamed from: h, reason: collision with root package name */
    public int f398354h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f398355i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof eo6)) {
            return false;
        }
        eo6 eo6Var = (eo6) fVar;
        return oy0.f.a(this.f398350d, eo6Var.f398350d) && oy0.f.a(this.f398351e, eo6Var.f398351e) && oy0.f.a(Integer.valueOf(this.f398352f), Integer.valueOf(eo6Var.f398352f)) && oy0.f.a(Integer.valueOf(this.f398353g), Integer.valueOf(eo6Var.f398353g)) && oy0.f.a(Integer.valueOf(this.f398354h), Integer.valueOf(eo6Var.f398354h)) && oy0.f.a(this.f398355i, eo6Var.f398355i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f398355i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            nh5 nh5Var = this.f398350d;
            if (nh5Var != null) {
                aVar.i(1, nh5Var.computeSize());
                this.f398350d.writeFields(aVar);
            }
            String str = this.f398351e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f398352f);
            aVar.e(4, this.f398353g);
            aVar.e(5, this.f398354h);
            aVar.g(6, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            nh5 nh5Var2 = this.f398350d;
            int i17 = nh5Var2 != null ? 0 + gl5.a.i(1, nh5Var2.computeSize()) : 0;
            String str2 = this.f398351e;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            return i17 + gl5.a.e(3, this.f398352f) + gl5.a.e(4, this.f398353g) + gl5.a.e(5, this.f398354h) + gl5.a.g(6, 8, linkedList);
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
        eo6 eo6Var = (eo6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    nh5 nh5Var3 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var3.b(bArr2);
                    }
                    eo6Var.f398350d = nh5Var3;
                }
                return 0;
            case 2:
                eo6Var.f398351e = aVar3.k(iIntValue);
                return 0;
            case 3:
                eo6Var.f398352f = aVar3.g(iIntValue);
                return 0;
            case 4:
                eo6Var.f398353g = aVar3.g(iIntValue);
                return 0;
            case 5:
                eo6Var.f398354h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    ou3 ou3Var = new ou3();
                    if (bArr3 != null && bArr3.length > 0) {
                        ou3Var.parseFrom(bArr3);
                    }
                    eo6Var.f398355i.add(ou3Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
