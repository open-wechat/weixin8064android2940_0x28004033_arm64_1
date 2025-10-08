package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class r37 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f408707d;

    /* renamed from: e */
    public String f408708e;

    /* renamed from: f */
    public final LinkedList f408709f = new LinkedList();

    /* renamed from: g */
    public String f408710g;

    /* renamed from: h */
    public int f408711h;

    /* renamed from: i */
    public String f408712i;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r37)) {
            return false;
        }
        r37 r37Var = (r37) fVar;
        return oy0.f.a(this.f408707d, r37Var.f408707d) && oy0.f.a(this.f408708e, r37Var.f408708e) && oy0.f.a(this.f408709f, r37Var.f408709f) && oy0.f.a(this.f408710g, r37Var.f408710g) && oy0.f.a(Integer.valueOf(this.f408711h), Integer.valueOf(r37Var.f408711h)) && oy0.f.a(this.f408712i, r37Var.f408712i);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f408709f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408707d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f408708e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.g(3, 8, linkedList);
            String str3 = this.f408710g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            aVar.e(5, this.f408711h);
            String str4 = this.f408712i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f408707d;
            int iJ = str5 != null ? 0 + gl5.a.j(1, str5) : 0;
            String str6 = this.f408708e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            int iG = iJ + gl5.a.g(3, 8, linkedList);
            String str7 = this.f408710g;
            if (str7 != null) {
                iG += gl5.a.j(4, str7);
            }
            int iE = iG + gl5.a.e(5, this.f408711h);
            String str8 = this.f408712i;
            return str8 != null ? iE + gl5.a.j(6, str8) : iE;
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
        r37 r37Var = (r37) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                r37Var.f408707d = aVar3.k(iIntValue);
                return 0;
            case 2:
                r37Var.f408708e = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    qq4 qq4Var = new qq4();
                    if (bArr2 != null && bArr2.length > 0) {
                        qq4Var.parseFrom(bArr2);
                    }
                    r37Var.f408709f.add(qq4Var);
                }
                return 0;
            case 4:
                r37Var.f408710g = aVar3.k(iIntValue);
                return 0;
            case 5:
                r37Var.f408711h = aVar3.g(iIntValue);
                return 0;
            case 6:
                r37Var.f408712i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
