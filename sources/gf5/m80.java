package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class m80 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f242252d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f242253e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f242254f = new boolean[3];

    static {
        new m80();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public m80 parseFrom(byte[] bArr) {
        return (m80) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m80)) {
            return false;
        }
        m80 m80Var = (m80) fVar;
        return oy0.f.a(Long.valueOf(this.f242252d), Long.valueOf(m80Var.f242252d)) && oy0.f.a(this.f242253e, m80Var.f242253e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new m80();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f242253e;
        boolean[] zArr = this.f242254f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f242252d);
            }
            aVar.g(2, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return (zArr[1] ? 0 + gl5.a.h(1, this.f242252d) : 0) + gl5.a.g(2, 8, linkedList);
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
            this.f242252d = aVar3.i(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            n80 n80Var = new n80();
            if (bArr != null && bArr.length > 0) {
                n80Var.parseFrom(bArr);
            }
            linkedList.add(n80Var);
        }
        zArr[2] = true;
        return 0;
    }
}
