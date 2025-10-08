package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class po extends com.tencent.mm.protobuf.f {

    /* renamed from: f */
    public boolean f407541f;

    /* renamed from: d */
    public final LinkedList f407539d = new LinkedList();

    /* renamed from: e */
    public final LinkedList f407540e = new LinkedList();

    /* renamed from: g */
    public final LinkedList f407542g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof po)) {
            return false;
        }
        po poVar = (po) fVar;
        return oy0.f.a(this.f407539d, poVar.f407539d) && oy0.f.a(this.f407540e, poVar.f407540e) && oy0.f.a(Boolean.valueOf(this.f407541f), Boolean.valueOf(poVar.f407541f)) && oy0.f.a(this.f407542g, poVar.f407542g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407542g;
        LinkedList linkedList2 = this.f407540e;
        LinkedList linkedList3 = this.f407539d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 2, linkedList3);
            aVar.g(2, 6, linkedList2);
            aVar.a(3, this.f407541f);
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 2, linkedList3) + 0 + gl5.a.g(2, 6, linkedList2) + gl5.a.a(3, this.f407541f) + gl5.a.g(4, 8, linkedList);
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
        po poVar = (po) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            poVar.f407539d.add(Integer.valueOf(aVar3.g(iIntValue)));
            return 0;
        }
        if (iIntValue == 2) {
            poVar.f407540e.add(aVar3.d(iIntValue));
            return 0;
        }
        if (iIntValue == 3) {
            poVar.f407541f = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            gp gpVar = new gp();
            if (bArr2 != null && bArr2.length > 0) {
                gpVar.parseFrom(bArr2);
            }
            poVar.f407542g.add(gpVar);
        }
        return 0;
    }
}
