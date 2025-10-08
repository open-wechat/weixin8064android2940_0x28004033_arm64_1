package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class j50 extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public String f241221e;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f241220d = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f241222f = new boolean[3];

    static {
        new j50();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public j50 parseFrom(byte[] bArr) {
        return (j50) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof j50)) {
            return false;
        }
        j50 j50Var = (j50) fVar;
        return oy0.f.a(this.f241220d, j50Var.f241220d) && oy0.f.a(this.f241221e, j50Var.f241221e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new j50();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f241222f;
        LinkedList linkedList = this.f241220d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            String str = this.f241221e;
            if (str != null && zArr[2]) {
                aVar.j(2, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            String str2 = this.f241221e;
            return (str2 == null || !zArr[2]) ? iG : iG + gl5.a.j(2, str2);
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
            this.f241221e = aVar3.k(iIntValue);
            zArr[2] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            i50 i50Var = new i50();
            if (bArr != null && bArr.length > 0) {
                i50Var.parseFrom(bArr);
            }
            linkedList.add(i50Var);
        }
        zArr[1] = true;
        return 0;
    }
}
