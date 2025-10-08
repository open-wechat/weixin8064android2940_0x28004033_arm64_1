package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class xv6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f414687d;

    /* renamed from: e, reason: collision with root package name */
    public long f414688e;

    /* renamed from: f, reason: collision with root package name */
    public String f414689f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f414690g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xv6)) {
            return false;
        }
        xv6 xv6Var = (xv6) fVar;
        return oy0.f.a(Long.valueOf(this.f414687d), Long.valueOf(xv6Var.f414687d)) && oy0.f.a(Long.valueOf(this.f414688e), Long.valueOf(xv6Var.f414688e)) && oy0.f.a(this.f414689f, xv6Var.f414689f) && oy0.f.a(this.f414690g, xv6Var.f414690g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f414690g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f414687d);
            aVar.h(2, this.f414688e);
            String str = this.f414689f;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f414687d) + 0 + gl5.a.h(2, this.f414688e);
            String str2 = this.f414689f;
            if (str2 != null) {
                iH += gl5.a.j(3, str2);
            }
            return iH + gl5.a.g(4, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        xv6 xv6Var = (xv6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            xv6Var.f414687d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            xv6Var.f414688e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            xv6Var.f414689f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            yv6 yv6Var = new yv6();
            if (bArr2 != null && bArr2.length > 0) {
                yv6Var.parseFrom(bArr2);
            }
            xv6Var.f414690g.add(yv6Var);
        }
        return 0;
    }
}
