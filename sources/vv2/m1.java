package vv2;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class m1 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public final LinkedList f386605d = new LinkedList();

    /* renamed from: e */
    public String f386606e;

    /* renamed from: f */
    public String f386607f;

    /* renamed from: g */
    public String f386608g;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m1)) {
            return false;
        }
        m1 m1Var = (m1) fVar;
        return oy0.f.a(this.f386605d, m1Var.f386605d) && oy0.f.a(this.f386606e, m1Var.f386606e) && oy0.f.a(this.f386607f, m1Var.f386607f) && oy0.f.a(this.f386608g, m1Var.f386608g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386605d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            String str = this.f386606e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f386607f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f386608g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            String str4 = this.f386606e;
            if (str4 != null) {
                iG += gl5.a.j(2, str4);
            }
            String str5 = this.f386607f;
            if (str5 != null) {
                iG += gl5.a.j(3, str5);
            }
            String str6 = this.f386608g;
            return str6 != null ? iG + gl5.a.j(4, str6) : iG;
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
        m1 m1Var = (m1) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue != 1) {
            if (iIntValue == 2) {
                m1Var.f386606e = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue == 3) {
                m1Var.f386607f = aVar3.k(iIntValue);
                return 0;
            }
            if (iIntValue != 4) {
                return -1;
            }
            m1Var.f386608g = aVar3.k(iIntValue);
            return 0;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            o0 o0Var = new o0();
            if (bArr2 != null && bArr2.length > 0) {
                o0Var.parseFrom(bArr2);
            }
            m1Var.f386605d.add(o0Var);
        }
        return 0;
    }
}
