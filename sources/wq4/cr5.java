package wq4;

import java.util.LinkedList;

/* loaded from: classes9.dex */
public class cr5 extends df5 {

    /* renamed from: d */
    public int f396711d;

    /* renamed from: e */
    public float f396712e;

    /* renamed from: f */
    public float f396713f;

    /* renamed from: g */
    public int f396714g;

    /* renamed from: h */
    public String f396715h;

    /* renamed from: i */
    public String f396716i;

    /* renamed from: m */
    public int f396717m;

    /* renamed from: n */
    public int f396718n;

    /* renamed from: o */
    public int f396719o;

    /* renamed from: p */
    public nh5 f396720p;

    /* renamed from: q */
    public nh5 f396721q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof cr5)) {
            return false;
        }
        cr5 cr5Var = (cr5) fVar;
        return oy0.f.a(this.BaseRequest, cr5Var.BaseRequest) && oy0.f.a(Integer.valueOf(this.f396711d), Integer.valueOf(cr5Var.f396711d)) && oy0.f.a(Float.valueOf(this.f396712e), Float.valueOf(cr5Var.f396712e)) && oy0.f.a(Float.valueOf(this.f396713f), Float.valueOf(cr5Var.f396713f)) && oy0.f.a(Integer.valueOf(this.f396714g), Integer.valueOf(cr5Var.f396714g)) && oy0.f.a(this.f396715h, cr5Var.f396715h) && oy0.f.a(this.f396716i, cr5Var.f396716i) && oy0.f.a(Integer.valueOf(this.f396717m), Integer.valueOf(cr5Var.f396717m)) && oy0.f.a(Integer.valueOf(this.f396718n), Integer.valueOf(cr5Var.f396718n)) && oy0.f.a(Integer.valueOf(this.f396719o), Integer.valueOf(cr5Var.f396719o)) && oy0.f.a(this.f396720p, cr5Var.f396720p) && oy0.f.a(this.f396721q, cr5Var.f396721q);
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
            aVar.e(2, this.f396711d);
            aVar.d(3, this.f396712e);
            aVar.d(4, this.f396713f);
            aVar.e(5, this.f396714g);
            String str = this.f396715h;
            if (str != null) {
                aVar.j(6, str);
            }
            String str2 = this.f396716i;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            aVar.e(8, this.f396717m);
            aVar.e(9, this.f396718n);
            aVar.e(10, this.f396719o);
            nh5 nh5Var = this.f396720p;
            if (nh5Var != null) {
                aVar.i(11, nh5Var.computeSize());
                this.f396720p.writeFields(aVar);
            }
            nh5 nh5Var2 = this.f396721q;
            if (nh5Var2 != null) {
                aVar.i(12, nh5Var2.computeSize());
                this.f396721q.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = (jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0) + gl5.a.e(2, this.f396711d) + gl5.a.d(3, this.f396712e) + gl5.a.d(4, this.f396713f) + gl5.a.e(5, this.f396714g);
            String str3 = this.f396715h;
            if (str3 != null) {
                i17 += gl5.a.j(6, str3);
            }
            String str4 = this.f396716i;
            if (str4 != null) {
                i17 += gl5.a.j(7, str4);
            }
            int iE = i17 + gl5.a.e(8, this.f396717m) + gl5.a.e(9, this.f396718n) + gl5.a.e(10, this.f396719o);
            nh5 nh5Var3 = this.f396720p;
            if (nh5Var3 != null) {
                iE += gl5.a.i(11, nh5Var3.computeSize());
            }
            nh5 nh5Var4 = this.f396721q;
            return nh5Var4 != null ? iE + gl5.a.i(12, nh5Var4.computeSize()) : iE;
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
        cr5 cr5Var = (cr5) objArr[1];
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
                    cr5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                cr5Var.f396711d = aVar3.g(iIntValue);
                return 0;
            case 3:
                cr5Var.f396712e = aVar3.f(iIntValue);
                return 0;
            case 4:
                cr5Var.f396713f = aVar3.f(iIntValue);
                return 0;
            case 5:
                cr5Var.f396714g = aVar3.g(iIntValue);
                return 0;
            case 6:
                cr5Var.f396715h = aVar3.k(iIntValue);
                return 0;
            case 7:
                cr5Var.f396716i = aVar3.k(iIntValue);
                return 0;
            case 8:
                cr5Var.f396717m = aVar3.g(iIntValue);
                return 0;
            case 9:
                cr5Var.f396718n = aVar3.g(iIntValue);
                return 0;
            case 10:
                cr5Var.f396719o = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var5 = new nh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        nh5Var5.b(bArr2);
                    }
                    cr5Var.f396720p = nh5Var5;
                }
                return 0;
            case 12:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var6 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var6.b(bArr3);
                    }
                    cr5Var.f396721q = nh5Var6;
                }
                return 0;
            default:
                return -1;
        }
    }
}
