package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class e03 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public long f397808d;

    /* renamed from: e, reason: collision with root package name */
    public String f397809e;

    /* renamed from: f, reason: collision with root package name */
    public int f397810f;

    /* renamed from: g, reason: collision with root package name */
    public String f397811g;

    /* renamed from: h, reason: collision with root package name */
    public int f397812h;

    /* renamed from: i, reason: collision with root package name */
    public int f397813i;

    /* renamed from: m, reason: collision with root package name */
    public String f397814m;

    /* renamed from: n, reason: collision with root package name */
    public String f397815n;

    /* renamed from: o, reason: collision with root package name */
    public int f397816o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof e03)) {
            return false;
        }
        e03 e03Var = (e03) fVar;
        return oy0.f.a(this.BaseRequest, e03Var.BaseRequest) && oy0.f.a(Long.valueOf(this.f397808d), Long.valueOf(e03Var.f397808d)) && oy0.f.a(this.f397809e, e03Var.f397809e) && oy0.f.a(Integer.valueOf(this.f397810f), Integer.valueOf(e03Var.f397810f)) && oy0.f.a(this.f397811g, e03Var.f397811g) && oy0.f.a(Integer.valueOf(this.f397812h), Integer.valueOf(e03Var.f397812h)) && oy0.f.a(Integer.valueOf(this.f397813i), Integer.valueOf(e03Var.f397813i)) && oy0.f.a(this.f397814m, e03Var.f397814m) && oy0.f.a(this.f397815n, e03Var.f397815n) && oy0.f.a(Integer.valueOf(this.f397816o), Integer.valueOf(e03Var.f397816o));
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
            aVar.h(2, this.f397808d);
            String str = this.f397809e;
            if (str != null) {
                aVar.j(3, str);
            }
            aVar.e(4, this.f397810f);
            String str2 = this.f397811g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f397812h);
            aVar.e(7, this.f397813i);
            String str3 = this.f397814m;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            String str4 = this.f397815n;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            aVar.e(10, this.f397816o);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.h(2, this.f397808d);
            String str5 = this.f397809e;
            if (str5 != null) {
                i17 += gl5.a.j(3, str5);
            }
            int iE = i17 + gl5.a.e(4, this.f397810f);
            String str6 = this.f397811g;
            if (str6 != null) {
                iE += gl5.a.j(5, str6);
            }
            int iE2 = iE + gl5.a.e(6, this.f397812h) + gl5.a.e(7, this.f397813i);
            String str7 = this.f397814m;
            if (str7 != null) {
                iE2 += gl5.a.j(8, str7);
            }
            String str8 = this.f397815n;
            if (str8 != null) {
                iE2 += gl5.a.j(9, str8);
            }
            return iE2 + gl5.a.e(10, this.f397816o);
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
        e03 e03Var = (e03) objArr[1];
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
                    e03Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                e03Var.f397808d = aVar3.i(iIntValue);
                return 0;
            case 3:
                e03Var.f397809e = aVar3.k(iIntValue);
                return 0;
            case 4:
                e03Var.f397810f = aVar3.g(iIntValue);
                return 0;
            case 5:
                e03Var.f397811g = aVar3.k(iIntValue);
                return 0;
            case 6:
                e03Var.f397812h = aVar3.g(iIntValue);
                return 0;
            case 7:
                e03Var.f397813i = aVar3.g(iIntValue);
                return 0;
            case 8:
                e03Var.f397814m = aVar3.k(iIntValue);
                return 0;
            case 9:
                e03Var.f397815n = aVar3.k(iIntValue);
                return 0;
            case 10:
                e03Var.f397816o = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
