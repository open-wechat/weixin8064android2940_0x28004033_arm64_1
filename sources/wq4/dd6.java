package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class dd6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f397292d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f397293e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f397294f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f397295g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public int f397296h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof dd6)) {
            return false;
        }
        dd6 dd6Var = (dd6) fVar;
        return oy0.f.a(this.f397292d, dd6Var.f397292d) && oy0.f.a(this.f397293e, dd6Var.f397293e) && oy0.f.a(this.f397294f, dd6Var.f397294f) && oy0.f.a(this.f397295g, dd6Var.f397295g) && oy0.f.a(Integer.valueOf(this.f397296h), Integer.valueOf(dd6Var.f397296h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f397295g;
        LinkedList linkedList2 = this.f397294f;
        LinkedList linkedList3 = this.f397293e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f397292d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 1, linkedList3);
            aVar.g(3, 8, linkedList2);
            aVar.g(4, 8, linkedList);
            aVar.e(5, this.f397296h);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f397292d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.g(2, 1, linkedList3) + gl5.a.g(3, 8, linkedList2) + gl5.a.g(4, 8, linkedList) + gl5.a.e(5, this.f397296h);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList3.clear();
            linkedList2.clear();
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
        dd6 dd6Var = (dd6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            dd6Var.f397292d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            dd6Var.f397293e.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                kd6 kd6Var = new kd6();
                if (bArr2 != null && bArr2.length > 0) {
                    kd6Var.parseFrom(bArr2);
                }
                dd6Var.f397294f.add(kd6Var);
            }
            return 0;
        }
        if (iIntValue != 4) {
            if (iIntValue != 5) {
                return -1;
            }
            dd6Var.f397296h = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            md6 md6Var = new md6();
            if (bArr3 != null && bArr3.length > 0) {
                md6Var.parseFrom(bArr3);
            }
            dd6Var.f397295g.add(md6Var);
        }
        return 0;
    }
}
