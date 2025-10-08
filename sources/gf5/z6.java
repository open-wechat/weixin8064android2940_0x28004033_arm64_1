package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class z6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f246568d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f246569e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public boolean f246570f = false;

    static {
        new z6();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public z6 parseFrom(byte[] bArr) {
        return (z6) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof z6)) {
            return false;
        }
        z6 z6Var = (z6) fVar;
        return oy0.f.a(this.f246568d, z6Var.f246568d) && oy0.f.a(this.f246569e, z6Var.f246569e) && oy0.f.a(Boolean.valueOf(this.f246570f), Boolean.valueOf(z6Var.f246570f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new z6();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f246569e;
        LinkedList linkedList2 = this.f246568d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 1, linkedList2);
            aVar.g(2, 1, linkedList);
            aVar.a(3, this.f246570f);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 1, linkedList2) + 0 + gl5.a.g(2, 1, linkedList) + gl5.a.a(3, this.f246570f);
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
            linkedList2.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue == 2) {
            linkedList.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        this.f246570f = aVar3.c(iIntValue);
        return 0;
    }
}
