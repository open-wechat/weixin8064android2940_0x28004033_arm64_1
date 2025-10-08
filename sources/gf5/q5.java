package gf5;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class q5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public LinkedList f243576d = new LinkedList();

    /* renamed from: e */
    public final boolean[] f243577e = new boolean[2];

    static {
        new q5();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b */
    public q5 parseFrom(byte[] bArr) {
        return (q5) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        return fVar != null && (fVar instanceof q5) && oy0.f.a(this.f243576d, ((q5) fVar).f243576d);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new q5();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ((ll5.a) objArr[0]).g(1, 8, this.f243576d);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.g(1, 8, this.f243576d) + 0;
        }
        if (i16 == 2) {
            this.f243576d.clear();
            hl5.a aVar = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
            for (int nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar); nextFieldNumber > 0; nextFieldNumber = com.tencent.mm.protobuf.f.getNextFieldNumber(aVar)) {
                if (!super.populateBuilderWithField(aVar, this, nextFieldNumber)) {
                    aVar.b();
                }
            }
            return 0;
        }
        if (i16 != 3) {
            return -1;
        }
        hl5.a aVar2 = (hl5.a) objArr[0];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            return -1;
        }
        LinkedList linkedListJ = aVar2.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            p5 p5Var = new p5();
            if (bArr != null && bArr.length > 0) {
                p5Var.parseFrom(bArr);
            }
            this.f243576d.add(p5Var);
        }
        this.f243577e[1] = true;
        return 0;
    }
}
