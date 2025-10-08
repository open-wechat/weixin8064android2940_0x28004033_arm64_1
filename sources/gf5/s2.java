package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class s2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public boolean f244134d;

    /* renamed from: e */
    public final LinkedList f244135e = new LinkedList();

    /* renamed from: f */
    public final LinkedList f244136f = new LinkedList();

    /* renamed from: g */
    public final LinkedList f244137g = new LinkedList();

    /* renamed from: h */
    public final boolean[] f244138h = new boolean[5];

    static {
        new s2();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public s2 parseFrom(byte[] bArr) {
        return (s2) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s2)) {
            return false;
        }
        s2 s2Var = (s2) fVar;
        return oy0.f.a(Boolean.valueOf(this.f244134d), Boolean.valueOf(s2Var.f244134d)) && oy0.f.a(this.f244135e, s2Var.f244135e) && oy0.f.a(this.f244136f, s2Var.f244136f) && oy0.f.a(this.f244137g, s2Var.f244137g);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new s2();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f244137g;
        LinkedList linkedList2 = this.f244136f;
        LinkedList linkedList3 = this.f244135e;
        boolean[] zArr = this.f244138h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.a(1, this.f244134d);
            }
            aVar.g(2, 2, linkedList3);
            aVar.g(3, 2, linkedList2);
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return (zArr[1] ? 0 + gl5.a.a(1, this.f244134d) : 0) + gl5.a.g(2, 2, linkedList3) + gl5.a.g(3, 2, linkedList2) + gl5.a.g(4, 8, linkedList);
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
            this.f244134d = aVar3.c(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue == 2) {
            linkedList3.add(Integer.valueOf(aVar3.g(iIntValue)));
            zArr[2] = true;
            return 0;
        }
        if (iIntValue == 3) {
            linkedList2.add(Integer.valueOf(aVar3.g(iIntValue)));
            zArr[3] = true;
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            r2 r2Var = new r2();
            if (bArr != null && bArr.length > 0) {
                r2Var.parseFrom(bArr);
            }
            linkedList.add(r2Var);
        }
        zArr[4] = true;
        return 0;
    }
}
