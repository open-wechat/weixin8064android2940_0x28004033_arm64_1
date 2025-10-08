package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class dn extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f239378d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public final boolean[] f239379e = new boolean[2];

    static {
        new dn();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public dn parseFrom(byte[] bArr) {
        return (dn) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof dn) && oy0.f.a(this.f239378d, ((dn) fVar).f239378d);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new dn();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f239378d;
        if (i16 == 0) {
            ((ll5.a) objArr[0]).g(1, 5, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 5, linkedList) + 0;
        }
        if (i16 == 2) {
            linkedList.clear();
            hl5.a aVar = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar)) {
                if (!super.populateBuilderWithField(aVar, this, nextFieldNumber)) {
                    aVar.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar2 = (hl5.a) objArr[0];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        linkedList.add(Float.valueOf(aVar2.f(iIntValue)));
        this.f239379e[1] = true;
        return 0;
    }
}
