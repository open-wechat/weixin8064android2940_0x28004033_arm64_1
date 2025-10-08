package gf5;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class re extends com.tencent.mm.protobuf.f {

    /* renamed from: e, reason: collision with root package name */
    public ye f243997e;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f243996d = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f243998f = new boolean[3];

    static {
        new re();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public re parseFrom(byte[] bArr) {
        return (re) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof re)) {
            return false;
        }
        re reVar = (re) fVar;
        return oy0.f.a(this.f243996d, reVar.f243996d) && oy0.f.a(this.f243997e, reVar.f243997e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new re();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f243998f;
        LinkedList linkedList = this.f243996d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            ye yeVar = this.f243997e;
            if (yeVar != null && zArr[2]) {
                aVar.i(2, yeVar.computeSize());
                this.f243997e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            ye yeVar2 = this.f243997e;
            return (yeVar2 == null || !zArr[2]) ? iG : iG + gl5.a.i(2, yeVar2.computeSize());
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
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                s0 s0Var = new s0();
                if (bArr != null && bArr.length > 0) {
                    s0Var.parseFrom(bArr);
                }
                linkedList.add(s0Var);
            }
            zArr[1] = true;
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            ye yeVar3 = new ye();
            if (bArr2 != null && bArr2.length > 0) {
                yeVar3.parseFrom(bArr2);
            }
            this.f243997e = yeVar3;
        }
        zArr[2] = true;
        return 0;
    }
}
