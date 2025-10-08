package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class hp6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f400954d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f400955e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof hp6)) {
            return false;
        }
        hp6 hp6Var = (hp6) fVar;
        return oy0.f.a(Integer.valueOf(this.f400954d), Integer.valueOf(hp6Var.f400954d)) && oy0.f.a(this.f400955e, hp6Var.f400955e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f400954d);
            aVar.g(2, 8, this.f400955e);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.e(1, this.f400954d) + 0 + gl5.a.g(2, 8, this.f400955e);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f400955e.clear();
            hl5.a aVar2 = new hl5.a(bArr, com.tencent.mm.protobuf.f.unknownTagHandler);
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
        hp6 hp6Var = (hp6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            hp6Var.f400954d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            gp6 gp6Var = new gp6();
            if (bArr2 != null && bArr2.length > 0) {
                gp6Var.parseFrom(bArr2);
            }
            hp6Var.f400955e.add(gp6Var);
        }
        return 0;
    }
}
