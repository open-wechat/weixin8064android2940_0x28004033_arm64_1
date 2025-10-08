package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class vf0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f412463d;

    /* renamed from: e, reason: collision with root package name */
    public int f412464e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f412465f = new LinkedList();

    static {
        new vf0();
    }

    @Override // com.tencent.mm.protobuf.f
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public vf0 parseFrom(byte[] bArr) {
        return (vf0) super.parseFrom(bArr);
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof vf0)) {
            return false;
        }
        vf0 vf0Var = (vf0) fVar;
        return oy0.f.a(this.f412463d, vf0Var.f412463d) && oy0.f.a(Integer.valueOf(this.f412464e), Integer.valueOf(vf0Var.f412464e)) && oy0.f.a(this.f412465f, vf0Var.f412465f);
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new vf0();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f412465f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f412463d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f412464e);
            aVar.g(3, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f412463d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.e(2, this.f412464e) + gl5.a.g(3, 8, linkedList);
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
            this.f412463d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            this.f412464e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            cv3 cv3Var = new cv3();
            if (bArr != null && bArr.length > 0) {
                cv3Var.parseFrom(bArr);
            }
            linkedList.add(cv3Var);
        }
        return 0;
    }
}
