package wq4;

import java.util.LinkedList;

/* loaded from: classes14.dex */
public class qm6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public String f408395d;

    /* renamed from: e */
    public int f408396e;

    /* renamed from: f */
    public String f408397f;

    /* renamed from: g */
    public int f408398g;

    /* renamed from: h */
    public final LinkedList f408399h = new LinkedList();

    /* renamed from: i */
    public String f408400i;

    /* renamed from: m */
    public String f408401m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qm6)) {
            return false;
        }
        qm6 qm6Var = (qm6) fVar;
        return oy0.f.a(this.f408395d, qm6Var.f408395d) && oy0.f.a(Integer.valueOf(this.f408396e), Integer.valueOf(qm6Var.f408396e)) && oy0.f.a(this.f408397f, qm6Var.f408397f) && oy0.f.a(Integer.valueOf(this.f408398g), Integer.valueOf(qm6Var.f408398g)) && oy0.f.a(this.f408399h, qm6Var.f408399h) && oy0.f.a(this.f408400i, qm6Var.f408400i) && oy0.f.a(this.f408401m, qm6Var.f408401m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f408399h;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f408395d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f408396e);
            String str2 = this.f408397f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f408398g);
            aVar.g(5, 8, linkedList);
            String str3 = this.f408400i;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f408401m;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f408395d;
            int iJ = (str5 != null ? 0 + gl5.a.j(1, str5) : 0) + gl5.a.e(2, this.f408396e);
            String str6 = this.f408397f;
            if (str6 != null) {
                iJ += gl5.a.j(3, str6);
            }
            int iE = iJ + gl5.a.e(4, this.f408398g) + gl5.a.g(5, 8, linkedList);
            String str7 = this.f408400i;
            if (str7 != null) {
                iE += gl5.a.j(6, str7);
            }
            String str8 = this.f408401m;
            return str8 != null ? iE + gl5.a.j(7, str8) : iE;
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
        qm6 qm6Var = (qm6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                qm6Var.f408395d = aVar3.k(iIntValue);
                return 0;
            case 2:
                qm6Var.f408396e = aVar3.g(iIntValue);
                return 0;
            case 3:
                qm6Var.f408397f = aVar3.k(iIntValue);
                return 0;
            case 4:
                qm6Var.f408398g = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    js4 js4Var = new js4();
                    if (bArr2 != null && bArr2.length > 0) {
                        js4Var.parseFrom(bArr2);
                    }
                    qm6Var.f408399h.add(js4Var);
                }
                return 0;
            case 6:
                qm6Var.f408400i = aVar3.k(iIntValue);
                return 0;
            case 7:
                qm6Var.f408401m = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
