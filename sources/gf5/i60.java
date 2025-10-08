package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class i60 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f240898d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f240899e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f240900f = new boolean[3];

    static {
        new i60();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public i60 parseFrom(byte[] bArr) {
        return (i60) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i60)) {
            return false;
        }
        i60 i60Var = (i60) fVar;
        return oy0.f.a(Integer.valueOf(this.f240898d), Integer.valueOf(i60Var.f240898d)) && oy0.f.a(this.f240899e, i60Var.f240899e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new i60();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f240899e;
        boolean[] zArr = this.f240900f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.e(1, this.f240898d);
            }
            aVar.g(2, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return (zArr[1] ? 0 + gl5.a.e(1, this.f240898d) : 0) + gl5.a.g(2, 8, linkedList);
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
            this.f240898d = aVar3.g(iIntValue);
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
            h60 h60Var = new h60();
            if (bArr != null && bArr.length > 0) {
                h60Var.parseFrom(bArr);
            }
            linkedList.add(h60Var);
        }
        zArr[2] = true;
        return 0;
    }
}
