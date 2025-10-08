package gf5;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class u90 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f244960d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f244961e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f244962f = new boolean[3];

    static {
        new u90();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public u90 parseFrom(byte[] bArr) {
        return (u90) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof u90)) {
            return false;
        }
        u90 u90Var = (u90) fVar;
        return oy0.f.a(Long.valueOf(this.f244960d), Long.valueOf(u90Var.f244960d)) && oy0.f.a(this.f244961e, u90Var.f244961e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new u90();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f244961e;
        boolean[] zArr = this.f244962f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            if (zArr[1]) {
                aVar.h(1, this.f244960d);
            }
            aVar.g(2, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            return (zArr[1] ? 0 + gl5.a.h(1, this.f244960d) : 0) + gl5.a.g(2, 8, linkedList);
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
            this.f244960d = aVar3.i(iIntValue);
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
            v90 v90Var = new v90();
            if (bArr != null && bArr.length > 0) {
                v90Var.parseFrom(bArr);
            }
            linkedList.add(v90Var);
        }
        zArr[2] = true;
        return 0;
    }
}
