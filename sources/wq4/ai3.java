package wq4;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public class ai3 extends yf5 {

    /* renamed from: d */
    public int f394813d;

    /* renamed from: e */
    public final LinkedList f394814e = new LinkedList();

    /* renamed from: f */
    public String f394815f;

    /* renamed from: g */
    public String f394816g;

    /* renamed from: h */
    public int f394817h;

    /* renamed from: i */
    public String f394818i;

    /* renamed from: m */
    public String f394819m;

    /* renamed from: n */
    public String f394820n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ai3)) {
            return false;
        }
        ai3 ai3Var = (ai3) fVar;
        return oy0.f.a(this.BaseResponse, ai3Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f394813d), Integer.valueOf(ai3Var.f394813d)) && oy0.f.a(this.f394814e, ai3Var.f394814e) && oy0.f.a(this.f394815f, ai3Var.f394815f) && oy0.f.a(this.f394816g, ai3Var.f394816g) && oy0.f.a(Integer.valueOf(this.f394817h), Integer.valueOf(ai3Var.f394817h)) && oy0.f.a(this.f394818i, ai3Var.f394818i) && oy0.f.a(this.f394819m, ai3Var.f394819m) && oy0.f.a(this.f394820n, ai3Var.f394820n);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f394814e;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f394813d);
            aVar.g(3, 8, linkedList);
            String str = this.f394815f;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f394816g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f394817h);
            String str3 = this.f394818i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f394819m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f394820n;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f394813d) + gl5.a.g(3, 8, linkedList);
            String str6 = this.f394815f;
            if (str6 != null) {
                i17 += gl5.a.j(4, str6);
            }
            String str7 = this.f394816g;
            if (str7 != null) {
                i17 += gl5.a.j(5, str7);
            }
            int iE = i17 + gl5.a.e(6, this.f394817h);
            String str8 = this.f394818i;
            if (str8 != null) {
                iE += gl5.a.j(7, str8);
            }
            String str9 = this.f394819m;
            if (str9 != null) {
                iE += gl5.a.j(8, str9);
            }
            String str10 = this.f394820n;
            return str10 != null ? iE + gl5.a.j(9, str10) : iE;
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
        ai3 ai3Var = (ai3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    ai3Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                ai3Var.f394813d = aVar3.g(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    is6 is6Var = new is6();
                    if (bArr3 != null && bArr3.length > 0) {
                        is6Var.parseFrom(bArr3);
                    }
                    ai3Var.f394814e.add(is6Var);
                }
                return 0;
            case 4:
                ai3Var.f394815f = aVar3.k(iIntValue);
                return 0;
            case 5:
                ai3Var.f394816g = aVar3.k(iIntValue);
                return 0;
            case 6:
                ai3Var.f394817h = aVar3.g(iIntValue);
                return 0;
            case 7:
                ai3Var.f394818i = aVar3.k(iIntValue);
                return 0;
            case 8:
                ai3Var.f394819m = aVar3.k(iIntValue);
                return 0;
            case 9:
                ai3Var.f394820n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
