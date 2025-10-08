package gf5;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class z5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public s4 f246563d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean[] f246564e = new boolean[2];

    static {
        new z5();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public z5 parseFrom(byte[] bArr) {
        return (z5) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof z5) && oy0.f.a(this.f246563d, ((z5) fVar).f246563d);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new z5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        boolean[] zArr = this.f246564e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            s4 s4Var = this.f246563d;
            if (s4Var != null && zArr[1]) {
                aVar.i(1, s4Var.computeSize());
                this.f246563d.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            s4 s4Var2 = this.f246563d;
            if (s4Var2 == null || !zArr[1]) {
                return 0;
            }
            return 0 + gl5.a.i(1, s4Var2.computeSize());
        }
        if (i16 == 2) {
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
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            s4 s4Var3 = new s4();
            if (bArr != null && bArr.length > 0) {
                s4Var3.parseFrom(bArr);
            }
            this.f246563d = s4Var3;
        }
        zArr[1] = true;
        return 0;
    }
}
