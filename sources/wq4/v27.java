package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class v27 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public s27 f412184d;

    /* renamed from: e, reason: collision with root package name */
    public int f412185e;

    /* renamed from: f, reason: collision with root package name */
    public int f412186f;

    /* renamed from: g, reason: collision with root package name */
    public int f412187g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f412188h;

    /* renamed from: i, reason: collision with root package name */
    public int f412189i;

    /* renamed from: m, reason: collision with root package name */
    public String f412190m;

    /* renamed from: n, reason: collision with root package name */
    public String f412191n;

    /* renamed from: o, reason: collision with root package name */
    public int f412192o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f412193p;

    /* renamed from: q, reason: collision with root package name */
    public String f412194q;

    /* renamed from: r, reason: collision with root package name */
    public int f412195r;

    /* renamed from: s, reason: collision with root package name */
    public String f412196s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof v27)) {
            return false;
        }
        v27 v27Var = (v27) fVar;
        return oy0.f.a(this.f412184d, v27Var.f412184d) && oy0.f.a(Integer.valueOf(this.f412185e), Integer.valueOf(v27Var.f412185e)) && oy0.f.a(Integer.valueOf(this.f412186f), Integer.valueOf(v27Var.f412186f)) && oy0.f.a(Integer.valueOf(this.f412187g), Integer.valueOf(v27Var.f412187g)) && oy0.f.a(Boolean.valueOf(this.f412188h), Boolean.valueOf(v27Var.f412188h)) && oy0.f.a(Integer.valueOf(this.f412189i), Integer.valueOf(v27Var.f412189i)) && oy0.f.a(this.f412190m, v27Var.f412190m) && oy0.f.a(this.f412191n, v27Var.f412191n) && oy0.f.a(Integer.valueOf(this.f412192o), Integer.valueOf(v27Var.f412192o)) && oy0.f.a(Boolean.valueOf(this.f412193p), Boolean.valueOf(v27Var.f412193p)) && oy0.f.a(this.f412194q, v27Var.f412194q) && oy0.f.a(Integer.valueOf(this.f412195r), Integer.valueOf(v27Var.f412195r)) && oy0.f.a(this.f412196s, v27Var.f412196s);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            s27 s27Var = this.f412184d;
            if (s27Var != null) {
                aVar.i(1, s27Var.computeSize());
                this.f412184d.writeFields(aVar);
            }
            aVar.e(2, this.f412185e);
            aVar.e(3, this.f412186f);
            aVar.e(4, this.f412187g);
            aVar.a(5, this.f412188h);
            aVar.e(6, this.f412189i);
            String str = this.f412190m;
            if (str != null) {
                aVar.j(7, str);
            }
            String str2 = this.f412191n;
            if (str2 != null) {
                aVar.j(8, str2);
            }
            aVar.e(9, this.f412192o);
            aVar.a(10, this.f412193p);
            String str3 = this.f412194q;
            if (str3 != null) {
                aVar.j(11, str3);
            }
            aVar.e(12, this.f412195r);
            String str4 = this.f412196s;
            if (str4 == null) {
                return 0;
            }
            aVar.j(13, str4);
            return 0;
        }
        if (i16 == 1) {
            s27 s27Var2 = this.f412184d;
            int i17 = (s27Var2 != null ? 0 + gl5.a.i(1, s27Var2.computeSize()) : 0) + gl5.a.e(2, this.f412185e) + gl5.a.e(3, this.f412186f) + gl5.a.e(4, this.f412187g) + gl5.a.a(5, this.f412188h) + gl5.a.e(6, this.f412189i);
            String str5 = this.f412190m;
            if (str5 != null) {
                i17 += gl5.a.j(7, str5);
            }
            String str6 = this.f412191n;
            if (str6 != null) {
                i17 += gl5.a.j(8, str6);
            }
            int iE = i17 + gl5.a.e(9, this.f412192o) + gl5.a.a(10, this.f412193p);
            String str7 = this.f412194q;
            if (str7 != null) {
                iE += gl5.a.j(11, str7);
            }
            int iE2 = iE + gl5.a.e(12, this.f412195r);
            String str8 = this.f412196s;
            return str8 != null ? iE2 + gl5.a.j(13, str8) : iE2;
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
        v27 v27Var = (v27) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i18);
                    s27 s27Var3 = new s27();
                    if (bArr != null && bArr.length > 0) {
                        s27Var3.parseFrom(bArr);
                    }
                    v27Var.f412184d = s27Var3;
                }
                return 0;
            case 2:
                v27Var.f412185e = aVar3.g(iIntValue);
                return 0;
            case 3:
                v27Var.f412186f = aVar3.g(iIntValue);
                return 0;
            case 4:
                v27Var.f412187g = aVar3.g(iIntValue);
                return 0;
            case 5:
                v27Var.f412188h = aVar3.c(iIntValue);
                return 0;
            case 6:
                v27Var.f412189i = aVar3.g(iIntValue);
                return 0;
            case 7:
                v27Var.f412190m = aVar3.k(iIntValue);
                return 0;
            case 8:
                v27Var.f412191n = aVar3.k(iIntValue);
                return 0;
            case 9:
                v27Var.f412192o = aVar3.g(iIntValue);
                return 0;
            case 10:
                v27Var.f412193p = aVar3.c(iIntValue);
                return 0;
            case 11:
                v27Var.f412194q = aVar3.k(iIntValue);
                return 0;
            case 12:
                v27Var.f412195r = aVar3.g(iIntValue);
                return 0;
            case 13:
                v27Var.f412196s = aVar3.k(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
