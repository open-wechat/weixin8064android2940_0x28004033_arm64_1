package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class lk extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f404113d;

    /* renamed from: e, reason: collision with root package name */
    public String f404114e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f404115f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public LinkedList f404116g = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof lk)) {
            return false;
        }
        lk lkVar = (lk) fVar;
        return oy0.f.a(Integer.valueOf(this.f404113d), Integer.valueOf(lkVar.f404113d)) && oy0.f.a(this.f404114e, lkVar.f404114e) && oy0.f.a(this.f404115f, lkVar.f404115f) && oy0.f.a(this.f404116g, lkVar.f404116g);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f404115f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f404113d);
            String str = this.f404114e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 8, linkedList);
            aVar.g(4, 8, this.f404116g);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f404113d) + 0;
            String str2 = this.f404114e;
            if (str2 != null) {
                iE += gl5.a.j(2, str2);
            }
            return iE + gl5.a.g(3, 8, linkedList) + gl5.a.g(4, 8, this.f404116g);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
            this.f404116g.clear();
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
        lk lkVar = (lk) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            lkVar.f404113d = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 2) {
            lkVar.f404114e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i17 = 0; i17 < size; i17++) {
                byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                io5 io5Var = new io5();
                if (bArr2 != null && bArr2.length > 0) {
                    io5Var.parseFrom(bArr2);
                }
                lkVar.f404115f.add(io5Var);
            }
            return 0;
        }
        if (iIntValue != 4) {
            return -1;
        }
        LinkedList linkedListJ2 = aVar3.j(iIntValue);
        int size2 = linkedListJ2.size();
        for (int i18 = 0; i18 < size2; i18++) {
            byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
            io5 io5Var2 = new io5();
            if (bArr3 != null && bArr3.length > 0) {
                io5Var2.parseFrom(bArr3);
            }
            lkVar.f404116g.add(io5Var2);
        }
        return 0;
    }
}
