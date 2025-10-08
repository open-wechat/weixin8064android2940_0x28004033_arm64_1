package gf5;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class c0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f238737d;

    /* renamed from: e */
    public final LinkedList f238738e = new LinkedList();

    /* renamed from: f */
    public final LinkedList f238739f = new LinkedList();

    /* renamed from: g */
    public final LinkedList f238740g = new LinkedList();

    static {
        new c0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public c0 parseFrom(byte[] bArr) {
        return (c0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) fVar;
        return oy0.f.a(Long.valueOf(this.f238737d), Long.valueOf(c0Var.f238737d)) && oy0.f.a(this.f238738e, c0Var.f238738e) && oy0.f.a(this.f238739f, c0Var.f238739f) && oy0.f.a(this.f238740g, c0Var.f238740g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new c0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f238740g;
        LinkedList linkedList2 = this.f238739f;
        LinkedList linkedList3 = this.f238738e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f238737d);
            aVar.g(2, 1, linkedList3);
            aVar.g(3, 2, linkedList2);
            aVar.g(4, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f238737d) + 0 + gl5.a.g(2, 1, linkedList3) + gl5.a.g(3, 2, linkedList2) + gl5.a.g(4, 1, linkedList);
        }
        if (i16 == 2) {
            linkedList3.clear();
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
            this.f238737d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            linkedList3.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue == 3) {
            linkedList2.add(Integer.valueOf(aVar3.g(iIntValue)));
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        linkedList.add(aVar3.k(iIntValue));
        return 0;
    }
}
