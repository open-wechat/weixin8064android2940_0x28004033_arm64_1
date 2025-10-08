package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class qg6 extends df5 {

    /* renamed from: d, reason: collision with root package name */
    public String f408256d;

    /* renamed from: e, reason: collision with root package name */
    public String f408257e;

    /* renamed from: f, reason: collision with root package name */
    public int f408258f;

    /* renamed from: g, reason: collision with root package name */
    public int f408259g;

    /* renamed from: h, reason: collision with root package name */
    public int f408260h;

    /* renamed from: i, reason: collision with root package name */
    public String f408261i;

    /* renamed from: m, reason: collision with root package name */
    public String f408262m;

    /* renamed from: n, reason: collision with root package name */
    public String f408263n;

    /* renamed from: o, reason: collision with root package name */
    public int f408264o;

    /* renamed from: p, reason: collision with root package name */
    public String f408265p;

    /* renamed from: q, reason: collision with root package name */
    public final LinkedList f408266q = new LinkedList();

    /* renamed from: r, reason: collision with root package name */
    public int f408267r;

    /* renamed from: s, reason: collision with root package name */
    public int f408268s;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof qg6)) {
            return false;
        }
        qg6 qg6Var = (qg6) fVar;
        return oy0.f.a(this.BaseRequest, qg6Var.BaseRequest) && oy0.f.a(this.f408256d, qg6Var.f408256d) && oy0.f.a(this.f408257e, qg6Var.f408257e) && oy0.f.a(Integer.valueOf(this.f408258f), Integer.valueOf(qg6Var.f408258f)) && oy0.f.a(Integer.valueOf(this.f408259g), Integer.valueOf(qg6Var.f408259g)) && oy0.f.a(Integer.valueOf(this.f408260h), Integer.valueOf(qg6Var.f408260h)) && oy0.f.a(this.f408261i, qg6Var.f408261i) && oy0.f.a(this.f408262m, qg6Var.f408262m) && oy0.f.a(this.f408263n, qg6Var.f408263n) && oy0.f.a(Integer.valueOf(this.f408264o), Integer.valueOf(qg6Var.f408264o)) && oy0.f.a(this.f408265p, qg6Var.f408265p) && oy0.f.a(this.f408266q, qg6Var.f408266q) && oy0.f.a(Integer.valueOf(this.f408267r), Integer.valueOf(qg6Var.f408267r)) && oy0.f.a(Integer.valueOf(this.f408268s), Integer.valueOf(qg6Var.f408268s));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f408266q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            jd jdVar = this.BaseRequest;
            if (jdVar != null) {
                aVar.i(1, jdVar.computeSize());
                this.BaseRequest.writeFields(aVar);
            }
            String str = this.f408256d;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f408257e;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f408258f);
            aVar.e(5, this.f408259g);
            aVar.e(6, this.f408260h);
            String str3 = this.f408261i;
            if (str3 != null) {
                aVar.j(7, str3);
            }
            String str4 = this.f408262m;
            if (str4 != null) {
                aVar.j(8, str4);
            }
            String str5 = this.f408263n;
            if (str5 != null) {
                aVar.j(9, str5);
            }
            aVar.e(10, this.f408264o);
            String str6 = this.f408265p;
            if (str6 != null) {
                aVar.j(11, str6);
            }
            aVar.g(12, 8, linkedList);
            aVar.e(13, this.f408267r);
            aVar.e(14, this.f408268s);
            return 0;
        }
        if (i16 == 1) {
            jd jdVar2 = this.BaseRequest;
            int i17 = jdVar2 != null ? gl5.a.i(1, jdVar2.computeSize()) + 0 : 0;
            String str7 = this.f408256d;
            if (str7 != null) {
                i17 += gl5.a.j(2, str7);
            }
            String str8 = this.f408257e;
            if (str8 != null) {
                i17 += gl5.a.j(3, str8);
            }
            int iE = i17 + gl5.a.e(4, this.f408258f) + gl5.a.e(5, this.f408259g) + gl5.a.e(6, this.f408260h);
            String str9 = this.f408261i;
            if (str9 != null) {
                iE += gl5.a.j(7, str9);
            }
            String str10 = this.f408262m;
            if (str10 != null) {
                iE += gl5.a.j(8, str10);
            }
            String str11 = this.f408263n;
            if (str11 != null) {
                iE += gl5.a.j(9, str11);
            }
            int iE2 = iE + gl5.a.e(10, this.f408264o);
            String str12 = this.f408265p;
            if (str12 != null) {
                iE2 += gl5.a.j(11, str12);
            }
            return iE2 + gl5.a.g(12, 8, linkedList) + gl5.a.e(13, this.f408267r) + gl5.a.e(14, this.f408268s);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList.clear();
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
        qg6 qg6Var = (qg6) objArr[1];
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
                    qg6Var.BaseRequest = jdVar3;
                }
                return 0;
            case 2:
                qg6Var.f408256d = aVar3.k(iIntValue);
                return 0;
            case 3:
                qg6Var.f408257e = aVar3.k(iIntValue);
                return 0;
            case 4:
                qg6Var.f408258f = aVar3.g(iIntValue);
                return 0;
            case 5:
                qg6Var.f408259g = aVar3.g(iIntValue);
                return 0;
            case 6:
                qg6Var.f408260h = aVar3.g(iIntValue);
                return 0;
            case 7:
                qg6Var.f408261i = aVar3.k(iIntValue);
                return 0;
            case 8:
                qg6Var.f408262m = aVar3.k(iIntValue);
                return 0;
            case 9:
                qg6Var.f408263n = aVar3.k(iIntValue);
                return 0;
            case 10:
                qg6Var.f408264o = aVar3.g(iIntValue);
                return 0;
            case 11:
                qg6Var.f408265p = aVar3.k(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    a06 a06Var = new a06();
                    if (bArr3 != null && bArr3.length > 0) {
                        a06Var.parseFrom(bArr3);
                    }
                    qg6Var.f408266q.add(a06Var);
                }
                return 0;
            case 13:
                qg6Var.f408267r = aVar3.g(iIntValue);
                return 0;
            case 14:
                qg6Var.f408268s = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
