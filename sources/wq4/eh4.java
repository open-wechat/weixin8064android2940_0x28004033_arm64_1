package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class eh4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f398203d;

    /* renamed from: e, reason: collision with root package name */
    public hh4 f398204e;

    /* renamed from: f, reason: collision with root package name */
    public fh4 f398205f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof eh4)) {
            return false;
        }
        eh4 eh4Var = (eh4) fVar;
        return oy0.f.a(Integer.valueOf(this.f398203d), Integer.valueOf(eh4Var.f398203d)) && oy0.f.a(this.f398204e, eh4Var.f398204e) && oy0.f.a(this.f398205f, eh4Var.f398205f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f398203d);
            hh4 hh4Var = this.f398204e;
            if (hh4Var != null) {
                aVar.i(2, hh4Var.computeSize());
                this.f398204e.writeFields(aVar);
            }
            fh4 fh4Var = this.f398205f;
            if (fh4Var != null) {
                aVar.i(101, fh4Var.computeSize());
                this.f398205f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f398203d) + 0;
            hh4 hh4Var2 = this.f398204e;
            if (hh4Var2 != null) {
                iE += gl5.a.i(2, hh4Var2.computeSize());
            }
            fh4 fh4Var2 = this.f398205f;
            return fh4Var2 != null ? iE + gl5.a.i(101, fh4Var2.computeSize()) : iE;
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
        eh4 eh4Var = (eh4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            eh4Var.f398203d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr = (byte[]) linkedListJ.get(i17);
                hh4 hh4Var3 = new hh4();
                if (bArr != null && bArr.length > 0) {
                    hh4Var3.parseFrom(bArr);
                }
                eh4Var.f398204e = hh4Var3;
            }
            return 0;
        }
        if (iIntValue != 101) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
            fh4 fh4Var3 = new fh4();
            if (bArr2 != null && bArr2.length > 0) {
                fh4Var3.parseFrom(bArr2);
            }
            eh4Var.f398205f = fh4Var3;
        }
        return 0;
    }
}
