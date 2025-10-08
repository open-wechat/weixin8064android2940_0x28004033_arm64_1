package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class d00 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f396934d;

    /* renamed from: e, reason: collision with root package name */
    public int f396935e;

    /* renamed from: f, reason: collision with root package name */
    public int f396936f;

    /* renamed from: g, reason: collision with root package name */
    public tn6 f396937g;

    /* renamed from: h, reason: collision with root package name */
    public long f396938h;

    /* renamed from: i, reason: collision with root package name */
    public int f396939i;

    /* renamed from: m, reason: collision with root package name */
    public String f396940m;

    /* renamed from: n, reason: collision with root package name */
    public String f396941n;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof d00)) {
            return false;
        }
        d00 d00Var = (d00) fVar;
        return oy0.f.a(this.BaseRequest, d00Var.BaseRequest) && oy0.f.a(this.f396934d, d00Var.f396934d) && oy0.f.a(Integer.valueOf(this.f396935e), Integer.valueOf(d00Var.f396935e)) && oy0.f.a(Integer.valueOf(this.f396936f), Integer.valueOf(d00Var.f396936f)) && oy0.f.a(this.f396937g, d00Var.f396937g) && oy0.f.a(Long.valueOf(this.f396938h), Long.valueOf(d00Var.f396938h)) && oy0.f.a(Integer.valueOf(this.f396939i), Integer.valueOf(d00Var.f396939i)) && oy0.f.a(this.f396940m, d00Var.f396940m) && oy0.f.a(this.f396941n, d00Var.f396941n);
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
            String str = this.f396934d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f396935e);
            aVar.e(4, this.f396936f);
            tn6 tn6Var = this.f396937g;
            if (tn6Var != null) {
                aVar.i(5, tn6Var.computeSize());
                this.f396937g.writeFields(aVar);
            }
            aVar.h(6, this.f396938h);
            aVar.e(7, this.f396939i);
            String str2 = this.f396940m;
            if (str2 != null) {
                aVar.j(8, str2);
            }
            String str3 = this.f396941n;
            if (str3 != null) {
                aVar.j(9, str3);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f396934d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            int iE = i17 + gl5.a.e(3, this.f396935e) + gl5.a.e(4, this.f396936f);
            tn6 tn6Var2 = this.f396937g;
            if (tn6Var2 != null) {
                iE += gl5.a.i(5, tn6Var2.computeSize());
            }
            int iH = iE + gl5.a.h(6, this.f396938h) + gl5.a.e(7, this.f396939i);
            String str5 = this.f396940m;
            if (str5 != null) {
                iH += gl5.a.j(8, str5);
            }
            String str6 = this.f396941n;
            return str6 != null ? iH + gl5.a.j(9, str6) : iH;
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
        d00 d00Var = (d00) objArr[1];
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
                    d00Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                d00Var.f396934d = aVar3.k(iIntValue);
                return 0;
            case 3:
                d00Var.f396935e = aVar3.g(iIntValue);
                return 0;
            case 4:
                d00Var.f396936f = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    tn6 tn6Var3 = new tn6();
                    if (bArr2 != null && bArr2.length > 0) {
                        tn6Var3.parseFrom(bArr2);
                    }
                    d00Var.f396937g = tn6Var3;
                }
                return 0;
            case 6:
                d00Var.f396938h = aVar3.i(iIntValue);
                return 0;
            case 7:
                d00Var.f396939i = aVar3.g(iIntValue);
                return 0;
            case 8:
                d00Var.f396940m = aVar3.k(iIntValue);
                return 0;
            case 9:
                d00Var.f396941n = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
