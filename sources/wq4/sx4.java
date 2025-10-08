package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class sx4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f410258d;

    /* renamed from: e, reason: collision with root package name */
    public String f410259e;

    /* renamed from: f, reason: collision with root package name */
    public String f410260f;

    /* renamed from: g, reason: collision with root package name */
    public int f410261g;

    /* renamed from: h, reason: collision with root package name */
    public String f410262h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f410263i = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sx4)) {
            return false;
        }
        sx4 sx4Var = (sx4) fVar;
        return oy0.f.a(this.f410258d, sx4Var.f410258d) && oy0.f.a(this.f410259e, sx4Var.f410259e) && oy0.f.a(this.f410260f, sx4Var.f410260f) && oy0.f.a(Integer.valueOf(this.f410261g), Integer.valueOf(sx4Var.f410261g)) && oy0.f.a(this.f410262h, sx4Var.f410262h) && oy0.f.a(this.f410263i, sx4Var.f410263i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f410263i;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f410258d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f410259e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            String str3 = this.f410260f;
            if (str3 != null) {
                aVar.j(3, str3);
            }
            aVar.e(4, this.f410261g);
            String str4 = this.f410262h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            aVar.g(6, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f410258d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f410259e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            String str7 = this.f410260f;
            if (str7 != null) {
                iJ += gl5.a.j(3, str7);
            }
            int iE = iJ + gl5.a.e(4, this.f410261g);
            String str8 = this.f410262h;
            if (str8 != null) {
                iE += gl5.a.j(5, str8);
            }
            return iE + gl5.a.g(6, 8, linkedList);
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
        sx4 sx4Var = (sx4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                sx4Var.f410258d = aVar3.k(iIntValue);
                return 0;
            case 2:
                sx4Var.f410259e = aVar3.k(iIntValue);
                return 0;
            case 3:
                sx4Var.f410260f = aVar3.k(iIntValue);
                return 0;
            case 4:
                sx4Var.f410261g = aVar3.g(iIntValue);
                return 0;
            case 5:
                sx4Var.f410262h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    tx4 tx4Var = new tx4();
                    if (bArr2 != null && bArr2.length > 0) {
                        tx4Var.parseFrom(bArr2);
                    }
                    sx4Var.f410263i.add(tx4Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
