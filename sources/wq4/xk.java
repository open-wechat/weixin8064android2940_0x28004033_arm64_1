package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class xk extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f414400d;

    /* renamed from: e, reason: collision with root package name */
    public int f414401e;

    /* renamed from: f, reason: collision with root package name */
    public int f414402f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f414403g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public int f414404h;

    /* renamed from: i, reason: collision with root package name */
    public int f414405i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xk)) {
            return false;
        }
        xk xkVar = (xk) fVar;
        return oy0.f.a(Integer.valueOf(this.f414400d), Integer.valueOf(xkVar.f414400d)) && oy0.f.a(Integer.valueOf(this.f414401e), Integer.valueOf(xkVar.f414401e)) && oy0.f.a(Integer.valueOf(this.f414402f), Integer.valueOf(xkVar.f414402f)) && oy0.f.a(this.f414403g, xkVar.f414403g) && oy0.f.a(Integer.valueOf(this.f414404h), Integer.valueOf(xkVar.f414404h)) && oy0.f.a(Integer.valueOf(this.f414405i), Integer.valueOf(xkVar.f414405i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f414403g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f414400d);
            aVar.e(2, this.f414401e);
            aVar.e(3, this.f414402f);
            aVar.g(4, 8, linkedList);
            aVar.e(5, this.f414404h);
            aVar.e(6, this.f414405i);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f414400d) + 0 + gl5.a.e(2, this.f414401e) + gl5.a.e(3, this.f414402f) + gl5.a.g(4, 8, linkedList) + gl5.a.e(5, this.f414404h) + gl5.a.e(6, this.f414405i);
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
        xk xkVar = (xk) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                xkVar.f414400d = aVar3.g(iIntValue);
                return 0;
            case 2:
                xkVar.f414401e = aVar3.g(iIntValue);
                return 0;
            case 3:
                xkVar.f414402f = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    yk ykVar = new yk();
                    if (bArr2 != null && bArr2.length > 0) {
                        ykVar.parseFrom(bArr2);
                    }
                    xkVar.f414403g.add(ykVar);
                }
                return 0;
            case 5:
                xkVar.f414404h = aVar3.g(iIntValue);
                return 0;
            case 6:
                xkVar.f414405i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
