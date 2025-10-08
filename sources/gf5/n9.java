package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class n9 extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public int f242700e;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f242699d = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f242701f = new boolean[3];

    static {
        new n9();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public n9 parseFrom(byte[] bArr) {
        return (n9) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof n9)) {
            return false;
        }
        n9 n9Var = (n9) fVar;
        return oy0.f.a(this.f242699d, n9Var.f242699d) && oy0.f.a(Integer.valueOf(this.f242700e), Integer.valueOf(n9Var.f242700e));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new n9();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f242701f;
        LinkedList linkedList = this.f242699d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            if (zArr[2]) {
                aVar.e(2, this.f242700e);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            return zArr[2] ? iG + gl5.a.e(2, this.f242700e) : iG;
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
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                return -1;
            }
            this.f242700e = aVar3.g(iIntValue);
            zArr[2] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            o9 o9Var = new o9();
            if (bArr != null && bArr.length > 0) {
                o9Var.parseFrom(bArr);
            }
            linkedList.add(o9Var);
        }
        zArr[1] = true;
        return 0;
    }
}
