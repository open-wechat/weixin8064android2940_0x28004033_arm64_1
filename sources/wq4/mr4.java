package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class mr4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f405113d;

    /* renamed from: e, reason: collision with root package name */
    public String f405114e;

    /* renamed from: f, reason: collision with root package name */
    public String f405115f;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f405116g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mr4)) {
            return false;
        }
        mr4 mr4Var = (mr4) fVar;
        return oy0.f.a(this.f405113d, mr4Var.f405113d) && oy0.f.a(this.f405114e, mr4Var.f405114e) && oy0.f.a(this.f405115f, mr4Var.f405115f) && oy0.f.a(this.f405116g, mr4Var.f405116g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f405116g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405113d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f405114e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f405115f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.g(4, 1, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f405113d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f405114e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f405115f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.g(4, 1, linkedList);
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
        mr4 mr4Var = (mr4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            mr4Var.f405113d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            mr4Var.f405114e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            mr4Var.f405115f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        mr4Var.f405116g.add(aVar3.k(iIntValue));
        return 0;
    }
}
