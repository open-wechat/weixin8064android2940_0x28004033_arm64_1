package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class px5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f407745d;

    /* renamed from: e, reason: collision with root package name */
    public String f407746e;

    /* renamed from: f, reason: collision with root package name */
    public int f407747f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f407748g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof px5)) {
            return false;
        }
        px5 px5Var = (px5) fVar;
        return oy0.f.a(Long.valueOf(this.f407745d), Long.valueOf(px5Var.f407745d)) && oy0.f.a(this.f407746e, px5Var.f407746e) && oy0.f.a(Integer.valueOf(this.f407747f), Integer.valueOf(px5Var.f407747f)) && oy0.f.a(this.f407748g, px5Var.f407748g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f407748g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f407745d);
            String str = this.f407746e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f407747f);
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f407745d) + 0;
            String str2 = this.f407746e;
            if (str2 != null) {
                iH += gl5.a.j(2, str2);
            }
            return iH + gl5.a.e(3, this.f407747f) + gl5.a.g(4, 8, linkedList);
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
        px5 px5Var = (px5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            px5Var.f407745d = aVar3.i(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            px5Var.f407746e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            px5Var.f407747f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            oh5 oh5Var = new oh5();
            if (bArr2 != null && bArr2.length > 0) {
                oh5Var.b(bArr2);
            }
            px5Var.f407748g.add(oh5Var);
        }
        return 0;
    }
}
