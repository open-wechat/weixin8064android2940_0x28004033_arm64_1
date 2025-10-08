package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class r60 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f408783d;

    /* renamed from: e, reason: collision with root package name */
    public String f408784e;

    /* renamed from: f, reason: collision with root package name */
    public String f408785f;

    /* renamed from: g, reason: collision with root package name */
    public rv3 f408786g;

    /* renamed from: h, reason: collision with root package name */
    public int f408787h;

    /* renamed from: i, reason: collision with root package name */
    public LinkedList f408788i = new LinkedList();

    /* renamed from: m, reason: collision with root package name */
    public String f408789m;

    /* renamed from: n, reason: collision with root package name */
    public String f408790n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof r60)) {
            return false;
        }
        r60 r60Var = (r60) fVar;
        return oy0.f.a(this.BaseRequest, r60Var.BaseRequest) && oy0.f.a(this.f408783d, r60Var.f408783d) && oy0.f.a(this.f408784e, r60Var.f408784e) && oy0.f.a(this.f408785f, r60Var.f408785f) && oy0.f.a(this.f408786g, r60Var.f408786g) && oy0.f.a(Integer.valueOf(this.f408787h), Integer.valueOf(r60Var.f408787h)) && oy0.f.a(this.f408788i, r60Var.f408788i) && oy0.f.a(this.f408789m, r60Var.f408789m) && oy0.f.a(this.f408790n, r60Var.f408790n);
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
            String str = this.f408783d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f408784e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f408785f;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            rv3 rv3Var = this.f408786g;
            if (rv3Var != null) {
                aVar.i(5, rv3Var.computeSize());
                this.f408786g.writeFields(aVar);
            }
            aVar.e(6, this.f408787h);
            aVar.g(7, 8, this.f408788i);
            String str4 = this.f408789m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f408790n;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str6 = this.f408783d;
            if (str6 != null) {
                i17 += gl5.a.j(2, str6);
            }
            String str7 = this.f408784e;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            String str8 = this.f408785f;
            if (str8 != null) {
                i17 += gl5.a.j(4, str8);
            }
            rv3 rv3Var2 = this.f408786g;
            if (rv3Var2 != null) {
                i17 += gl5.a.i(5, rv3Var2.computeSize());
            }
            int iE = i17 + gl5.a.e(6, this.f408787h) + gl5.a.g(7, 8, this.f408788i);
            String str9 = this.f408789m;
            if (str9 != null) {
                iE += gl5.a.j(8, str9);
            }
            String str10 = this.f408790n;
            return str10 != null ? iE + gl5.a.j(9, str10) : iE;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f408788i.clear();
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
        r60 r60Var = (r60) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    jd jdVar3 = new jd();
                    if (bArr2 != null && bArr2.length > 0) {
                        jdVar3.parseFrom(bArr2);
                    }
                    r60Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                r60Var.f408783d = aVar3.k(iIntValue);
                return 0;
            case 3:
                r60Var.f408784e = aVar3.k(iIntValue);
                return 0;
            case 4:
                r60Var.f408785f = aVar3.k(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    rv3 rv3Var3 = new rv3();
                    if (bArr3 != null && bArr3.length > 0) {
                        rv3Var3.parseFrom(bArr3);
                    }
                    r60Var.f408786g = rv3Var3;
                }
                return 0;
            case 6:
                r60Var.f408787h = aVar3.g(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    oh5 oh5Var = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var.b(bArr4);
                    }
                    r60Var.f408788i.add(oh5Var);
                }
                return 0;
            case 8:
                r60Var.f408789m = aVar3.k(iIntValue);
                return 0;
            case 9:
                r60Var.f408790n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
