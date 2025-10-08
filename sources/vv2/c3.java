package vv2;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class c3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f386312d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f386313e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public String f386314f;

    /* renamed from: g, reason: collision with root package name */
    public String f386315g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c3)) {
            return false;
        }
        c3 c3Var = (c3) fVar;
        return oy0.f.a(this.f386312d, c3Var.f386312d) && oy0.f.a(this.f386313e, c3Var.f386313e) && oy0.f.a(this.f386314f, c3Var.f386314f) && oy0.f.a(this.f386315g, c3Var.f386315g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386313e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386312d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            String str2 = this.f386314f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f386315g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f386312d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.g(2, 8, linkedList);
            String str5 = this.f386314f;
            if (str5 != null) {
                iJ += gl5.a.j(3, str5);
            }
            String str6 = this.f386315g;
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
        c3 c3Var = (c3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            c3Var.f386312d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                c3Var.f386314f = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            c3Var.f386315g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            d3 d3Var = new d3();
            if (bArr2 != null && bArr2.length > 0) {
                d3Var.parseFrom(bArr2);
            }
            c3Var.f386313e.add(d3Var);
        }
        return 0;
    }
}
