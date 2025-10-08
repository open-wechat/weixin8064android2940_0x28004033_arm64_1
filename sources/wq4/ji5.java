package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class ji5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public int f402406d;

    /* renamed from: e, reason: collision with root package name */
    public int f402407e;

    /* renamed from: f, reason: collision with root package name */
    public int f402408f;

    /* renamed from: g, reason: collision with root package name */
    public String f402409g;

    /* renamed from: h, reason: collision with root package name */
    public String f402410h;

    /* renamed from: i, reason: collision with root package name */
    public String f402411i;

    /* renamed from: m, reason: collision with root package name */
    public int f402412m;

    /* renamed from: n, reason: collision with root package name */
    public String f402413n;

    /* renamed from: o, reason: collision with root package name */
    public int f402414o;

    /* renamed from: p, reason: collision with root package name */
    public String f402415p;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ji5)) {
            return false;
        }
        ji5 ji5Var = (ji5) fVar;
        return oy0.f.a(this.BaseRequest, ji5Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f402406d), Integer.valueOf(ji5Var.f402406d)) && oy0.f.a(Integer.valueOf(this.f402407e), Integer.valueOf(ji5Var.f402407e)) && oy0.f.a(Integer.valueOf(this.f402408f), Integer.valueOf(ji5Var.f402408f)) && oy0.f.a(this.f402409g, ji5Var.f402409g) && oy0.f.a(this.f402410h, ji5Var.f402410h) && oy0.f.a(this.f402411i, ji5Var.f402411i) && oy0.f.a(Integer.valueOf(this.f402412m), Integer.valueOf(ji5Var.f402412m)) && oy0.f.a(this.f402413n, ji5Var.f402413n) && oy0.f.a(Integer.valueOf(this.f402414o), Integer.valueOf(ji5Var.f402414o)) && oy0.f.a(this.f402415p, ji5Var.f402415p);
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
            aVar.e(2, this.f402406d);
            aVar.e(3, this.f402407e);
            aVar.e(4, this.f402408f);
            String str = this.f402409g;
            if (str != null) {
                aVar.j(5, str);
            }
            String str2 = this.f402410h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f402411i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            aVar.e(8, this.f402412m);
            String str4 = this.f402413n;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            aVar.e(10, this.f402414o);
            String str5 = this.f402415p;
            if (str5 != null) {
                aVar.j(11, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f402406d) + gl5.a.e(3, this.f402407e) + gl5.a.e(4, this.f402408f);
            String str6 = this.f402409g;
            if (str6 != null) {
                i17 += gl5.a.j(5, str6);
            }
            String str7 = this.f402410h;
            if (str7 != null) {
                i17 += gl5.a.j(6, str7);
            }
            String str8 = this.f402411i;
            if (str8 != null) {
                i17 += gl5.a.j(7, str8);
            }
            int iE = i17 + gl5.a.e(8, this.f402412m);
            String str9 = this.f402413n;
            if (str9 != null) {
                iE += gl5.a.j(9, str9);
            }
            int iE2 = iE + gl5.a.e(10, this.f402414o);
            String str10 = this.f402415p;
            return str10 != null ? iE2 + gl5.a.j(11, str10) : iE2;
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
        ji5 ji5Var = (ji5) objArr[1];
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
                    ji5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                ji5Var.f402406d = aVar3.g(iIntValue);
                return 0;
            case 3:
                ji5Var.f402407e = aVar3.g(iIntValue);
                return 0;
            case 4:
                ji5Var.f402408f = aVar3.g(iIntValue);
                return 0;
            case 5:
                ji5Var.f402409g = aVar3.k(iIntValue);
                return 0;
            case 6:
                ji5Var.f402410h = aVar3.k(iIntValue);
                return 0;
            case 7:
                ji5Var.f402411i = aVar3.k(iIntValue);
                return 0;
            case 8:
                ji5Var.f402412m = aVar3.g(iIntValue);
                return 0;
            case 9:
                ji5Var.f402413n = aVar3.k(iIntValue);
                return 0;
            case 10:
                ji5Var.f402414o = aVar3.g(iIntValue);
                return 0;
            case 11:
                ji5Var.f402415p = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
