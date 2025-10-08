package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class wm3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f413535d;

    /* renamed from: e, reason: collision with root package name */
    public int f413536e;

    /* renamed from: f, reason: collision with root package name */
    public String f413537f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f413538g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wm3)) {
            return false;
        }
        wm3 wm3Var = (wm3) fVar;
        return oy0.f.a(this.f413535d, wm3Var.f413535d) && oy0.f.a(Integer.valueOf(this.f413536e), Integer.valueOf(wm3Var.f413536e)) && oy0.f.a(this.f413537f, wm3Var.f413537f) && oy0.f.a(this.f413538g, wm3Var.f413538g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413538g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f413535d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f413536e);
            String str2 = this.f413537f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f413535d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.f413536e);
            String str4 = this.f413537f;
            if (str4 != null) {
                iJ += gl5.a.j(3, str4);
            }
            return iJ + gl5.a.g(4, 8, linkedList);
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
        wm3 wm3Var = (wm3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            wm3Var.f413535d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            wm3Var.f413536e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            wm3Var.f413537f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            p85 p85Var = new p85();
            if (bArr2 != null && bArr2.length > 0) {
                p85Var.parseFrom(bArr2);
            }
            wm3Var.f413538g.add(p85Var);
        }
        return 0;
    }
}
