package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class c07 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f396046d;

    /* renamed from: e, reason: collision with root package name */
    public LinkedList f396047e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public boolean f396048f;

    /* renamed from: g, reason: collision with root package name */
    public String f396049g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f396050h;

    /* renamed from: i, reason: collision with root package name */
    public String f396051i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f396052m;

    /* renamed from: n, reason: collision with root package name */
    public int f396053n;

    /* renamed from: o, reason: collision with root package name */
    public s07 f396054o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f396055p;

    /* renamed from: q, reason: collision with root package name */
    public jw f396056q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof c07)) {
            return false;
        }
        c07 c07Var = (c07) fVar;
        return oy0.f.a(this.BaseRequest, c07Var.BaseRequest) && oy0.f.a(this.f396046d, c07Var.f396046d) && oy0.f.a(this.f396047e, c07Var.f396047e) && oy0.f.a(Boolean.valueOf(this.f396048f), Boolean.valueOf(c07Var.f396048f)) && oy0.f.a(this.f396049g, c07Var.f396049g) && oy0.f.a(Boolean.valueOf(this.f396050h), Boolean.valueOf(c07Var.f396050h)) && oy0.f.a(this.f396051i, c07Var.f396051i) && oy0.f.a(Boolean.valueOf(this.f396052m), Boolean.valueOf(c07Var.f396052m)) && oy0.f.a(Integer.valueOf(this.f396053n), Integer.valueOf(c07Var.f396053n)) && oy0.f.a(this.f396054o, c07Var.f396054o) && oy0.f.a(Boolean.valueOf(this.f396055p), Boolean.valueOf(c07Var.f396055p)) && oy0.f.a(this.f396056q, c07Var.f396056q);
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
            String str = this.f396046d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.g(3, 1, this.f396047e);
            aVar.a(4, this.f396048f);
            String str2 = this.f396049g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.a(6, this.f396050h);
            String str3 = this.f396051i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            aVar.a(8, this.f396052m);
            aVar.e(9, this.f396053n);
            s07 s07Var = this.f396054o;
            if (s07Var != null) {
                aVar.i(10, s07Var.computeSize());
                this.f396054o.writeFields(aVar);
            }
            aVar.a(11, this.f396055p);
            jw jwVar = this.f396056q;
            if (jwVar != null) {
                aVar.i(12, jwVar.computeSize());
                this.f396056q.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str4 = this.f396046d;
            if (str4 != null) {
                i17 += gl5.a.j(2, str4);
            }
            int iG = i17 + gl5.a.g(3, 1, this.f396047e) + gl5.a.a(4, this.f396048f);
            String str5 = this.f396049g;
            if (str5 != null) {
                iG += gl5.a.j(5, str5);
            }
            int iA = iG + gl5.a.a(6, this.f396050h);
            String str6 = this.f396051i;
            if (str6 != null) {
                iA += gl5.a.j(7, str6);
            }
            int iA2 = iA + gl5.a.a(8, this.f396052m) + gl5.a.e(9, this.f396053n);
            s07 s07Var2 = this.f396054o;
            if (s07Var2 != null) {
                iA2 += gl5.a.i(10, s07Var2.computeSize());
            }
            int iA3 = iA2 + gl5.a.a(11, this.f396055p);
            jw jwVar2 = this.f396056q;
            return jwVar2 != null ? iA3 + gl5.a.i(12, jwVar2.computeSize()) : iA3;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f396047e.clear();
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
        c07 c07Var = (c07) objArr[1];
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
                    c07Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                c07Var.f396046d = aVar3.k(iIntValue);
                return 0;
            case 3:
                c07Var.f396047e.add(aVar3.k(iIntValue));
                return 0;
            case 4:
                c07Var.f396048f = aVar3.c(iIntValue);
                return 0;
            case 5:
                c07Var.f396049g = aVar3.k(iIntValue);
                return 0;
            case 6:
                c07Var.f396050h = aVar3.c(iIntValue);
                return 0;
            case 7:
                c07Var.f396051i = aVar3.k(iIntValue);
                return 0;
            case 8:
                c07Var.f396052m = aVar3.c(iIntValue);
                return 0;
            case 9:
                c07Var.f396053n = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    s07 s07Var3 = new s07();
                    if (bArr3 != null && bArr3.length > 0) {
                        s07Var3.parseFrom(bArr3);
                    }
                    c07Var.f396054o = s07Var3;
                }
                return 0;
            case 11:
                c07Var.f396055p = aVar3.c(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    jw jwVar3 = new jw();
                    if (bArr4 != null && bArr4.length > 0) {
                        jwVar3.parseFrom(bArr4);
                    }
                    c07Var.f396056q = jwVar3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
