package vv2;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class v4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f386839d;

    /* renamed from: e */
    public final LinkedList f386840e = new LinkedList();

    /* renamed from: f */
    public String f386841f;

    /* renamed from: g */
    public String f386842g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v4)) {
            return false;
        }
        v4 v4Var = (v4) fVar;
        return oy0.f.a(this.f386839d, v4Var.f386839d) && oy0.f.a(this.f386840e, v4Var.f386840e) && oy0.f.a(this.f386841f, v4Var.f386841f) && oy0.f.a(this.f386842g, v4Var.f386842g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386840e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386839d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 8, linkedList);
            String str2 = this.f386841f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f386842g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f386839d;
            int iJ = (str4 != null ? 0 + gl5.a.j(1, str4) : 0) + gl5.a.g(2, 8, linkedList);
            String str5 = this.f386841f;
            if (str5 != null) {
                iJ += gl5.a.j(3, str5);
            }
            String str6 = this.f386842g;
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
        v4 v4Var = (v4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            v4Var.f386839d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 2) {
            if (iIntValue == 3) {
                v4Var.f386841f = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            v4Var.f386842g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            i1 i1Var = new i1();
            if (bArr2 != null && bArr2.length > 0) {
                i1Var.parseFrom(bArr2);
            }
            v4Var.f386840e.add(i1Var);
        }
        return 0;
    }
}
