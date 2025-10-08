package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class ug6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f411597d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f411598e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f411599f;

    /* renamed from: h, reason: collision with root package name */
    public String f411601h;

    /* renamed from: i, reason: collision with root package name */
    public String f411602i;

    /* renamed from: m, reason: collision with root package name */
    public String f411603m;

    /* renamed from: n, reason: collision with root package name */
    public String f411604n;

    /* renamed from: o, reason: collision with root package name */
    public int f411605o;

    /* renamed from: q, reason: collision with root package name */
    public int f411607q;

    /* renamed from: r, reason: collision with root package name */
    public th6 f411608r;

    /* renamed from: t, reason: collision with root package name */
    public zf0 f411610t;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f411600g = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public LinkedList f411606p = new LinkedList();

    /* renamed from: s, reason: collision with root package name */
    public LinkedList f411609s = new LinkedList();

    static {
        new ug6();
    }

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof ug6)) {
            return false;
        }
        ug6 ug6Var = (ug6) fVar;
        return oy0.f.a(this.BaseRequest, ug6Var.BaseRequest) && oy0.f.a(this.f411597d, ug6Var.f411597d) && oy0.f.a(Boolean.valueOf(this.f411598e), Boolean.valueOf(ug6Var.f411598e)) && oy0.f.a(Boolean.valueOf(this.f411599f), Boolean.valueOf(ug6Var.f411599f)) && oy0.f.a(this.f411600g, ug6Var.f411600g) && oy0.f.a(this.f411601h, ug6Var.f411601h) && oy0.f.a(this.f411602i, ug6Var.f411602i) && oy0.f.a(this.f411603m, ug6Var.f411603m) && oy0.f.a(this.f411604n, ug6Var.f411604n) && oy0.f.a(Integer.valueOf(this.f411605o), Integer.valueOf(ug6Var.f411605o)) && oy0.f.a(this.f411606p, ug6Var.f411606p) && oy0.f.a(Integer.valueOf(this.f411607q), Integer.valueOf(ug6Var.f411607q)) && oy0.f.a(this.f411608r, ug6Var.f411608r) && oy0.f.a(this.f411609s, ug6Var.f411609s) && oy0.f.a(this.f411610t, ug6Var.f411610t);
    }

    @Override // wq4.df5, wq4.lo3
    public jd getBaseRequest() {
        return this.BaseRequest;
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f newInstance() {
        return new ug6();
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f411600g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f411597d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.a(3, this.f411598e);
            aVar.a(4, this.f411599f);
            aVar.g(5, 1, linkedList);
            String str2 = this.f411601h;
            if (str2 != null) {
                aVar.j(6, str2);
            }
            String str3 = this.f411602i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f411603m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f411604n;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            aVar.e(10, this.f411605o);
            aVar.g(11, 1, this.f411606p);
            aVar.e(12, this.f411607q);
            th6 th6Var = this.f411608r;
            if (th6Var != null) {
                aVar.i(13, th6Var.computeSize());
                this.f411608r.writeFields(aVar);
            }
            aVar.g(14, 1, this.f411609s);
            zf0 zf0Var = this.f411610t;
            if (zf0Var != null) {
                aVar.i(15, zf0Var.computeSize());
                this.f411610t.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            String str6 = this.f411597d;
            if (str6 != null) {
                i17 += gl5.a.j(2, str6);
            }
            int iA = i17 + gl5.a.a(3, this.f411598e) + gl5.a.a(4, this.f411599f) + gl5.a.g(5, 1, linkedList);
            String str7 = this.f411601h;
            if (str7 != null) {
                iA += gl5.a.j(6, str7);
            }
            String str8 = this.f411602i;
            if (str8 != null) {
                iA += gl5.a.j(7, str8);
            }
            String str9 = this.f411603m;
            if (str9 != null) {
                iA += gl5.a.j(8, str9);
            }
            String str10 = this.f411604n;
            if (str10 != null) {
                iA += gl5.a.j(9, str10);
            }
            int iE = iA + gl5.a.e(10, this.f411605o) + gl5.a.g(11, 1, this.f411606p) + gl5.a.e(12, this.f411607q);
            th6 th6Var2 = this.f411608r;
            if (th6Var2 != null) {
                iE += gl5.a.i(13, th6Var2.computeSize());
            }
            int iG = iE + gl5.a.g(14, 1, this.f411609s);
            zf0 zf0Var2 = this.f411610t;
            return zf0Var2 != null ? iG + gl5.a.i(15, zf0Var2.computeSize()) : iG;
        }
        if (i16 == 2) {
            linkedList.clear();
            this.f411606p.clear();
            this.f411609s.clear();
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
                    this.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                this.f411597d = aVar3.k(iIntValue);
                return 0;
            case 3:
                this.f411598e = aVar3.c(iIntValue);
                return 0;
            case 4:
                this.f411599f = aVar3.c(iIntValue);
                return 0;
            case 5:
                linkedList.add(aVar3.k(iIntValue));
                return 0;
            case 6:
                this.f411601h = aVar3.k(iIntValue);
                return 0;
            case 7:
                this.f411602i = aVar3.k(iIntValue);
                return 0;
            case 8:
                this.f411603m = aVar3.k(iIntValue);
                return 0;
            case 9:
                this.f411604n = aVar3.k(iIntValue);
                return 0;
            case 10:
                this.f411605o = aVar3.g(iIntValue);
                return 0;
            case 11:
                this.f411606p.add(aVar3.k(iIntValue));
                return 0;
            case 12:
                this.f411607q = aVar3.g(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i19);
                    th6 th6Var3 = new th6();
                    if (bArr2 != null && bArr2.length > 0) {
                        th6Var3.parseFrom(bArr2);
                    }
                    this.f411608r = th6Var3;
                }
                return 0;
            case 14:
                this.f411609s.add(aVar3.k(iIntValue));
                return 0;
            case 15:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i26);
                    zf0 zf0Var3 = new zf0();
                    if (bArr3 != null && bArr3.length > 0) {
                        zf0Var3.parseFrom(bArr3);
                    }
                    this.f411610t = zf0Var3;
                }
                return 0;
            default:
                return -1;
        }
    }

    @Override // com.tencent.mm.protobuf.f
    public com.tencent.mm.protobuf.f parseFrom(byte[] bArr) {
        return (ug6) super.parseFrom(bArr);
    }

    @Override // wq4.df5, wq4.lo3
    public lo3 setBaseRequest(jd jdVar) {
        this.BaseRequest = jdVar;
        return this;
    }
}
