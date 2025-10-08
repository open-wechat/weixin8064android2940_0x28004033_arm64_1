package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class ja0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f402195d;

    /* renamed from: e, reason: collision with root package name */
    public String f402196e;

    /* renamed from: f, reason: collision with root package name */
    public ia0 f402197f;

    static {
        new ja0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public ja0 parseFrom(byte[] bArr) {
        return (ja0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ja0)) {
            return false;
        }
        ja0 ja0Var = (ja0) fVar;
        return oy0.f.a(this.f402195d, ja0Var.f402195d) && oy0.f.a(this.f402196e, ja0Var.f402196e) && oy0.f.a(this.f402197f, ja0Var.f402197f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ja0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f402195d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f402196e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            ia0 ia0Var = this.f402197f;
            if (ia0Var != null) {
                aVar.i(3, ia0Var.computeSize());
                this.f402197f.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f402195d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f402196e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            ia0 ia0Var2 = this.f402197f;
            return ia0Var2 != null ? iJ + gl5.a.i(3, ia0Var2.computeSize()) : iJ;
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
            this.f402195d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f402196e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            ia0 ia0Var3 = new ia0();
            if (bArr != null && bArr.length > 0) {
                ia0Var3.parseFrom(bArr);
            }
            this.f402197f = ia0Var3;
        }
        return 0;
    }
}
