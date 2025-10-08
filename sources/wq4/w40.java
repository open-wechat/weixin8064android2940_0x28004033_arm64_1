package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class w40 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f413140d;

    /* renamed from: e, reason: collision with root package name */
    public long f413141e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f413142f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public int f413143g;

    /* renamed from: h, reason: collision with root package name */
    public int f413144h;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w40)) {
            return false;
        }
        w40 w40Var = (w40) fVar;
        return oy0.f.a(Long.valueOf(this.f413140d), Long.valueOf(w40Var.f413140d)) && oy0.f.a(Long.valueOf(this.f413141e), Long.valueOf(w40Var.f413141e)) && oy0.f.a(this.f413142f, w40Var.f413142f) && oy0.f.a(Integer.valueOf(this.f413143g), Integer.valueOf(w40Var.f413143g)) && oy0.f.a(Integer.valueOf(this.f413144h), Integer.valueOf(w40Var.f413144h));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413142f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f413140d);
            aVar.h(2, this.f413141e);
            aVar.g(3, 8, linkedList);
            aVar.e(4, this.f413143g);
            aVar.e(5, this.f413144h);
            return 0;
        }
        if (i16 == 1) {
            return gl5.a.h(1, this.f413140d) + 0 + gl5.a.h(2, this.f413141e) + gl5.a.g(3, 8, linkedList) + gl5.a.e(4, this.f413143g) + gl5.a.e(5, this.f413144h);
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
        w40 w40Var = (w40) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            w40Var.f413140d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            w40Var.f413141e = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            if (iIntValue == 4) {
                w40Var.f413143g = aVar3.g(iIntValue);
                return 0;
            }
            if (iIntValue != 5) {
                return -1;
            }
            w40Var.f413144h = aVar3.g(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            v40 v40Var = new v40();
            if (bArr2 != null && bArr2.length > 0) {
                v40Var.parseFrom(bArr2);
            }
            w40Var.f413142f.add(v40Var);
        }
        return 0;
    }
}
