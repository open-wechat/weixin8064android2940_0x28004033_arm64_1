package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class g90 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f240276d;

    /* renamed from: f, reason: collision with root package name */
    public String f240278f;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f240277e = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f240279g = new boolean[4];

    static {
        new g90();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public g90 parseFrom(byte[] bArr) {
        return (g90) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof g90)) {
            return false;
        }
        g90 g90Var = (g90) fVar;
        return oy0.f.a(this.f240276d, g90Var.f240276d) && oy0.f.a(this.f240277e, g90Var.f240277e) && oy0.f.a(this.f240278f, g90Var.f240278f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new g90();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f240277e;
        boolean[] zArr = this.f240279g;
        int iJ = 0;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f240276d;
            if (str != null && zArr[1]) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            String str2 = this.f240278f;
            if (str2 != null && zArr[3]) {
                aVar.j(3, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f240276d;
            if (str3 != null && zArr[1]) {
                iJ = 0 + gl5.a.j(1, str3);
            }
            int iG = iJ + gl5.a.g(2, 8, linkedList);
            String str4 = this.f240278f;
            return (str4 == null || !zArr[3]) ? iG : iG + gl5.a.j(3, str4);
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
            this.f240276d = aVar3.k(iIntValue);
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            this.f240278f = aVar3.k(iIntValue);
            zArr[3] = true;
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            a90 a90Var = new a90();
            if (bArr != null && bArr.length > 0) {
                a90Var.parseFrom(bArr);
            }
            linkedList.add(a90Var);
        }
        zArr[2] = true;
        return 0;
    }
}
