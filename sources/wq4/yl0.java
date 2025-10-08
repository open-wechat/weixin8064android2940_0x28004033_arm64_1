package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class yl0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f415309d;

    /* renamed from: e, reason: collision with root package name */
    public String f415310e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f415311f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public pl0 f415312g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof yl0)) {
            return false;
        }
        yl0 yl0Var = (yl0) fVar;
        return oy0.f.a(Integer.valueOf(this.f415309d), Integer.valueOf(yl0Var.f415309d)) && oy0.f.a(this.f415310e, yl0Var.f415310e) && oy0.f.a(this.f415311f, yl0Var.f415311f) && oy0.f.a(this.f415312g, yl0Var.f415312g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f415309d);
            String str = this.f415310e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 8, this.f415311f);
            pl0 pl0Var = this.f415312g;
            if (pl0Var != null) {
                aVar.i(4, pl0Var.computeSize());
                this.f415312g.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f415309d) + 0;
            String str2 = this.f415310e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            int iG = iE + gl5.a.g(3, 8, this.f415311f);
            pl0 pl0Var2 = this.f415312g;
            return pl0Var2 != null ? iG + gl5.a.i(4, pl0Var2.computeSize()) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f415311f.clear();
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
        yl0 yl0Var = (yl0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            yl0Var.f415309d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            yl0Var.f415310e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                pl0 pl0Var3 = new pl0();
                if (bArr2 != null && bArr2.length > 0) {
                    pl0Var3.parseFrom(bArr2);
                }
                yl0Var.f415311f.add(pl0Var3);
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            pl0 pl0Var4 = new pl0();
            if (bArr3 != null && bArr3.length > 0) {
                pl0Var4.parseFrom(bArr3);
            }
            yl0Var.f415312g = pl0Var4;
        }
        return 0;
    }
}
