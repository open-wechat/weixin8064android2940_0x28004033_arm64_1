package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class ac6 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f394643d;

    /* renamed from: e, reason: collision with root package name */
    public String f394644e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f394645f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f394646g;

    /* renamed from: h, reason: collision with root package name */
    public String f394647h;

    /* renamed from: i, reason: collision with root package name */
    public String f394648i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f394649m;

    /* renamed from: n, reason: collision with root package name */
    public y30 f394650n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ac6)) {
            return false;
        }
        ac6 ac6Var = (ac6) fVar;
        return oy0.f.a(this.BaseResponse, ac6Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f394643d), Integer.valueOf(ac6Var.f394643d)) && oy0.f.a(this.f394644e, ac6Var.f394644e) && oy0.f.a(Boolean.valueOf(this.f394645f), Boolean.valueOf(ac6Var.f394645f)) && oy0.f.a(Boolean.valueOf(this.f394646g), Boolean.valueOf(ac6Var.f394646g)) && oy0.f.a(this.f394647h, ac6Var.f394647h) && oy0.f.a(this.f394648i, ac6Var.f394648i) && oy0.f.a(Boolean.valueOf(this.f394649m), Boolean.valueOf(ac6Var.f394649m)) && oy0.f.a(this.f394650n, ac6Var.f394650n);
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
            aVar.e(2, this.f394643d);
            String str = this.f394644e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.a(4, this.f394645f);
            aVar.a(5, this.f394646g);
            String str2 = this.f394647h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f394648i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            aVar.a(11, this.f394649m);
            y30 y30Var = this.f394650n;
            if (y30Var != null) {
                aVar.i(12, y30Var.computeSize());
                this.f394650n.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f394643d);
            String str4 = this.f394644e;
            if (str4 != null) {
                i17 += gl5.a.j(3, str4);
            }
            int iA = i17 + gl5.a.a(4, this.f394645f) + gl5.a.a(5, this.f394646g);
            String str5 = this.f394647h;
            if (str5 != null) {
                iA += gl5.a.j(6, str5);
            }
            String str6 = this.f394648i;
            if (str6 != null) {
                iA += gl5.a.j(7, str6);
            }
            int iA2 = iA + gl5.a.a(11, this.f394649m);
            y30 y30Var2 = this.f394650n;
            return y30Var2 != null ? iA2 + gl5.a.i(12, y30Var2.computeSize()) : iA2;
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
        ac6 ac6Var = (ac6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 11) {
            ac6Var.f394649m = aVar3.c(iIntValue);
            return 0;
        }
        if (iIntValue == 12) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                y30 y30Var3 = new y30();
                if (bArr != null && bArr.length > 0) {
                    y30Var3.parseFrom(bArr);
                }
                ac6Var.f394650n = y30Var3;
            }
            return 0;
        }
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    ac6Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                ac6Var.f394643d = aVar3.g(iIntValue);
                return 0;
            case 3:
                ac6Var.f394644e = aVar3.k(iIntValue);
                return 0;
            case 4:
                ac6Var.f394645f = aVar3.c(iIntValue);
                return 0;
            case 5:
                ac6Var.f394646g = aVar3.c(iIntValue);
                return 0;
            case 6:
                ac6Var.f394647h = aVar3.k(iIntValue);
                return 0;
            case 7:
                ac6Var.f394648i = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
