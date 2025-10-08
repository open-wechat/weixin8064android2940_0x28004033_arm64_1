package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class tx extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f411132d;

    /* renamed from: e, reason: collision with root package name */
    public int f411133e;

    /* renamed from: f, reason: collision with root package name */
    public String f411134f;

    /* renamed from: g, reason: collision with root package name */
    public String f411135g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedList f411136h = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tx)) {
            return false;
        }
        tx txVar = (tx) fVar;
        return oy0.f.a(Integer.valueOf(this.f411132d), Integer.valueOf(txVar.f411132d)) && oy0.f.a(Integer.valueOf(this.f411133e), Integer.valueOf(txVar.f411133e)) && oy0.f.a(this.f411134f, txVar.f411134f) && oy0.f.a(this.f411135g, txVar.f411135g) && oy0.f.a(this.f411136h, txVar.f411136h);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f411136h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f411132d);
            aVar.e(2, this.f411133e);
            String str = this.f411134f;
            if (str != null) {
                aVar.j(3, str);
            }
            String str2 = this.f411135g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            aVar.g(5, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f411132d) + 0 + gl5.a.e(2, this.f411133e);
            String str3 = this.f411134f;
            if (str3 != null) {
                iE += gl5.a.j(3, str3);
            }
            String str4 = this.f411135g;
            if (str4 != null) {
                iE += gl5.a.j(4, str4);
            }
            return iE + gl5.a.g(5, 8, linkedList);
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
        tx txVar = (tx) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            txVar.f411132d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            txVar.f411133e = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            txVar.f411134f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            txVar.f411135g = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 5) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            ux uxVar = new ux();
            if (bArr2 != null && bArr2.length > 0) {
                uxVar.parseFrom(bArr2);
            }
            txVar.f411136h.add(uxVar);
        }
        return 0;
    }
}
