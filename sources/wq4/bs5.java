package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class bs5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f395903d;

    /* renamed from: e, reason: collision with root package name */
    public String f395904e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f395905f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public int f395906g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof bs5)) {
            return false;
        }
        bs5 bs5Var = (bs5) fVar;
        return oy0.f.a(Long.valueOf(this.f395903d), Long.valueOf(bs5Var.f395903d)) && oy0.f.a(this.f395904e, bs5Var.f395904e) && oy0.f.a(this.f395905f, bs5Var.f395905f) && oy0.f.a(Integer.valueOf(this.f395906g), Integer.valueOf(bs5Var.f395906g));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f395905f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f395903d);
            String str = this.f395904e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 1, linkedList);
            aVar.e(4, this.f395906g);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f395903d) + 0;
            String str2 = this.f395904e;
            if (str2 != null) {
                iH += gl5.a.j(2, str2);
            }
            return iH + gl5.a.g(3, 1, linkedList) + gl5.a.e(4, this.f395906g);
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
        bs5 bs5Var = (bs5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            bs5Var.f395903d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            bs5Var.f395904e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            bs5Var.f395905f.add(aVar3.k(iIntValue));
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        bs5Var.f395906g = aVar3.g(iIntValue);
        return 0;
    }
}
