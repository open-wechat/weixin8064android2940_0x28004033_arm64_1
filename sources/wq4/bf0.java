package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class bf0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f395518d;

    /* renamed from: e, reason: collision with root package name */
    public String f395519e;

    /* renamed from: f, reason: collision with root package name */
    public om6 f395520f;

    /* renamed from: g, reason: collision with root package name */
    public om6 f395521g;

    /* renamed from: h, reason: collision with root package name */
    public ne0 f395522h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bf0)) {
            return false;
        }
        bf0 bf0Var = (bf0) fVar;
        return oy0.f.a(this.f395518d, bf0Var.f395518d) && oy0.f.a(this.f395519e, bf0Var.f395519e) && oy0.f.a(this.f395520f, bf0Var.f395520f) && oy0.f.a(this.f395521g, bf0Var.f395521g) && oy0.f.a(this.f395522h, bf0Var.f395522h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f395518d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f395519e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            om6 om6Var = this.f395520f;
            if (om6Var != null) {
                aVar.i(3, om6Var.computeSize());
                this.f395520f.writeFields(aVar);
            }
            om6 om6Var2 = this.f395521g;
            if (om6Var2 != null) {
                aVar.i(4, om6Var2.computeSize());
                this.f395521g.writeFields(aVar);
            }
            ne0 ne0Var = this.f395522h;
            if (ne0Var != null) {
                aVar.i(5, ne0Var.computeSize());
                this.f395522h.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f395518d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f395519e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            om6 om6Var3 = this.f395520f;
            if (om6Var3 != null) {
                iJ += gl5.a.i(3, om6Var3.computeSize());
            }
            om6 om6Var4 = this.f395521g;
            if (om6Var4 != null) {
                iJ += gl5.a.i(4, om6Var4.computeSize());
            }
            ne0 ne0Var2 = this.f395522h;
            return ne0Var2 != null ? iJ + gl5.a.i(5, ne0Var2.computeSize()) : iJ;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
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
        bf0 bf0Var = (bf0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            bf0Var.f395518d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            bf0Var.f395519e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                om6 om6Var5 = new om6();
                if (bArr != null && bArr.length > 0) {
                    om6Var5.parseFrom(bArr);
                }
                bf0Var.f395520f = om6Var5;
            }
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ2 = aVar3.j(iIntValue);
            int size2 = linkedListJ2.size();
            for (int i18 = 0; i18 < size2; i18++) {
                byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                om6 om6Var6 = new om6();
                if (bArr2 != null && bArr2.length > 0) {
                    om6Var6.parseFrom(bArr2);
                }
                bf0Var.f395521g = om6Var6;
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ3 = aVar3.j(iIntValue);
        int size3 = linkedListJ3.size();
        for (int i19 = 0; i19 < size3; i19++) {
            byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
            ne0 ne0Var3 = new ne0();
            if (bArr3 != null && bArr3.length > 0) {
                ne0Var3.parseFrom(bArr3);
            }
            bf0Var.f395522h = ne0Var3;
        }
        return 0;
    }
}
