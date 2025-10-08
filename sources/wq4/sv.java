package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class sv extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f410201d;

    /* renamed from: e, reason: collision with root package name */
    public String f410202e;

    /* renamed from: f, reason: collision with root package name */
    public cq3 f410203f;

    /* renamed from: g, reason: collision with root package name */
    public String f410204g;

    /* renamed from: h, reason: collision with root package name */
    public String f410205h;

    /* renamed from: i, reason: collision with root package name */
    public String f410206i;

    /* renamed from: m, reason: collision with root package name */
    public String f410207m;

    /* renamed from: n, reason: collision with root package name */
    public int f410208n;

    /* renamed from: o, reason: collision with root package name */
    public re6 f410209o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof sv)) {
            return false;
        }
        sv svVar = (sv) fVar;
        return oy0.f.a(this.BaseResponse, svVar.BaseResponse) && oy0.f.a(Integer.valueOf(this.f410201d), Integer.valueOf(svVar.f410201d)) && oy0.f.a(this.f410202e, svVar.f410202e) && oy0.f.a(this.f410203f, svVar.f410203f) && oy0.f.a(this.f410204g, svVar.f410204g) && oy0.f.a(this.f410205h, svVar.f410205h) && oy0.f.a(this.f410206i, svVar.f410206i) && oy0.f.a(this.f410207m, svVar.f410207m) && oy0.f.a(Integer.valueOf(this.f410208n), Integer.valueOf(svVar.f410208n)) && oy0.f.a(this.f410209o, svVar.f410209o);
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
            aVar.e(2, this.f410201d);
            String str = this.f410202e;
            if (str != null) {
                aVar.j(3, str);
            }
            cq3 cq3Var = this.f410203f;
            if (cq3Var != null) {
                aVar.i(4, cq3Var.computeSize());
                this.f410203f.writeFields(aVar);
            }
            String str2 = this.f410204g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            String str3 = this.f410205h;
            if (str3 != null) {
                aVar.j(6, str3);
            }
            String str4 = this.f410206i;
            if (str4 != null) {
                aVar.j(7, str4);
            }
            String str5 = this.f410207m;
            if (str5 != null) {
                aVar.j(8, str5);
            }
            aVar.e(9, this.f410208n);
            re6 re6Var = this.f410209o;
            if (re6Var != null) {
                aVar.i(10, re6Var.computeSize());
                this.f410209o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0) + gl5.a.e(2, this.f410201d);
            String str6 = this.f410202e;
            if (str6 != null) {
                i17 += gl5.a.j(3, str6);
            }
            cq3 cq3Var2 = this.f410203f;
            if (cq3Var2 != null) {
                i17 += gl5.a.i(4, cq3Var2.computeSize());
            }
            String str7 = this.f410204g;
            if (str7 != null) {
                i17 += gl5.a.j(5, str7);
            }
            String str8 = this.f410205h;
            if (str8 != null) {
                i17 += gl5.a.j(6, str8);
            }
            String str9 = this.f410206i;
            if (str9 != null) {
                i17 += gl5.a.j(7, str9);
            }
            String str10 = this.f410207m;
            if (str10 != null) {
                i17 += gl5.a.j(8, str10);
            }
            int iE = i17 + gl5.a.e(9, this.f410208n);
            re6 re6Var2 = this.f410209o;
            return re6Var2 != null ? iE + gl5.a.i(10, re6Var2.computeSize()) : iE;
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
        sv svVar = (sv) objArr[1];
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
                    svVar.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                svVar.f410201d = aVar3.g(iIntValue);
                return 0;
            case 3:
                svVar.f410202e = aVar3.k(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    cq3 cq3Var3 = new cq3();
                    if (bArr2 != null && bArr2.length > 0) {
                        cq3Var3.parseFrom(bArr2);
                    }
                    svVar.f410203f = cq3Var3;
                }
                return 0;
            case 5:
                svVar.f410204g = aVar3.k(iIntValue);
                return 0;
            case 6:
                svVar.f410205h = aVar3.k(iIntValue);
                return 0;
            case 7:
                svVar.f410206i = aVar3.k(iIntValue);
                return 0;
            case 8:
                svVar.f410207m = aVar3.k(iIntValue);
                return 0;
            case 9:
                svVar.f410208n = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    re6 re6Var3 = new re6();
                    if (bArr3 != null && bArr3.length > 0) {
                        re6Var3.parseFrom(bArr3);
                    }
                    svVar.f410209o = re6Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
