package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class i26 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public long f401288d;

    /* renamed from: e, reason: collision with root package name */
    public String f401289e;

    /* renamed from: f, reason: collision with root package name */
    public String f401290f;

    /* renamed from: g, reason: collision with root package name */
    public String f401291g;

    /* renamed from: h, reason: collision with root package name */
    public String f401292h;

    /* renamed from: i, reason: collision with root package name */
    public String f401293i;

    /* renamed from: m, reason: collision with root package name */
    public int f401294m;

    /* renamed from: n, reason: collision with root package name */
    public int f401295n;

    /* renamed from: o, reason: collision with root package name */
    public int f401296o;

    /* renamed from: p, reason: collision with root package name */
    public int f401297p;

    /* renamed from: q, reason: collision with root package name */
    public int f401298q;

    /* renamed from: r, reason: collision with root package name */
    public String f401299r;

    /* renamed from: s, reason: collision with root package name */
    public d26 f401300s;

    /* renamed from: t, reason: collision with root package name */
    public int f401301t;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof i26)) {
            return false;
        }
        i26 i26Var = (i26) fVar;
        return oy0.f.a(Long.valueOf(this.f401288d), Long.valueOf(i26Var.f401288d)) && oy0.f.a(this.f401289e, i26Var.f401289e) && oy0.f.a(this.f401290f, i26Var.f401290f) && oy0.f.a(this.f401291g, i26Var.f401291g) && oy0.f.a(this.f401292h, i26Var.f401292h) && oy0.f.a(this.f401293i, i26Var.f401293i) && oy0.f.a(Integer.valueOf(this.f401294m), Integer.valueOf(i26Var.f401294m)) && oy0.f.a(Integer.valueOf(this.f401295n), Integer.valueOf(i26Var.f401295n)) && oy0.f.a(Integer.valueOf(this.f401296o), Integer.valueOf(i26Var.f401296o)) && oy0.f.a(Integer.valueOf(this.f401297p), Integer.valueOf(i26Var.f401297p)) && oy0.f.a(Integer.valueOf(this.f401298q), Integer.valueOf(i26Var.f401298q)) && oy0.f.a(this.f401299r, i26Var.f401299r) && oy0.f.a(this.f401300s, i26Var.f401300s) && oy0.f.a(Integer.valueOf(this.f401301t), Integer.valueOf(i26Var.f401301t));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.h(1, this.f401288d);
            String str = this.f401289e;
            if (str != null) {
                aVar.j(2, str);
            }
            String str2 = this.f401290f;
            if (str2 != null) {
                aVar.j(3, str2);
            }
            String str3 = this.f401291g;
            if (str3 != null) {
                aVar.j(4, str3);
            }
            String str4 = this.f401292h;
            if (str4 != null) {
                aVar.j(5, str4);
            }
            String str5 = this.f401293i;
            if (str5 != null) {
                aVar.j(6, str5);
            }
            aVar.e(7, this.f401294m);
            aVar.e(8, this.f401295n);
            aVar.e(9, this.f401296o);
            aVar.e(10, this.f401297p);
            aVar.e(11, this.f401298q);
            String str6 = this.f401299r;
            if (str6 != null) {
                aVar.j(12, str6);
            }
            d26 d26Var = this.f401300s;
            if (d26Var != null) {
                aVar.i(13, d26Var.computeSize());
                this.f401300s.writeFields(aVar);
            }
            aVar.e(14, this.f401301t);
            return 0;
        }
        if (i16 == 1) {
            int iH = gl5.a.h(1, this.f401288d) + 0;
            String str7 = this.f401289e;
            if (str7 != null) {
                iH += gl5.a.j(2, str7);
            }
            String str8 = this.f401290f;
            if (str8 != null) {
                iH += gl5.a.j(3, str8);
            }
            String str9 = this.f401291g;
            if (str9 != null) {
                iH += gl5.a.j(4, str9);
            }
            String str10 = this.f401292h;
            if (str10 != null) {
                iH += gl5.a.j(5, str10);
            }
            String str11 = this.f401293i;
            if (str11 != null) {
                iH += gl5.a.j(6, str11);
            }
            int iE = iH + gl5.a.e(7, this.f401294m) + gl5.a.e(8, this.f401295n) + gl5.a.e(9, this.f401296o) + gl5.a.e(10, this.f401297p) + gl5.a.e(11, this.f401298q);
            String str12 = this.f401299r;
            if (str12 != null) {
                iE += gl5.a.j(12, str12);
            }
            d26 d26Var2 = this.f401300s;
            if (d26Var2 != null) {
                iE += gl5.a.i(13, d26Var2.computeSize());
            }
            return iE + gl5.a.e(14, this.f401301t);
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
        i26 i26Var = (i26) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                i26Var.f401288d = aVar3.i(iIntValue);
                return 0;
            case 2:
                i26Var.f401289e = aVar3.k(iIntValue);
                return 0;
            case 3:
                i26Var.f401290f = aVar3.k(iIntValue);
                return 0;
            case 4:
                i26Var.f401291g = aVar3.k(iIntValue);
                return 0;
            case 5:
                i26Var.f401292h = aVar3.k(iIntValue);
                return 0;
            case 6:
                i26Var.f401293i = aVar3.k(iIntValue);
                return 0;
            case 7:
                i26Var.f401294m = aVar3.g(iIntValue);
                return 0;
            case 8:
                i26Var.f401295n = aVar3.g(iIntValue);
                return 0;
            case 9:
                i26Var.f401296o = aVar3.g(iIntValue);
                return 0;
            case 10:
                i26Var.f401297p = aVar3.g(iIntValue);
                return 0;
            case 11:
                i26Var.f401298q = aVar3.g(iIntValue);
                return 0;
            case 12:
                i26Var.f401299r = aVar3.k(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    d26 d26Var3 = new d26();
                    if (bArr != null && bArr.length > 0) {
                        d26Var3.parseFrom(bArr);
                    }
                    i26Var.f401300s = d26Var3;
                }
                return 0;
            case 14:
                i26Var.f401301t = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
