package gf5;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class x60 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f246033d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f246034e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f246035f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f246036g = new boolean[5];

    static {
        new x60();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public x60 parseFrom(byte[] bArr) {
        return (x60) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x60)) {
            return false;
        }
        x60 x60Var = (x60) fVar;
        return oy0.f.a(Long.valueOf(this.f246033d), Long.valueOf(x60Var.f246033d)) && oy0.f.a(this.f246034e, x60Var.f246034e) && oy0.f.a(this.f246035f, x60Var.f246035f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new x60();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f246035f;
        LinkedList linkedList2 = this.f246034e;
        boolean[] zArr = this.f246036g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f246033d);
            }
            aVar.g(3, 1, linkedList2);
            aVar.g(4, 2, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return (zArr[1] ? 0 + gl5.a.h(1, this.f246033d) : 0) + gl5.a.g(3, 1, linkedList2) + gl5.a.g(4, 2, linkedList);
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
            this.f246033d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 3) {
            linkedList2.add(aVar3.k(iIntValue));
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        linkedList.add(Integer.valueOf(aVar3.g(iIntValue)));
        zArr[4] = true;
        return 0;
    }
}
