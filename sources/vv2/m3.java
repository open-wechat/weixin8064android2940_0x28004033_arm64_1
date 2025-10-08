package vv2;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class m3 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f386615d;

    /* renamed from: e */
    public String f386616e;

    /* renamed from: f */
    public final LinkedList f386617f = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof m3)) {
            return false;
        }
        m3 m3Var = (m3) fVar;
        return oy0.f.a(this.f386615d, m3Var.f386615d) && oy0.f.a(this.f386616e, m3Var.f386616e) && oy0.f.a(this.f386617f, m3Var.f386617f);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f386617f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f386615d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f386616e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.g(3, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str3 = this.f386615d;
            int iJ = str3 != null ? 0 + gl5.a.j(1, str3) : 0;
            String str4 = this.f386616e;
            if (str4 != null) {
                iJ += gl5.a.j(2, str4);
            }
            return iJ + gl5.a.g(3, 1, linkedList);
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
        m3 m3Var = (m3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            m3Var.f386615d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            m3Var.f386616e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 3) {
            return -1;
        }
        m3Var.f386617f.add(aVar3.k(iIntValue));
        return 0;
    }
}
