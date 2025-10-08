package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class kl5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f403230d;

    /* renamed from: e, reason: collision with root package name */
    public String f403231e;

    /* renamed from: f, reason: collision with root package name */
    public ol5 f403232f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f403233g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public pl5 f403234h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof kl5)) {
            return false;
        }
        kl5 kl5Var = (kl5) fVar;
        return oy0.f.a(this.f403230d, kl5Var.f403230d) && oy0.f.a(this.f403231e, kl5Var.f403231e) && oy0.f.a(this.f403232f, kl5Var.f403232f) && oy0.f.a(this.f403233g, kl5Var.f403233g) && oy0.f.a(this.f403234h, kl5Var.f403234h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f403233g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f403230d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f403231e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            ol5 ol5Var = this.f403232f;
            if (ol5Var != null) {
                aVar.i(3, ol5Var.computeSize());
                this.f403232f.writeFields(aVar);
            }
            aVar.g(4, 8, linkedList);
            pl5 pl5Var = this.f403234h;
            if (pl5Var != null) {
                aVar.i(5, pl5Var.computeSize());
                this.f403234h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f403230d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f403231e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            ol5 ol5Var2 = this.f403232f;
            if (ol5Var2 != null) {
                iJ += gl5.a.i(3, ol5Var2.computeSize());
            }
            int iG = iJ + gl5.a.g(4, 8, linkedList);
            pl5 pl5Var2 = this.f403234h;
            return pl5Var2 != null ? iG + gl5.a.i(5, pl5Var2.computeSize()) : iG;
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
        kl5 kl5Var = (kl5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            kl5Var.f403230d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            kl5Var.f403231e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                ol5 ol5Var3 = new ol5();
                if (bArr2 != null && bArr2.length > 0) {
                    ol5Var3.parseFrom(bArr2);
                }
                kl5Var.f403232f = ol5Var3;
            }
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                ol5 ol5Var4 = new ol5();
                if (bArr3 != null && bArr3.length > 0) {
                    ol5Var4.parseFrom(bArr3);
                }
                kl5Var.f403233g.add(ol5Var4);
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
            pl5 pl5Var3 = new pl5();
            if (bArr4 != null && bArr4.length > 0) {
                pl5Var3.parseFrom(bArr4);
            }
            kl5Var.f403234h = pl5Var3;
        }
        return 0;
    }
}
