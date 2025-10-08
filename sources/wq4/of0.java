package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class of0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public gg0 f406527d;

    /* renamed from: e, reason: collision with root package name */
    public pf0 f406528e;

    static {
        new of0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public of0 parseFrom(byte[] bArr) {
        return (of0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof of0)) {
            return false;
        }
        of0 of0Var = (of0) fVar;
        return oy0.f.a(this.f406527d, of0Var.f406527d) && oy0.f.a(this.f406528e, of0Var.f406528e);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new of0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            gg0 gg0Var = this.f406527d;
            if (gg0Var != null) {
                aVar.i(1, gg0Var.computeSize());
                this.f406527d.writeFields(aVar);
            }
            pf0 pf0Var = this.f406528e;
            if (pf0Var != null) {
                aVar.i(2, pf0Var.computeSize());
                this.f406528e.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            gg0 gg0Var2 = this.f406527d;
            int i17 = gg0Var2 != null ? 0 + gl5.a.i(1, gg0Var2.computeSize()) : 0;
            pf0 pf0Var2 = this.f406528e;
            return pf0Var2 != null ? i17 + gl5.a.i(2, pf0Var2.computeSize()) : i17;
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
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                gg0 gg0Var3 = new gg0();
                if (bArr != null && bArr.length > 0) {
                    gg0Var3.parseFrom(bArr);
                }
                this.f406527d = gg0Var3;
            }
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i19 = 0; i19 < size2; i19++) {
            byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
            pf0 pf0Var3 = new pf0();
            if (bArr2 != null && bArr2.length > 0) {
                pf0Var3.parseFrom(bArr2);
            }
            this.f406528e = pf0Var3;
        }
        return 0;
    }
}
