package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class fs6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public xq6 f399355d;

    /* renamed from: e, reason: collision with root package name */
    public int f399356e;

    /* renamed from: f, reason: collision with root package name */
    public int f399357f;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof fs6)) {
            return false;
        }
        fs6 fs6Var = (fs6) fVar;
        return oy0.f.a(this.f399355d, fs6Var.f399355d) && oy0.f.a(Integer.valueOf(this.f399356e), Integer.valueOf(fs6Var.f399356e)) && oy0.f.a(Integer.valueOf(this.f399357f), Integer.valueOf(fs6Var.f399357f));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            xq6 xq6Var = this.f399355d;
            if (xq6Var != null) {
                aVar.i(1, xq6Var.computeSize());
                this.f399355d.writeFields(aVar);
            }
            aVar.e(2, this.f399356e);
            aVar.e(3, this.f399357f);
            return 0;
        }
        if (i16 == 1) {
            xq6 xq6Var2 = this.f399355d;
            return (xq6Var2 != null ? 0 + gl5.a.i(1, xq6Var2.computeSize()) : 0) + gl5.a.e(2, this.f399356e) + gl5.a.e(3, this.f399357f);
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
        fs6 fs6Var = (fs6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                fs6Var.f399356e = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 3) {
                return -1;
            }
            fs6Var.f399357f = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr = (byte[]) linkedListJ.get(i17);
            xq6 xq6Var3 = new xq6();
            if (bArr != null && bArr.length > 0) {
                xq6Var3.parseFrom(bArr);
            }
            fs6Var.f399355d = xq6Var3;
        }
        return 0;
    }
}
