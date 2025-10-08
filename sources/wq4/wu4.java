package wq4;

import java.util.LinkedList;

/* loaded from: classes10.dex */
public class wu4 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f413729d;

    /* renamed from: e, reason: collision with root package name */
    public String f413730e;

    /* renamed from: f, reason: collision with root package name */
    public String f413731f;

    /* renamed from: g, reason: collision with root package name */
    public int f413732g;

    /* renamed from: h, reason: collision with root package name */
    public String f413733h;

    /* renamed from: i, reason: collision with root package name */
    public String f413734i;

    /* renamed from: m, reason: collision with root package name */
    public String f413735m;

    /* renamed from: n, reason: collision with root package name */
    public int f413736n;

    /* renamed from: o, reason: collision with root package name */
    public String f413737o;

    /* renamed from: p, reason: collision with root package name */
    public String f413738p;

    /* renamed from: q, reason: collision with root package name */
    public long f413739q;

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f413740r = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof wu4)) {
            return false;
        }
        wu4 wu4Var = (wu4) fVar;
        return oy0.f.a(Integer.valueOf(this.f413729d), Integer.valueOf(wu4Var.f413729d)) && oy0.f.a(this.f413730e, wu4Var.f413730e) && oy0.f.a(this.f413731f, wu4Var.f413731f) && oy0.f.a(Integer.valueOf(this.f413732g), Integer.valueOf(wu4Var.f413732g)) && oy0.f.a(this.f413733h, wu4Var.f413733h) && oy0.f.a(this.f413734i, wu4Var.f413734i) && oy0.f.a(this.f413735m, wu4Var.f413735m) && oy0.f.a(Integer.valueOf(this.f413736n), Integer.valueOf(wu4Var.f413736n)) && oy0.f.a(this.f413737o, wu4Var.f413737o) && oy0.f.a(this.f413738p, wu4Var.f413738p) && oy0.f.a(Long.valueOf(this.f413739q), Long.valueOf(wu4Var.f413739q)) && oy0.f.a(this.f413740r, wu4Var.f413740r);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f413740r;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f413729d);
            String str = this.f413730e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f413731f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            aVar.e(4, this.f413732g);
            String str3 = this.f413733h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            String str4 = this.f413734i;
            if (str4 != null) {
                aVar.j(6, str4);
            }
            String str5 = this.f413735m;
            if (str5 != null) {
                aVar.j(7, str5);
            }
            aVar.e(8, this.f413736n);
            String str6 = this.f413737o;
            if (str6 != null) {
                aVar.j(9, str6);
            }
            String str7 = this.f413738p;
            if (str7 != null) {
                aVar.j(10, str7);
            }
            aVar.h(11, this.f413739q);
            aVar.g(12, 8, linkedList);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f413729d) + 0;
            String str8 = this.f413730e;
            if (str8 != null) {
                iE += gl5.a.j(2, str8);
            }
            String str9 = this.f413731f;
            if (str9 != null) {
                iE += gl5.a.j(3, str9);
            }
            int iE2 = iE + gl5.a.e(4, this.f413732g);
            String str10 = this.f413733h;
            if (str10 != null) {
                iE2 += gl5.a.j(5, str10);
            }
            String str11 = this.f413734i;
            if (str11 != null) {
                iE2 += gl5.a.j(6, str11);
            }
            String str12 = this.f413735m;
            if (str12 != null) {
                iE2 += gl5.a.j(7, str12);
            }
            int iE3 = iE2 + gl5.a.e(8, this.f413736n);
            String str13 = this.f413737o;
            if (str13 != null) {
                iE3 += gl5.a.j(9, str13);
            }
            String str14 = this.f413738p;
            if (str14 != null) {
                iE3 += gl5.a.j(10, str14);
            }
            return iE3 + gl5.a.h(11, this.f413739q) + gl5.a.g(12, 8, linkedList);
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
        wu4 wu4Var = (wu4) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                wu4Var.f413729d = aVar3.g(iIntValue);
                return 0;
            case 2:
                wu4Var.f413730e = aVar3.k(iIntValue);
                return 0;
            case 3:
                wu4Var.f413731f = aVar3.k(iIntValue);
                return 0;
            case 4:
                wu4Var.f413732g = aVar3.g(iIntValue);
                return 0;
            case 5:
                wu4Var.f413733h = aVar3.k(iIntValue);
                return 0;
            case 6:
                wu4Var.f413734i = aVar3.k(iIntValue);
                return 0;
            case 7:
                wu4Var.f413735m = aVar3.k(iIntValue);
                return 0;
            case 8:
                wu4Var.f413736n = aVar3.g(iIntValue);
                return 0;
            case 9:
                wu4Var.f413737o = aVar3.k(iIntValue);
                return 0;
            case 10:
                wu4Var.f413738p = aVar3.k(iIntValue);
                return 0;
            case 11:
                wu4Var.f413739q = aVar3.i(iIntValue);
                return 0;
            case 12:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    lu4 lu4Var = new lu4();
                    if (bArr2 != null && bArr2.length > 0) {
                        lu4Var.parseFrom(bArr2);
                    }
                    wu4Var.f413740r.add(lu4Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
