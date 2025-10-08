package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class x17 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public w17 f413937d;

    /* renamed from: e, reason: collision with root package name */
    public hy f413938e;

    /* renamed from: f, reason: collision with root package name */
    public int f413939f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof x17)) {
            return false;
        }
        x17 x17Var = (x17) fVar;
        return oy0.f.a(this.f413937d, x17Var.f413937d) && oy0.f.a(this.f413938e, x17Var.f413938e) && oy0.f.a(Integer.valueOf(this.f413939f), Integer.valueOf(x17Var.f413939f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            w17 w17Var = this.f413937d;
            if (w17Var != null) {
                aVar.i(1, w17Var.computeSize());
                this.f413937d.writeFields(aVar);
            }
            hy hyVar = this.f413938e;
            if (hyVar != null) {
                aVar.i(2, hyVar.computeSize());
                this.f413938e.writeFields(aVar);
            }
            aVar.e(3, this.f413939f);
            return 0;
        }
        if (i16 == 1) {
            w17 w17Var2 = this.f413937d;
            int i17 = w17Var2 != null ? 0 + gl5.a.i(1, w17Var2.computeSize()) : 0;
            hy hyVar2 = this.f413938e;
            if (hyVar2 != null) {
                i17 += gl5.a.i(2, hyVar2.computeSize());
            }
            return i17 + gl5.a.e(3, this.f413939f);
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
        x17 x17Var = (x17) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                w17 w17Var3 = new w17();
                if (bArr != null && bArr.length > 0) {
                    w17Var3.parseFrom(bArr);
                }
                x17Var.f413937d = w17Var3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue != 3) {
                return -1;
            }
            x17Var.f413939f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            hy hyVar3 = new hy();
            if (bArr2 != null && bArr2.length > 0) {
                hyVar3.parseFrom(bArr2);
            }
            x17Var.f413938e = hyVar3;
        }
        return 0;
    }
}
