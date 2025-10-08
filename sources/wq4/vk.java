package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class vk extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f412586d;

    /* renamed from: e, reason: collision with root package name */
    public int f412587e;

    /* renamed from: f, reason: collision with root package name */
    public String f412588f;

    /* renamed from: g, reason: collision with root package name */
    public int f412589g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f412590h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vk)) {
            return false;
        }
        vk vkVar = (vk) fVar;
        return oy0.f.a(this.f412586d, vkVar.f412586d) && oy0.f.a(Integer.valueOf(this.f412587e), Integer.valueOf(vkVar.f412587e)) && oy0.f.a(this.f412588f, vkVar.f412588f) && oy0.f.a(Integer.valueOf(this.f412589g), Integer.valueOf(vkVar.f412589g)) && oy0.f.a(this.f412590h, vkVar.f412590h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f412590h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f412586d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f412587e);
            String str2 = this.f412588f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f412589g);
            aVar.g(5, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f412586d;
            int iJ = (str3 != null ? 0 + gl5.a.j(1, str3) : 0) + gl5.a.e(2, this.f412587e);
            String str4 = this.f412588f;
            if (str4 != null) {
                iJ += gl5.a.j(3, str4);
            }
            return iJ + gl5.a.e(4, this.f412589g) + gl5.a.g(5, 8, linkedList);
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
        vk vkVar = (vk) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            vkVar.f412586d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            vkVar.f412587e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            vkVar.f412588f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            vkVar.f412589g = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            xh xhVar = new xh();
            if (bArr2 != null && bArr2.length > 0) {
                xhVar.parseFrom(bArr2);
            }
            vkVar.f412590h.add(xhVar);
        }
        return 0;
    }
}
