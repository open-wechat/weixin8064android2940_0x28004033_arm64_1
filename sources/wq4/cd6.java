package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class cd6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f396339d;

    /* renamed from: h, reason: collision with root package name */
    public int f396343h;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f396340e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f396341f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f396342g = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f396344i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cd6)) {
            return false;
        }
        cd6 cd6Var = (cd6) fVar;
        return oy0.f.a(this.f396339d, cd6Var.f396339d) && oy0.f.a(this.f396340e, cd6Var.f396340e) && oy0.f.a(this.f396341f, cd6Var.f396341f) && oy0.f.a(this.f396342g, cd6Var.f396342g) && oy0.f.a(Integer.valueOf(this.f396343h), Integer.valueOf(cd6Var.f396343h)) && oy0.f.a(this.f396344i, cd6Var.f396344i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f396344i;
        LinkedList linkedList2 = this.f396342g;
        LinkedList linkedList3 = this.f396341f;
        LinkedList linkedList4 = this.f396340e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f396339d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.g(2, 1, linkedList4);
            aVar.g(3, 8, linkedList3);
            aVar.g(4, 8, linkedList2);
            aVar.e(5, this.f396343h);
            aVar.g(6, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str2 = this.f396339d;
            return (str2 != null ? 0 + gl5.a.j(1, str2) : 0) + gl5.a.g(2, 1, linkedList4) + gl5.a.g(3, 8, linkedList3) + gl5.a.g(4, 8, linkedList2) + gl5.a.e(5, this.f396343h) + gl5.a.g(6, 8, linkedList);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList4.clear();
            linkedList3.clear();
            linkedList2.clear();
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
        cd6 cd6Var = (cd6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                cd6Var.f396339d = aVar3.k(iIntValue);
                return 0;
            case 2:
                cd6Var.f396340e.add(aVar3.k(iIntValue));
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    kd6 kd6Var = new kd6();
                    if (bArr2 != null && bArr2.length > 0) {
                        kd6Var.parseFrom(bArr2);
                    }
                    cd6Var.f396341f.add(kd6Var);
                }
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    md6 md6Var = new md6();
                    if (bArr3 != null && bArr3.length > 0) {
                        md6Var.parseFrom(bArr3);
                    }
                    cd6Var.f396342g.add(md6Var);
                }
                return 0;
            case 5:
                cd6Var.f396343h = aVar3.g(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    md6 md6Var2 = new md6();
                    if (bArr4 != null && bArr4.length > 0) {
                        md6Var2.parseFrom(bArr4);
                    }
                    cd6Var.f396344i.add(md6Var2);
                }
                return 0;
            default:
                return -1;
        }
    }
}
