package wq4;

import java.util.LinkedList;

/* loaded from: classes14.dex */
public class tw2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f411112d;

    /* renamed from: e */
    public long f411113e = -1;

    /* renamed from: f */
    public long f411114f = 0;

    /* renamed from: g */
    public final LinkedList f411115g = new LinkedList();

    /* renamed from: h */
    public final LinkedList f411116h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tw2)) {
            return false;
        }
        tw2 tw2Var = (tw2) fVar;
        return oy0.f.a(this.f411112d, tw2Var.f411112d) && oy0.f.a(Long.valueOf(this.f411113e), Long.valueOf(tw2Var.f411113e)) && oy0.f.a(Long.valueOf(this.f411114f), Long.valueOf(tw2Var.f411114f)) && oy0.f.a(this.f411115g, tw2Var.f411115g) && oy0.f.a(this.f411116h, tw2Var.f411116h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f411116h;
        LinkedList linkedList2 = this.f411115g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f411112d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.h(2, this.f411113e);
            aVar.h(3, this.f411114f);
            aVar.g(4, 8, linkedList2);
            aVar.g(5, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f411112d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.h(2, this.f411113e) + gl5.a.h(3, this.f411114f) + gl5.a.g(4, 8, linkedList2) + gl5.a.g(5, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        tw2 tw2Var = (tw2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            tw2Var.f411112d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            tw2Var.f411113e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            tw2Var.f411114f = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                tm3 tm3Var = new tm3();
                if (bArr2 != null && bArr2.length > 0) {
                    tm3Var.parseFrom(bArr2);
                }
                tw2Var.f411115g.add(tm3Var);
            }
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            pm6 pm6Var = new pm6();
            if (bArr3 != null && bArr3.length > 0) {
                pm6Var.parseFrom(bArr3);
            }
            tw2Var.f411116h.add(pm6Var);
        }
        return 0;
    }
}
