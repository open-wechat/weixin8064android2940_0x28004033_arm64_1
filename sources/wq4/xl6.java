package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class xl6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f414458d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public String f414459e;

    /* renamed from: f, reason: collision with root package name */
    public int f414460f;

    /* renamed from: g, reason: collision with root package name */
    public String f414461g;

    /* renamed from: h, reason: collision with root package name */
    public String f414462h;

    /* renamed from: i, reason: collision with root package name */
    public int f414463i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xl6)) {
            return false;
        }
        xl6 xl6Var = (xl6) fVar;
        return oy0.f.a(this.f414458d, xl6Var.f414458d) && oy0.f.a(this.f414459e, xl6Var.f414459e) && oy0.f.a(Integer.valueOf(this.f414460f), Integer.valueOf(xl6Var.f414460f)) && oy0.f.a(this.f414461g, xl6Var.f414461g) && oy0.f.a(this.f414462h, xl6Var.f414462h) && oy0.f.a(Integer.valueOf(this.f414463i), Integer.valueOf(xl6Var.f414463i));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f414458d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.g(1, 8, linkedList);
            String str = this.f414459e;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f414460f);
            String str2 = this.f414461g;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f414462h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f414463i);
            return 0;
        }
        if (i16 == 1) {
            int iG = gl5.a.g(1, 8, linkedList) + 0;
            String str4 = this.f414459e;
            if (str4 != null) {
                iG += gl5.a.j(2, str4);
            }
            int iE = iG + gl5.a.e(3, this.f414460f);
            String str5 = this.f414461g;
            if (str5 != null) {
                iE += gl5.a.j(4, str5);
            }
            String str6 = this.f414462h;
            if (str6 != null) {
                iE += gl5.a.j(5, str6);
            }
            return iE + gl5.a.e(6, this.f414463i);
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
        xl6 xl6Var = (xl6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    yl6 yl6Var = new yl6();
                    if (bArr2 != null && bArr2.length > 0) {
                        yl6Var.parseFrom(bArr2);
                    }
                    xl6Var.f414458d.add(yl6Var);
                }
                return 0;
            case 2:
                xl6Var.f414459e = aVar3.k(iIntValue);
                return 0;
            case 3:
                xl6Var.f414460f = aVar3.g(iIntValue);
                return 0;
            case 4:
                xl6Var.f414461g = aVar3.k(iIntValue);
                return 0;
            case 5:
                xl6Var.f414462h = aVar3.k(iIntValue);
                return 0;
            case 6:
                xl6Var.f414463i = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
