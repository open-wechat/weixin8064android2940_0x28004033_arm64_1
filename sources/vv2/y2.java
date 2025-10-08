package vv2;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class y2 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f386917d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f386918e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f386919f;

    /* renamed from: g, reason: collision with root package name */
    public String f386920g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof y2)) {
            return false;
        }
        y2 y2Var = (y2) fVar;
        return oy0.f.a(this.f386917d, y2Var.f386917d) && oy0.f.a(this.f386918e, y2Var.f386918e) && oy0.f.a(this.f386919f, y2Var.f386919f) && oy0.f.a(this.f386920g, y2Var.f386920g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386918e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386917d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            String str2 = this.f386919f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f386920g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f386917d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.g(2, 8, linkedList);
            String str5 = this.f386919f;
            if (str5 != null) {
                iJ += gl5.a.j(3, str5);
            }
            String str6 = this.f386920g;
            return str6 != null ? iJ + gl5.a.j(4, str6) : iJ;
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
        y2 y2Var = (y2) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            y2Var.f386917d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                y2Var.f386919f = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            y2Var.f386920g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            z2 z2Var = new z2();
            if (bArr2 != null && bArr2.length > 0) {
                z2Var.parseFrom(bArr2);
            }
            y2Var.f386918e.add(z2Var);
        }
        return 0;
    }
}
