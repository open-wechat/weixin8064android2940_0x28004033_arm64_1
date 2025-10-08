package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class v83 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public nh5 f412334d;

    /* renamed from: e, reason: collision with root package name */
    public String f412335e;

    /* renamed from: f, reason: collision with root package name */
    public int f412336f;

    /* renamed from: g, reason: collision with root package name */
    public nh5 f412337g;

    /* renamed from: h, reason: collision with root package name */
    public int f412338h;

    /* renamed from: i, reason: collision with root package name */
    public String f412339i;

    /* renamed from: m, reason: collision with root package name */
    public nh5 f412340m;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v83)) {
            return false;
        }
        v83 v83Var = (v83) fVar;
        return oy0.f.a(this.BaseResponse, v83Var.BaseResponse) && oy0.f.a(this.f412334d, v83Var.f412334d) && oy0.f.a(this.f412335e, v83Var.f412335e) && oy0.f.a(Integer.valueOf(this.f412336f), Integer.valueOf(v83Var.f412336f)) && oy0.f.a(this.f412337g, v83Var.f412337g) && oy0.f.a(Integer.valueOf(this.f412338h), Integer.valueOf(v83Var.f412338h)) && oy0.f.a(this.f412339i, v83Var.f412339i) && oy0.f.a(this.f412340m, v83Var.f412340m);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            nh5 nh5Var = this.f412334d;
            if (nh5Var != null) {
                aVar.i(2, nh5Var.computeSize());
                this.f412334d.writeFields(aVar);
            }
            String str = this.f412335e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f412336f);
            nh5 nh5Var2 = this.f412337g;
            if (nh5Var2 != null) {
                aVar.i(5, nh5Var2.computeSize());
                this.f412337g.writeFields(aVar);
            }
            aVar.e(6, this.f412338h);
            String str2 = this.f412339i;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            nh5 nh5Var3 = this.f412340m;
            if (nh5Var3 != null) {
                aVar.i(8, nh5Var3.computeSize());
                this.f412340m.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            nh5 nh5Var4 = this.f412334d;
            if (nh5Var4 != null) {
                i17 += gl5.a.i(2, nh5Var4.computeSize());
            }
            String str3 = this.f412335e;
            if (str3 != null) {
                i17 += gl5.a.j(3, str3);
            }
            int iE = i17 + gl5.a.e(4, this.f412336f);
            nh5 nh5Var5 = this.f412337g;
            if (nh5Var5 != null) {
                iE += gl5.a.i(5, nh5Var5.computeSize());
            }
            int iE2 = iE + gl5.a.e(6, this.f412338h);
            String str4 = this.f412339i;
            if (str4 != null) {
                iE2 += gl5.a.j(7, str4);
            }
            nh5 nh5Var6 = this.f412340m;
            return nh5Var6 != null ? iE2 + gl5.a.i(8, nh5Var6.computeSize()) : iE2;
        }
        if (i16 == 2) {
            hl5.a aVar2 = new hl5.a((byte[]) objArr[0], com.tencent.mm.protobuf.f.unknownTagHandler);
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
        v83 v83Var = (v83) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr != null && bArr.length > 0) {
                        kdVar3.parseFrom(bArr);
                    }
                    v83Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var7 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var7.b(bArr2);
                    }
                    v83Var.f412334d = nh5Var7;
                }
                return 0;
            case 3:
                v83Var.f412335e = aVar3.k(iIntValue);
                return 0;
            case 4:
                v83Var.f412336f = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var8 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var8.b(bArr3);
                    }
                    v83Var.f412337g = nh5Var8;
                }
                return 0;
            case 6:
                v83Var.f412338h = aVar3.g(iIntValue);
                return 0;
            case 7:
                v83Var.f412339i = aVar3.k(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i27);
                    nh5 nh5Var9 = new nh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        nh5Var9.b(bArr4);
                    }
                    v83Var.f412340m = nh5Var9;
                }
                return 0;
            default:
                return -1;
        }
    }
}
