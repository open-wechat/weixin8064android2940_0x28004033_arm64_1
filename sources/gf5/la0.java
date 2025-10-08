package gf5;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class la0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f241944d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f241945e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f241946f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f241947g = new boolean[4];

    static {
        new la0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public la0 parseFrom(byte[] bArr) {
        return (la0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof la0)) {
            return false;
        }
        la0 la0Var = (la0) fVar;
        return oy0.f.a(Integer.valueOf(this.f241944d), Integer.valueOf(la0Var.f241944d)) && oy0.f.a(this.f241945e, la0Var.f241945e) && oy0.f.a(this.f241946f, la0Var.f241946f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new la0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f241946f;
        LinkedList linkedList2 = this.f241945e;
        boolean[] zArr = this.f241947g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f241944d);
            }
            aVar.g(2, 2, linkedList2);
            aVar.g(3, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return (zArr[1] ? 0 + gl5.a.e(1, this.f241944d) : 0) + gl5.a.g(2, 2, linkedList2) + gl5.a.g(3, 1, linkedList);
        }
        if (i16 == 2) {
            linkedList2.clear();
            linkedList.clear();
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
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            this.f241944d = aVar3.g(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            linkedList2.add(Integer.valueOf(aVar3.g(iIntValue)));
            zArr[2] = true;
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        linkedList.add(aVar3.k(iIntValue));
        zArr[3] = true;
        return 0;
    }
}
