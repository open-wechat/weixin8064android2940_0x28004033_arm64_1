package wq4;

/* loaded from: classes10.dex */
public class jj0 extends com.tencent.mm.protobuf.f {

    /* renamed from: d */
    public long f402424d;

    /* renamed from: e */
    public String f402425e;

    /* renamed from: f */
    public long f402426f;

    /* renamed from: g */
    public long f402427g;

    /* renamed from: h */
    public String f402428h;

    /* renamed from: i */
    public String f402429i;

    /* renamed from: m */
    public int f402430m;

    /* renamed from: n */
    public String f402431n;

    /* renamed from: o */
    public boolean f402432o;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof jj0)) {
            return false;
        }
        jj0 jj0Var = (jj0) fVar;
        return oy0.f.a(Long.valueOf(this.f402424d), Long.valueOf(jj0Var.f402424d)) && oy0.f.a(this.f402425e, jj0Var.f402425e) && oy0.f.a(Long.valueOf(this.f402426f), Long.valueOf(jj0Var.f402426f)) && oy0.f.a(Long.valueOf(this.f402427g), Long.valueOf(jj0Var.f402427g)) && oy0.f.a(this.f402428h, jj0Var.f402428h) && oy0.f.a(this.f402429i, jj0Var.f402429i) && oy0.f.a(Integer.valueOf(this.f402430m), Integer.valueOf(jj0Var.f402430m)) && oy0.f.a(this.f402431n, jj0Var.f402431n) && oy0.f.a(Boolean.valueOf(this.f402432o), Boolean.valueOf(jj0Var.f402432o));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(5, this.f402424d);
            String str = this.f402425e;
            if (str != null) {
                aVar.j(6, str);
            }
            aVar.h(10, this.f402426f);
            aVar.h(11, this.f402427g);
            String str2 = this.f402428h;
            if (str2 != null) {
                aVar.j(12, str2);
            }
            String str3 = this.f402429i;
            if (str3 != null) {
                aVar.j(13, str3);
            }
            aVar.e(16, this.f402430m);
            String str4 = this.f402431n;
            if (str4 != null) {
                aVar.j(17, str4);
            }
            aVar.a(18, this.f402432o);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(5, this.f402424d) + 0;
            String str5 = this.f402425e;
            if (str5 != null) {
                iH += gl5.a.j(6, str5);
            }
            int iH2 = iH + gl5.a.h(10, this.f402426f) + gl5.a.h(11, this.f402427g);
            String str6 = this.f402428h;
            if (str6 != null) {
                iH2 += gl5.a.j(12, str6);
            }
            String str7 = this.f402429i;
            if (str7 != null) {
                iH2 += gl5.a.j(13, str7);
            }
            int iE = iH2 + gl5.a.e(16, this.f402430m);
            String str8 = this.f402431n;
            if (str8 != null) {
                iE += gl5.a.j(17, str8);
            }
            return iE + gl5.a.a(18, this.f402432o);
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
        jj0 jj0Var = (jj0) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 5:
                jj0Var.f402424d = aVar3.i(iIntValue);
                return 0;
            case 6:
                jj0Var.f402425e = aVar3.k(iIntValue);
                return 0;
            case 7:
            case 8:
            case 9:
            case 14:
            case 15:
            default:
                return -1;
            case 10:
                jj0Var.f402426f = aVar3.i(iIntValue);
                return 0;
            case 11:
                jj0Var.f402427g = aVar3.i(iIntValue);
                return 0;
            case 12:
                jj0Var.f402428h = aVar3.k(iIntValue);
                return 0;
            case 13:
                jj0Var.f402429i = aVar3.k(iIntValue);
                return 0;
            case 16:
                jj0Var.f402430m = aVar3.g(iIntValue);
                return 0;
            case 17:
                jj0Var.f402431n = aVar3.k(iIntValue);
                return 0;
            case 18:
                jj0Var.f402432o = aVar3.c(iIntValue);
                return 0;
        }
    }
}
