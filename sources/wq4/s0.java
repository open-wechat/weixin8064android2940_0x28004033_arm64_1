package wq4;

import java.util.LinkedList;

/* loaded from: classes11.dex */
public class s0 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f409477d;

    /* renamed from: e, reason: collision with root package name */
    public int f409478e;

    /* renamed from: f, reason: collision with root package name */
    public String f409479f;

    /* renamed from: g, reason: collision with root package name */
    public String f409480g;

    /* renamed from: h, reason: collision with root package name */
    public String f409481h;

    /* renamed from: i, reason: collision with root package name */
    public String f409482i;

    /* renamed from: m, reason: collision with root package name */
    public int f409483m;

    /* renamed from: n, reason: collision with root package name */
    public int f409484n;

    /* renamed from: o, reason: collision with root package name */
    public o06 f409485o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) fVar;
        return oy0.f.a(this.BaseRequest, s0Var.BaseRequest) && oy0.f.a(this.f409477d, s0Var.f409477d) && oy0.f.a(Integer.valueOf(this.f409478e), Integer.valueOf(s0Var.f409478e)) && oy0.f.a(this.f409479f, s0Var.f409479f) && oy0.f.a(this.f409480g, s0Var.f409480g) && oy0.f.a(this.f409481h, s0Var.f409481h) && oy0.f.a(this.f409482i, s0Var.f409482i) && oy0.f.a(Integer.valueOf(this.f409483m), Integer.valueOf(s0Var.f409483m)) && oy0.f.a(Integer.valueOf(this.f409484n), Integer.valueOf(s0Var.f409484n)) && oy0.f.a(this.f409485o, s0Var.f409485o);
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
            String str = this.f409477d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f409478e);
            String str2 = this.f409479f;
            if (str2 != null) {
                aVar.j(4, str2);
            }
            String str3 = this.f409480g;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f409481h;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f409482i;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.e(8, this.f409483m);
            aVar.e(9, this.f409484n);
            o06 o06Var = this.f409485o;
            if (o06Var != null) {
                aVar.i(10, o06Var.computeSize());
                this.f409485o.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str6 = this.f409477d;
            if (str6 != null) {
                i17 += gl5.a.j(2, str6);
            }
            int iE = i17 + gl5.a.e(3, this.f409478e);
            String str7 = this.f409479f;
            if (str7 != null) {
                iE += gl5.a.j(4, str7);
            }
            String str8 = this.f409480g;
            if (str8 != null) {
                iE += gl5.a.j(5, str8);
            }
            String str9 = this.f409481h;
            if (str9 != null) {
                iE += gl5.a.j(6, str9);
            }
            String str10 = this.f409482i;
            if (str10 != null) {
                iE += gl5.a.j(7, str10);
            }
            int iE2 = iE + gl5.a.e(8, this.f409483m) + gl5.a.e(9, this.f409484n);
            o06 o06Var2 = this.f409485o;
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
        s0 s0Var = (s0) objArr[1];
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
                    s0Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                s0Var.f409477d = aVar3.k(iIntValue);
                return 0;
            case 3:
                s0Var.f409478e = aVar3.g(iIntValue);
                return 0;
            case 4:
                s0Var.f409479f = aVar3.k(iIntValue);
                return 0;
            case 5:
                s0Var.f409480g = aVar3.k(iIntValue);
                return 0;
            case 6:
                s0Var.f409481h = aVar3.k(iIntValue);
                return 0;
            case 7:
                s0Var.f409482i = aVar3.k(iIntValue);
                return 0;
            case 8:
                s0Var.f409483m = aVar3.g(iIntValue);
                return 0;
            case 9:
                s0Var.f409484n = aVar3.g(iIntValue);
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
                    s0Var.f409485o = o06Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
