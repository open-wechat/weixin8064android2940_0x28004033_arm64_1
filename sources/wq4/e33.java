package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class e33 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f397874d;

    /* renamed from: e, reason: collision with root package name */
    public int f397875e;

    /* renamed from: f, reason: collision with root package name */
    public String f397876f;

    /* renamed from: g, reason: collision with root package name */
    public String f397877g;

    /* renamed from: h, reason: collision with root package name */
    public String f397878h;

    /* renamed from: i, reason: collision with root package name */
    public String f397879i;

    /* renamed from: m, reason: collision with root package name */
    public int f397880m;

    /* renamed from: n, reason: collision with root package name */
    public String f397881n;

    /* renamed from: o, reason: collision with root package name */
    public o06 f397882o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e33)) {
            return false;
        }
        e33 e33Var = (e33) fVar;
        return oy0.f.a(this.BaseRequest, e33Var.BaseRequest) && oy0.f.a(this.f397874d, e33Var.f397874d) && oy0.f.a(Integer.valueOf(this.f397875e), Integer.valueOf(e33Var.f397875e)) && oy0.f.a(this.f397876f, e33Var.f397876f) && oy0.f.a(this.f397877g, e33Var.f397877g) && oy0.f.a(this.f397878h, e33Var.f397878h) && oy0.f.a(this.f397879i, e33Var.f397879i) && oy0.f.a(Integer.valueOf(this.f397880m), Integer.valueOf(e33Var.f397880m)) && oy0.f.a(this.f397881n, e33Var.f397881n) && oy0.f.a(this.f397882o, e33Var.f397882o);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f397874d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f397875e);
            String str2 = this.f397876f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f397877g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f397878h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f397879i;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.e(8, this.f397880m);
            String str6 = this.f397881n;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            o06 o06Var = this.f397882o;
            if (o06Var != null) {
                aVar.i(10, o06Var.computeSize());
                this.f397882o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str7 = this.f397874d;
            if (str7 != null) {
                i17 += gl5.a.j(2, str7);
            }
            int iE = i17 + gl5.a.e(3, this.f397875e);
            String str8 = this.f397876f;
            if (str8 != null) {
                iE += gl5.a.j(4, str8);
            }
            String str9 = this.f397877g;
            if (str9 != null) {
                iE += gl5.a.j(5, str9);
            }
            String str10 = this.f397878h;
            if (str10 != null) {
                iE += gl5.a.j(6, str10);
            }
            String str11 = this.f397879i;
            if (str11 != null) {
                iE += gl5.a.j(7, str11);
            }
            int iE2 = iE + gl5.a.e(8, this.f397880m);
            String str12 = this.f397881n;
            if (str12 != null) {
                iE2 += gl5.a.j(9, str12);
            }
            o06 o06Var2 = this.f397882o;
            return o06Var2 != null ? iE2 + gl5.a.i(10, o06Var2.computeSize()) : iE2;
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
        e33 e33Var = (e33) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr != null && bArr.length > 0) {
                        jdVar3.parseFrom(bArr);
                    }
                    e33Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                e33Var.f397874d = aVar3.k(iIntValue);
                return 0;
            case 3:
                e33Var.f397875e = aVar3.g(iIntValue);
                return 0;
            case 4:
                e33Var.f397876f = aVar3.k(iIntValue);
                return 0;
            case 5:
                e33Var.f397877g = aVar3.k(iIntValue);
                return 0;
            case 6:
                e33Var.f397878h = aVar3.k(iIntValue);
                return 0;
            case 7:
                e33Var.f397879i = aVar3.k(iIntValue);
                return 0;
            case 8:
                e33Var.f397880m = aVar3.g(iIntValue);
                return 0;
            case 9:
                e33Var.f397881n = aVar3.k(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    o06 o06Var3 = new o06();
                    if (bArr2 != null && bArr2.length > 0) {
                        o06Var3.parseFrom(bArr2);
                    }
                    e33Var.f397882o = o06Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
