package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class bt4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public dg0 f395909d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f395910e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public int f395911f;

    static {
        new bt4();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public bt4 parseFrom(byte[] bArr) {
        return (bt4) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bt4)) {
            return false;
        }
        bt4 bt4Var = (bt4) fVar;
        return oy0.f.a(this.f395909d, bt4Var.f395909d) && oy0.f.a(this.f395910e, bt4Var.f395910e) && oy0.f.a(Integer.valueOf(this.f395911f), Integer.valueOf(bt4Var.f395911f));
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new bt4();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395910e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            dg0 dg0Var = this.f395909d;
            if (dg0Var != null) {
                aVar.i(1, dg0Var.computeSize());
                this.f395909d.writeFields(aVar);
            }
            aVar.g(2, 1, linkedList);
            aVar.e(3, this.f395911f);
            return 0;
        }
        if (i16 == 1) {
            dg0 dg0Var2 = this.f395909d;
            return (dg0Var2 != null ? 0 + gl5.a.i(1, dg0Var2.computeSize()) : 0) + gl5.a.g(2, 1, linkedList) + gl5.a.e(3, this.f395911f);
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
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                linkedList.add(aVar3.k(iIntValue));
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            this.f395911f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            dg0 dg0Var3 = new dg0();
            if (bArr != null && bArr.length > 0) {
                dg0Var3.parseFrom(bArr);
            }
            this.f395909d = dg0Var3;
        }
        return 0;
    }
}
