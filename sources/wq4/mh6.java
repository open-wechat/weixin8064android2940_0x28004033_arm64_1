package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class mh6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f404914d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f404915e = new LinkedList();

    static {
        new mh6();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mh6)) {
            return false;
        }
        mh6 mh6Var = (mh6) fVar;
        return oy0.f.a(Integer.valueOf(this.f404914d), Integer.valueOf(mh6Var.f404914d)) && oy0.f.a(this.f404915e, mh6Var.f404915e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new mh6();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f404915e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f404914d);
            aVar.g(2, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f404914d) + 0 + gl5.a.g(2, 1, linkedList);
        }
        if (i16 == 2) {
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
            this.f404914d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        linkedList.add(aVar3.k(iIntValue));
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (mh6) super.parseFrom(bArr);
    }
}
