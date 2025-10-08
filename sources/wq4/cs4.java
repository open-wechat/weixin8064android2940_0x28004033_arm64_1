package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class cs4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f396747d;

    /* renamed from: e, reason: collision with root package name */
    public String f396748e;

    /* renamed from: f, reason: collision with root package name */
    public om6 f396749f;

    /* renamed from: g, reason: collision with root package name */
    public ne0 f396750g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cs4)) {
            return false;
        }
        cs4 cs4Var = (cs4) fVar;
        return oy0.f.a(this.f396747d, cs4Var.f396747d) && oy0.f.a(this.f396748e, cs4Var.f396748e) && oy0.f.a(this.f396749f, cs4Var.f396749f) && oy0.f.a(this.f396750g, cs4Var.f396750g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396747d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f396748e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            om6 om6Var = this.f396749f;
            if (om6Var != null) {
                aVar.i(3, om6Var.computeSize());
                this.f396749f.writeFields(aVar);
            }
            ne0 ne0Var = this.f396750g;
            if (ne0Var != null) {
                aVar.i(4, ne0Var.computeSize());
                this.f396750g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f396747d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f396748e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            om6 om6Var2 = this.f396749f;
            if (om6Var2 != null) {
                iJ += gl5.a.i(3, om6Var2.computeSize());
            }
            ne0 ne0Var2 = this.f396750g;
            return ne0Var2 != null ? iJ + gl5.a.i(4, ne0Var2.computeSize()) : iJ;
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
        cs4 cs4Var = (cs4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            cs4Var.f396747d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            cs4Var.f396748e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                om6 om6Var3 = new om6();
                if (bArr != null && bArr.length > 0) {
                    om6Var3.parseFrom(bArr);
                }
                cs4Var.f396749f = om6Var3;
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            ne0 ne0Var3 = new ne0();
            if (bArr2 != null && bArr2.length > 0) {
                ne0Var3.parseFrom(bArr2);
            }
            cs4Var.f396750g = ne0Var3;
        }
        return 0;
    }
}
