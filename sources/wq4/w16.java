package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class w16 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f413072d;

    /* renamed from: e, reason: collision with root package name */
    public int f413073e;

    /* renamed from: f, reason: collision with root package name */
    public int f413074f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f413075g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f413076h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f413077i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public String f413078m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof w16)) {
            return false;
        }
        w16 w16Var = (w16) fVar;
        return oy0.f.a(Long.valueOf(this.f413072d), Long.valueOf(w16Var.f413072d)) && oy0.f.a(Integer.valueOf(this.f413073e), Integer.valueOf(w16Var.f413073e)) && oy0.f.a(Integer.valueOf(this.f413074f), Integer.valueOf(w16Var.f413074f)) && oy0.f.a(Boolean.valueOf(this.f413075g), Boolean.valueOf(w16Var.f413075g)) && oy0.f.a(this.f413076h, w16Var.f413076h) && oy0.f.a(this.f413077i, w16Var.f413077i) && oy0.f.a(this.f413078m, w16Var.f413078m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413077i;
        LinkedList linkedList2 = this.f413076h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f413072d);
            aVar.e(2, this.f413073e);
            aVar.e(3, this.f413074f);
            aVar.a(4, this.f413075g);
            aVar.g(5, 1, linkedList2);
            aVar.g(6, 1, linkedList);
            String str = this.f413078m;
            if (str != null) {
                aVar.j(7, str);
            }
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f413072d) + 0 + gl5.a.e(2, this.f413073e) + gl5.a.e(3, this.f413074f) + gl5.a.a(4, this.f413075g) + gl5.a.g(5, 1, linkedList2) + gl5.a.g(6, 1, linkedList);
            String str2 = this.f413078m;
            return str2 != null ? iH + gl5.a.j(7, str2) : iH;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        w16 w16Var = (w16) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                w16Var.f413072d = aVar3.i(iIntValue);
                return 0;
            case 2:
                w16Var.f413073e = aVar3.g(iIntValue);
                return 0;
            case 3:
                w16Var.f413074f = aVar3.g(iIntValue);
                return 0;
            case 4:
                w16Var.f413075g = aVar3.c(iIntValue);
                return 0;
            case 5:
                w16Var.f413076h.add(aVar3.k(iIntValue));
                return 0;
            case 6:
                w16Var.f413077i.add(aVar3.k(iIntValue));
                return 0;
            case 7:
                w16Var.f413078m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
