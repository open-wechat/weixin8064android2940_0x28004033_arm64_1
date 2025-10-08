package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class rb4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f408940d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f408941e = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof rb4)) {
            return false;
        }
        rb4 rb4Var = (rb4) fVar;
        return oy0.f.a(this.f408940d, rb4Var.f408940d) && oy0.f.a(this.f408941e, rb4Var.f408941e);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408940d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 1, this.f408941e);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f408940d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.g(2, 1, this.f408941e);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f408941e.clear();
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
        rb4 rb4Var = (rb4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            rb4Var.f408940d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            return -1;
        }
        rb4Var.f408941e.add(aVar3.k(iIntValue));
        return 0;
    }
}
