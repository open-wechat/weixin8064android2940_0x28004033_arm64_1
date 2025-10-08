package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class c53 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f396163d;

    /* renamed from: e, reason: collision with root package name */
    public int f396164e;

    /* renamed from: f, reason: collision with root package name */
    public vd6 f396165f;

    static {
        new c53();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c53)) {
            return false;
        }
        c53 c53Var = (c53) fVar;
        return oy0.f.a(this.f396163d, c53Var.f396163d) && oy0.f.a(Integer.valueOf(this.f396164e), Integer.valueOf(c53Var.f396164e)) && oy0.f.a(this.f396165f, c53Var.f396165f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new c53();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396163d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f396164e);
            vd6 vd6Var = this.f396165f;
            if (vd6Var != null) {
                aVar.i(3, vd6Var.computeSize());
                this.f396165f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f396163d;
            int iJ = (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f396164e);
            vd6 vd6Var2 = this.f396165f;
            return vd6Var2 != null ? iJ + gl5.a.i(3, vd6Var2.computeSize()) : iJ;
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
        if (iIntValue == 1) {
            this.f396163d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f396164e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            vd6 vd6Var3 = new vd6();
            if (bArr != null && bArr.length > 0) {
                vd6Var3.parseFrom(bArr);
            }
            this.f396165f = vd6Var3;
        }
        return 0;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (c53) super.parseFrom(bArr);
    }
}
