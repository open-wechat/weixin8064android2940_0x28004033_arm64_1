package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class oo5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f406705d;

    /* renamed from: e */
    public String f406706e;

    /* renamed from: f */
    public String f406707f;

    /* renamed from: g */
    public final LinkedList f406708g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof oo5)) {
            return false;
        }
        oo5 oo5Var = (oo5) fVar;
        return oy0.f.a(this.f406705d, oo5Var.f406705d) && oy0.f.a(this.f406706e, oo5Var.f406706e) && oy0.f.a(this.f406707f, oo5Var.f406707f) && oy0.f.a(this.f406708g, oo5Var.f406708g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f406708g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f406705d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f406706e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f406707f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.g(4, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f406705d;
            int iJ = str4 != null ? 0 + gl5.a.j(1, str4) : 0;
            String str5 = this.f406706e;
            if (str5 != null) {
                iJ += gl5.a.j(2, str5);
            }
            String str6 = this.f406707f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            return iJ + gl5.a.g(4, 8, linkedList);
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
        oo5 oo5Var = (oo5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            oo5Var.f406705d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            oo5Var.f406706e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            oo5Var.f406707f = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ = aVar3.j(iIntValue);
        int size = linkedListJ.size();
        for (int i17 = 0; i17 < size; i17++) {
            byte[] bArr2 = (byte[]) linkedListJ.get(i17);
            no5 no5Var = new no5();
            if (bArr2 != null && bArr2.length > 0) {
                no5Var.parseFrom(bArr2);
            }
            oo5Var.f406708g.add(no5Var);
        }
        return 0;
    }
}
