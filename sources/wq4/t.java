package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class t extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f410352d;

    /* renamed from: e, reason: collision with root package name */
    public String f410353e;

    /* renamed from: f, reason: collision with root package name */
    public int f410354f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f410355g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof t)) {
            return false;
        }
        t tVar = (t) fVar;
        return oy0.f.a(this.f410352d, tVar.f410352d) && oy0.f.a(this.f410353e, tVar.f410353e) && oy0.f.a(Integer.valueOf(this.f410354f), Integer.valueOf(tVar.f410354f)) && oy0.f.a(this.f410355g, tVar.f410355g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f410355g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410352d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f410353e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f410354f);
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f410352d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f410353e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.e(3, this.f410354f) + gl5.a.g(4, 8, linkedList);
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
        t tVar = (t) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            tVar.f410352d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            tVar.f410353e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            tVar.f410354f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            b0 b0Var = new b0();
            if (bArr2 != null && bArr2.length > 0) {
                b0Var.parseFrom(bArr2);
            }
            tVar.f410355g.add(b0Var);
        }
        return 0;
    }
}
