package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class zz4 extends df5 {

    /* renamed from: d */
    public String f416514d;

    /* renamed from: e */
    public String f416515e;

    /* renamed from: f */
    public int f416516f;

    /* renamed from: g */
    public long f416517g;

    /* renamed from: h */
    public int f416518h;

    /* renamed from: i */
    public long f416519i;

    /* renamed from: m */
    public si3 f416520m;

    /* renamed from: n */
    public int f416521n;

    /* renamed from: o */
    public String f416522o;

    /* renamed from: p */
    public String f416523p;

    /* renamed from: q */
    public String f416524q;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof zz4)) {
            return false;
        }
        zz4 zz4Var = (zz4) fVar;
        return oy0.f.a(this.BaseRequest, zz4Var.BaseRequest) && oy0.f.a(this.f416514d, zz4Var.f416514d) && oy0.f.a(this.f416515e, zz4Var.f416515e) && oy0.f.a(Integer.valueOf(this.f416516f), Integer.valueOf(zz4Var.f416516f)) && oy0.f.a(Long.valueOf(this.f416517g), Long.valueOf(zz4Var.f416517g)) && oy0.f.a(Integer.valueOf(this.f416518h), Integer.valueOf(zz4Var.f416518h)) && oy0.f.a(Long.valueOf(this.f416519i), Long.valueOf(zz4Var.f416519i)) && oy0.f.a(this.f416520m, zz4Var.f416520m) && oy0.f.a(Integer.valueOf(this.f416521n), Integer.valueOf(zz4Var.f416521n)) && oy0.f.a(this.f416522o, zz4Var.f416522o) && oy0.f.a(this.f416523p, zz4Var.f416523p) && oy0.f.a(this.f416524q, zz4Var.f416524q);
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
            String str = this.f416514d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f416515e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f416516f);
            aVar.h(5, this.f416517g);
            aVar.e(10, this.f416518h);
            aVar.h(11, this.f416519i);
            si3 si3Var = this.f416520m;
            if (si3Var != null) {
                aVar.i(12, si3Var.computeSize());
                this.f416520m.writeFields(aVar);
            }
            aVar.e(100, this.f416521n);
            String str3 = this.f416522o;
            if (str3 != null) {
                aVar.j(101, str3);
            }
            String str4 = this.f416523p;
            if (str4 != null) {
                aVar.j(102, str4);
            }
            String str5 = this.f416524q;
            if (str5 != null) {
                aVar.j(103, str5);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str6 = this.f416514d;
            if (str6 != null) {
                i17 += gl5.a.j(2, str6);
            }
            String str7 = this.f416515e;
            if (str7 != null) {
                i17 += gl5.a.j(3, str7);
            }
            int iE = i17 + gl5.a.e(4, this.f416516f) + gl5.a.h(5, this.f416517g) + gl5.a.e(10, this.f416518h) + gl5.a.h(11, this.f416519i);
            si3 si3Var2 = this.f416520m;
            if (si3Var2 != null) {
                iE += gl5.a.i(12, si3Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(100, this.f416521n);
            String str8 = this.f416522o;
            if (str8 != null) {
                iE2 += gl5.a.j(101, str8);
            }
            String str9 = this.f416523p;
            if (str9 != null) {
                iE2 += gl5.a.j(102, str9);
            }
            String str10 = this.f416524q;
            return str10 != null ? iE2 + gl5.a.j(103, str10) : iE2;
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
        zz4 zz4Var = (zz4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        if (iIntValue == 1) {
            LinkedList linkedListJ = aVar3.j(iIntValue);
            int size = linkedListJ.size();
            for (int i18 = 0; i18 < size; i18++) {
                byte[] bArr = (byte[]) linkedListJ.get(i18);
                jd jdVar3 = new jd();
                if (bArr != null && bArr.length > 0) {
                    jdVar3.parseFrom(bArr);
                }
                zz4Var.BaseRequest = jdVar3;
            }
            return 0;
        }
        if (iIntValue == 2) {
            zz4Var.f416514d = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 3) {
            zz4Var.f416515e = aVar3.k(iIntValue);
            return 0;
        }
        if (iIntValue == 4) {
            zz4Var.f416516f = aVar3.g(iIntValue);
            return 0;
        }
        if (iIntValue == 5) {
            zz4Var.f416517g = aVar3.i(iIntValue);
            return 0;
        }
        switch (iIntValue) {
            case 10:
                zz4Var.f416518h = aVar3.g(iIntValue);
                return 0;
            case 11:
                zz4Var.f416519i = aVar3.i(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    si3 si3Var3 = new si3();
                    if (bArr2 != null && bArr2.length > 0) {
                        si3Var3.parseFrom(bArr2);
                    }
                    zz4Var.f416520m = si3Var3;
                }
                return 0;
            default:
                switch (iIntValue) {
                    case 100:
                        zz4Var.f416521n = aVar3.g(iIntValue);
                        return 0;
                    case 101:
                        zz4Var.f416522o = aVar3.k(iIntValue);
                        return 0;
                    case 102:
                        zz4Var.f416523p = aVar3.k(iIntValue);
                        return 0;
                    case 103:
                        zz4Var.f416524q = aVar3.k(iIntValue);
                        return 0;
                    default:
                        return -1;
                }
        }
    }
}
