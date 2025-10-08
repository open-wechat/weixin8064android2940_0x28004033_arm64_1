package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class o25 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public int f406192d;

    /* renamed from: e, reason: collision with root package name */
    public long f406193e;

    /* renamed from: f, reason: collision with root package name */
    public int f406194f;

    /* renamed from: h, reason: collision with root package name */
    public int f406196h;

    /* renamed from: i, reason: collision with root package name */
    public int f406197i;

    /* renamed from: m, reason: collision with root package name */
    public int f406198m;

    /* renamed from: n, reason: collision with root package name */
    public long f406199n;

    /* renamed from: o, reason: collision with root package name */
    public int f406200o;

    /* renamed from: p, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f406201p;

    /* renamed from: q, reason: collision with root package name */
    public int f406202q;

    /* renamed from: r, reason: collision with root package name */
    public int f406203r;

    /* renamed from: s, reason: collision with root package name */
    public String f406204s;

    /* renamed from: t, reason: collision with root package name */
    public int f406205t;

    /* renamed from: v, reason: collision with root package name */
    public int f406207v;

    /* renamed from: w, reason: collision with root package name */
    public String f406208w;

    /* renamed from: x, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f406209x;

    /* renamed from: y, reason: collision with root package name */
    public int f406210y;

    /* renamed from: g, reason: collision with root package name */
    public final LinkedList f406195g = new LinkedList();

    /* renamed from: u, reason: collision with root package name */
    public final LinkedList f406206u = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof o25)) {
            return false;
        }
        o25 o25Var = (o25) fVar;
        return oy0.f.a(this.BaseResponse, o25Var.BaseResponse) && oy0.f.a(Integer.valueOf(this.f406192d), Integer.valueOf(o25Var.f406192d)) && oy0.f.a(Long.valueOf(this.f406193e), Long.valueOf(o25Var.f406193e)) && oy0.f.a(Integer.valueOf(this.f406194f), Integer.valueOf(o25Var.f406194f)) && oy0.f.a(this.f406195g, o25Var.f406195g) && oy0.f.a(Integer.valueOf(this.f406196h), Integer.valueOf(o25Var.f406196h)) && oy0.f.a(Integer.valueOf(this.f406197i), Integer.valueOf(o25Var.f406197i)) && oy0.f.a(Integer.valueOf(this.f406198m), Integer.valueOf(o25Var.f406198m)) && oy0.f.a(Long.valueOf(this.f406199n), Long.valueOf(o25Var.f406199n)) && oy0.f.a(Integer.valueOf(this.f406200o), Integer.valueOf(o25Var.f406200o)) && oy0.f.a(this.f406201p, o25Var.f406201p) && oy0.f.a(Integer.valueOf(this.f406202q), Integer.valueOf(o25Var.f406202q)) && oy0.f.a(Integer.valueOf(this.f406203r), Integer.valueOf(o25Var.f406203r)) && oy0.f.a(this.f406204s, o25Var.f406204s) && oy0.f.a(Integer.valueOf(this.f406205t), Integer.valueOf(o25Var.f406205t)) && oy0.f.a(this.f406206u, o25Var.f406206u) && oy0.f.a(Integer.valueOf(this.f406207v), Integer.valueOf(o25Var.f406207v)) && oy0.f.a(this.f406208w, o25Var.f406208w) && oy0.f.a(this.f406209x, o25Var.f406209x) && oy0.f.a(Integer.valueOf(this.f406210y), Integer.valueOf(o25Var.f406210y));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f406206u;
        LinkedList linkedList2 = this.f406195g;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.e(2, this.f406192d);
            aVar.h(3, this.f406193e);
            aVar.e(4, this.f406194f);
            aVar.g(5, 8, linkedList2);
            aVar.e(6, this.f406196h);
            aVar.e(7, this.f406197i);
            aVar.e(8, this.f406198m);
            aVar.h(9, this.f406199n);
            aVar.e(10, this.f406200o);
            com.tencent.mm.protobuf.g gVar = this.f406201p;
            if (gVar != null) {
                aVar.b(11, gVar);
            }
            aVar.e(12, this.f406202q);
            aVar.e(13, this.f406203r);
            String str = this.f406204s;
            if (str != null) {
                aVar.j(14, str);
            }
            aVar.e(15, this.f406205t);
            aVar.g(16, 8, linkedList);
            aVar.e(17, this.f406207v);
            String str2 = this.f406208w;
            if (str2 != null) {
                aVar.j(18, str2);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f406209x;
            if (gVar2 != null) {
                aVar.b(19, gVar2);
            }
            aVar.e(20, this.f406210y);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.e(2, this.f406192d) + gl5.a.h(3, this.f406193e) + gl5.a.e(4, this.f406194f) + gl5.a.g(5, 8, linkedList2) + gl5.a.e(6, this.f406196h) + gl5.a.e(7, this.f406197i) + gl5.a.e(8, this.f406198m) + gl5.a.h(9, this.f406199n) + gl5.a.e(10, this.f406200o);
            com.tencent.mm.protobuf.g gVar3 = this.f406201p;
            if (gVar3 != null) {
                i17 += gl5.a.b(11, gVar3);
            }
            int iE = i17 + gl5.a.e(12, this.f406202q) + gl5.a.e(13, this.f406203r);
            String str3 = this.f406204s;
            if (str3 != null) {
                iE += gl5.a.j(14, str3);
            }
            int iE2 = iE + gl5.a.e(15, this.f406205t) + gl5.a.g(16, 8, linkedList) + gl5.a.e(17, this.f406207v);
            String str4 = this.f406208w;
            if (str4 != null) {
                iE2 += gl5.a.j(18, str4);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f406209x;
            if (gVar4 != null) {
                iE2 += gl5.a.b(19, gVar4);
            }
            return iE2 + gl5.a.e(20, this.f406210y);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList2.clear();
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
        o25 o25Var = (o25) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    kd kdVar3 = new kd();
                    if (bArr2 != null && bArr2.length > 0) {
                        kdVar3.parseFrom(bArr2);
                    }
                    o25Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                o25Var.f406192d = aVar3.g(iIntValue);
                return 0;
            case 3:
                o25Var.f406193e = aVar3.i(iIntValue);
                return 0;
            case 4:
                o25Var.f406194f = aVar3.g(iIntValue);
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    g25 g25Var = new g25();
                    if (bArr3 != null && bArr3.length > 0) {
                        g25Var.parseFrom(bArr3);
                    }
                    o25Var.f406195g.add(g25Var);
                }
                return 0;
            case 6:
                o25Var.f406196h = aVar3.g(iIntValue);
                return 0;
            case 7:
                o25Var.f406197i = aVar3.g(iIntValue);
                return 0;
            case 8:
                o25Var.f406198m = aVar3.g(iIntValue);
                return 0;
            case 9:
                o25Var.f406199n = aVar3.i(iIntValue);
                return 0;
            case 10:
                o25Var.f406200o = aVar3.g(iIntValue);
                return 0;
            case 11:
                o25Var.f406201p = aVar3.d(iIntValue);
                return 0;
            case 12:
                o25Var.f406202q = aVar3.g(iIntValue);
                return 0;
            case 13:
                o25Var.f406203r = aVar3.g(iIntValue);
                return 0;
            case 14:
                o25Var.f406204s = aVar3.k(iIntValue);
                return 0;
            case 15:
                o25Var.f406205t = aVar3.g(iIntValue);
                return 0;
            case 16:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    g25 g25Var2 = new g25();
                    if (bArr4 != null && bArr4.length > 0) {
                        g25Var2.parseFrom(bArr4);
                    }
                    o25Var.f406206u.add(g25Var2);
                }
                return 0;
            case 17:
                o25Var.f406207v = aVar3.g(iIntValue);
                return 0;
            case 18:
                o25Var.f406208w = aVar3.k(iIntValue);
                return 0;
            case 19:
                o25Var.f406209x = aVar3.d(iIntValue);
                return 0;
            case 20:
                o25Var.f406210y = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
