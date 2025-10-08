package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class a60 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f394475d;

    /* renamed from: e, reason: collision with root package name */
    public g86 f394476e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f394477f = new LinkedList();

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f394478g = new LinkedList();

    /* renamed from: h, reason: collision with root package name */
    public String f394479h;

    /* renamed from: i, reason: collision with root package name */
    public String f394480i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof a60)) {
            return false;
        }
        a60 a60Var = (a60) fVar;
        return oy0.f.a(Integer.valueOf(this.f394475d), Integer.valueOf(a60Var.f394475d)) && oy0.f.a(this.f394476e, a60Var.f394476e) && oy0.f.a(this.f394477f, a60Var.f394477f) && oy0.f.a(this.f394478g, a60Var.f394478g) && oy0.f.a(this.f394479h, a60Var.f394479h) && oy0.f.a(this.f394480i, a60Var.f394480i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f394478g;
        LinkedList linkedList2 = this.f394477f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f394475d);
            g86 g86Var = this.f394476e;
            if (g86Var != null) {
                aVar.i(2, g86Var.computeSize());
                this.f394476e.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList2);
            aVar.g(4, 8, linkedList);
            String str = this.f394479h;
            if (str != null) {
                aVar.j(5, str);
            }
            String str2 = this.f394480i;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f394475d) + 0;
            g86 g86Var2 = this.f394476e;
            if (g86Var2 != null) {
                iE += gl5.a.i(2, g86Var2.computeSize());
            }
            int iG = iE + gl5.a.g(3, 8, linkedList2) + gl5.a.g(4, 8, linkedList);
            String str3 = this.f394479h;
            if (str3 != null) {
                iG += gl5.a.j(5, str3);
            }
            String str4 = this.f394480i;
            return str4 != null ? iG + gl5.a.j(6, str4) : iG;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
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
        a60 a60Var = (a60) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                a60Var.f394475d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    g86 g86Var3 = new g86();
                    if (bArr2 != null && bArr2.length > 0) {
                        g86Var3.parseFrom(bArr2);
                    }
                    a60Var.f394476e = g86Var3;
                }
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    g86 g86Var4 = new g86();
                    if (bArr3 != null && bArr3.length > 0) {
                        g86Var4.parseFrom(bArr3);
                    }
                    a60Var.f394477f.add(g86Var4);
                }
                return 0;
            case 4:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    g86 g86Var5 = new g86();
                    if (bArr4 != null && bArr4.length > 0) {
                        g86Var5.parseFrom(bArr4);
                    }
                    a60Var.f394478g.add(g86Var5);
                }
                return 0;
            case 5:
                a60Var.f394479h = aVar3.k(iIntValue);
                return 0;
            case 6:
                a60Var.f394480i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
