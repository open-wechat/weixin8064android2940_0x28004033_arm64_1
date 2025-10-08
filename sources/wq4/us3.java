package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class us3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f411925d;

    /* renamed from: e */
    public String f411926e;

    /* renamed from: f */
    public int f411927f;

    /* renamed from: g */
    public final LinkedList f411928g = new LinkedList();

    /* renamed from: h */
    public int f411929h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof us3)) {
            return false;
        }
        us3 us3Var = (us3) fVar;
        return oy0.f.a(this.f411925d, us3Var.f411925d) && oy0.f.a(this.f411926e, us3Var.f411926e) && oy0.f.a(Integer.valueOf(this.f411927f), Integer.valueOf(us3Var.f411927f)) && oy0.f.a(this.f411928g, us3Var.f411928g) && oy0.f.a(Integer.valueOf(this.f411929h), Integer.valueOf(us3Var.f411929h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f411928g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f411925d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f411926e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f411927f);
            aVar.g(4, 8, linkedList);
            aVar.e(5, this.f411929h);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f411925d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f411926e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f411927f) + gl5.a.g(4, 8, linkedList) + gl5.a.e(5, this.f411929h);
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
        us3 us3Var = (us3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            us3Var.f411925d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            us3Var.f411926e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            us3Var.f411927f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            us3Var.f411929h = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            km3 km3Var = new km3();
            if (bArr2 != null && bArr2.length > 0) {
                km3Var.parseFrom(bArr2);
            }
            us3Var.f411928g.add(km3Var);
        }
        return 0;
    }
}
