package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class wu5 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f413741d;

    /* renamed from: e, reason: collision with root package name */
    public long f413742e;

    /* renamed from: f, reason: collision with root package name */
    public long f413743f;

    /* renamed from: g, reason: collision with root package name */
    public int f413744g;

    /* renamed from: h, reason: collision with root package name */
    public long f413745h;

    /* renamed from: i, reason: collision with root package name */
    public nh5 f413746i;

    /* renamed from: m, reason: collision with root package name */
    public int f413747m;

    /* renamed from: n, reason: collision with root package name */
    public int f413748n;

    /* renamed from: o, reason: collision with root package name */
    public LinkedList f413749o = new LinkedList();

    /* renamed from: p, reason: collision with root package name */
    public int f413750p;

    /* renamed from: q, reason: collision with root package name */
    public int f413751q;

    /* renamed from: r, reason: collision with root package name */
    public long f413752r;

    /* renamed from: s, reason: collision with root package name */
    public long f413753s;

    /* renamed from: t, reason: collision with root package name */
    public long f413754t;

    /* renamed from: u, reason: collision with root package name */
    public int f413755u;

    /* renamed from: v, reason: collision with root package name */
    public long f413756v;

    /* renamed from: w, reason: collision with root package name */
    public nh5 f413757w;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wu5)) {
            return false;
        }
        wu5 wu5Var = (wu5) fVar;
        return oy0.f.a(this.BaseRequest, wu5Var.BaseRequest) && oy0.f.a(this.f413741d, wu5Var.f413741d) && oy0.f.a(Long.valueOf(this.f413742e), Long.valueOf(wu5Var.f413742e)) && oy0.f.a(Long.valueOf(this.f413743f), Long.valueOf(wu5Var.f413743f)) && oy0.f.a(Integer.valueOf(this.f413744g), Integer.valueOf(wu5Var.f413744g)) && oy0.f.a(Long.valueOf(this.f413745h), Long.valueOf(wu5Var.f413745h)) && oy0.f.a(this.f413746i, wu5Var.f413746i) && oy0.f.a(Integer.valueOf(this.f413747m), Integer.valueOf(wu5Var.f413747m)) && oy0.f.a(Integer.valueOf(this.f413748n), Integer.valueOf(wu5Var.f413748n)) && oy0.f.a(this.f413749o, wu5Var.f413749o) && oy0.f.a(Integer.valueOf(this.f413750p), Integer.valueOf(wu5Var.f413750p)) && oy0.f.a(Integer.valueOf(this.f413751q), Integer.valueOf(wu5Var.f413751q)) && oy0.f.a(Long.valueOf(this.f413752r), Long.valueOf(wu5Var.f413752r)) && oy0.f.a(Long.valueOf(this.f413753s), Long.valueOf(wu5Var.f413753s)) && oy0.f.a(Long.valueOf(this.f413754t), Long.valueOf(wu5Var.f413754t)) && oy0.f.a(Integer.valueOf(this.f413755u), Integer.valueOf(wu5Var.f413755u)) && oy0.f.a(Long.valueOf(this.f413756v), Long.valueOf(wu5Var.f413756v)) && oy0.f.a(this.f413757w, wu5Var.f413757w);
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
            String str = this.f413741d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.h(3, this.f413742e);
            aVar.h(4, this.f413743f);
            aVar.e(5, this.f413744g);
            aVar.h(6, this.f413745h);
            nh5 nh5Var = this.f413746i;
            if (nh5Var != null) {
                aVar.i(7, nh5Var.computeSize());
                this.f413746i.writeFields(aVar);
            }
            aVar.e(8, this.f413747m);
            aVar.e(11, this.f413748n);
            aVar.k(12, 3, this.f413749o);
            aVar.e(13, this.f413750p);
            aVar.e(14, this.f413751q);
            aVar.h(15, this.f413752r);
            aVar.h(16, this.f413753s);
            aVar.h(17, this.f413754t);
            aVar.e(18, this.f413755u);
            aVar.h(19, this.f413756v);
            nh5 nh5Var2 = this.f413757w;
            if (nh5Var2 == null) {
                return 0;
            }
            aVar.i(20, nh5Var2.computeSize());
            this.f413757w.writeFields(aVar);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? 0 + gl5.a.i(1, jdVar2.computeSize()) : 0;
            String str2 = this.f413741d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            int iH = i17 + gl5.a.h(3, this.f413742e) + gl5.a.h(4, this.f413743f) + gl5.a.e(5, this.f413744g) + gl5.a.h(6, this.f413745h);
            nh5 nh5Var3 = this.f413746i;
            if (nh5Var3 != null) {
                iH += gl5.a.i(7, nh5Var3.computeSize());
            }
            int iE = iH + gl5.a.e(8, this.f413747m) + gl5.a.e(11, this.f413748n) + gl5.a.k(12, 3, this.f413749o) + gl5.a.e(13, this.f413750p) + gl5.a.e(14, this.f413751q) + gl5.a.h(15, this.f413752r) + gl5.a.h(16, this.f413753s) + gl5.a.h(17, this.f413754t) + gl5.a.e(18, this.f413755u) + gl5.a.h(19, this.f413756v);
            nh5 nh5Var4 = this.f413757w;
            return nh5Var4 != null ? iE + gl5.a.i(20, nh5Var4.computeSize()) : iE;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f413749o.clear();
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
        wu5 wu5Var = (wu5) objArr[1];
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
                    wu5Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                wu5Var.f413741d = aVar3.k(iIntValue);
                return 0;
            case 3:
                wu5Var.f413742e = aVar3.i(iIntValue);
                return 0;
            case 4:
                wu5Var.f413743f = aVar3.i(iIntValue);
                return 0;
            case 5:
                wu5Var.f413744g = aVar3.g(iIntValue);
                return 0;
            case 6:
                wu5Var.f413745h = aVar3.i(iIntValue);
                return 0;
            case 7:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    nh5 nh5Var5 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var5.b(bArr3);
                    }
                    wu5Var.f413746i = nh5Var5;
                }
                return 0;
            case 8:
                wu5Var.f413747m = aVar3.g(iIntValue);
                return 0;
            case 9:
            case 10:
            default:
                return -1;
            case 11:
                wu5Var.f413748n = aVar3.g(iIntValue);
                return 0;
            case 12:
                byte[] bArr4 = aVar3.d(iIntValue).f181696a;
                jl5.a aVar4 = new jl5.a(bArr4, 0, bArr4.length);
                LinkedList linkedList = new LinkedList();
                while (aVar4.f280927c < aVar4.f280926b) {
                    linkedList.add(Long.valueOf(aVar4.g()));
                }
                wu5Var.f413749o = linkedList;
                return 0;
            case 13:
                wu5Var.f413750p = aVar3.g(iIntValue);
                return 0;
            case 14:
                wu5Var.f413751q = aVar3.g(iIntValue);
                return 0;
            case 15:
                wu5Var.f413752r = aVar3.i(iIntValue);
                return 0;
            case 16:
                wu5Var.f413753s = aVar3.i(iIntValue);
                return 0;
            case 17:
                wu5Var.f413754t = aVar3.i(iIntValue);
                return 0;
            case 18:
                wu5Var.f413755u = aVar3.g(iIntValue);
                return 0;
            case 19:
                wu5Var.f413756v = aVar3.i(iIntValue);
                return 0;
            case 20:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ3.get(i26);
                    nh5 nh5Var6 = new nh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        nh5Var6.b(bArr5);
                    }
                    wu5Var.f413757w = nh5Var6;
                }
                return 0;
        }
    }
}
