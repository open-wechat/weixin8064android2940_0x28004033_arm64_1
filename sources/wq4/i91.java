package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class i91 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public h91 f401415d;

    /* renamed from: e, reason: collision with root package name */
    public a91 f401416e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f401417f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f401418g;

    /* renamed from: h, reason: collision with root package name */
    public String f401419h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i91)) {
            return false;
        }
        i91 i91Var = (i91) fVar;
        return oy0.f.a(this.f401415d, i91Var.f401415d) && oy0.f.a(this.f401416e, i91Var.f401416e) && oy0.f.a(this.f401417f, i91Var.f401417f) && oy0.f.a(this.f401418g, i91Var.f401418g) && oy0.f.a(this.f401419h, i91Var.f401419h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f401417f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            h91 h91Var = this.f401415d;
            if (h91Var != null) {
                aVar.i(1, h91Var.computeSize());
                this.f401415d.writeFields(aVar);
            }
            a91 a91Var = this.f401416e;
            if (a91Var != null) {
                aVar.i(2, a91Var.computeSize());
                this.f401416e.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList);
            com.tencent.mm.protobuf.g gVar = this.f401418g;
            if (gVar != null) {
                aVar.b(4, gVar);
            }
            String str = this.f401419h;
            if (str != null) {
                aVar.j(5, str);
            }
            return 0;
        }
        if (i16 == 1) {
            h91 h91Var2 = this.f401415d;
            int i17 = h91Var2 != null ? 0 + gl5.a.i(1, h91Var2.computeSize()) : 0;
            a91 a91Var2 = this.f401416e;
            if (a91Var2 != null) {
                i17 += gl5.a.i(2, a91Var2.computeSize());
            }
            int iG = i17 + gl5.a.g(3, 8, linkedList);
            com.tencent.mm.protobuf.g gVar2 = this.f401418g;
            if (gVar2 != null) {
                iG += gl5.a.b(4, gVar2);
            }
            String str2 = this.f401419h;
            return str2 != null ? iG + gl5.a.j(5, str2) : iG;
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
        i91 i91Var = (i91) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                h91 h91Var3 = new h91();
                if (bArr2 != null && bArr2.length > 0) {
                    h91Var3.parseFrom(bArr2);
                }
                i91Var.f401415d = h91Var3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i19 = 0; i19 < size2; i19++) {
                byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                a91 a91Var3 = new a91();
                if (bArr3 != null && bArr3.length > 0) {
                    a91Var3.parseFrom(bArr3);
                }
                i91Var.f401416e = a91Var3;
            }
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                i91Var.f401418g = aVar3.d(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            i91Var.f401419h = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
            h91 h91Var4 = new h91();
            if (bArr4 != null && bArr4.length > 0) {
                h91Var4.parseFrom(bArr4);
            }
            i91Var.f401417f.add(h91Var4);
        }
        return 0;
    }
}
