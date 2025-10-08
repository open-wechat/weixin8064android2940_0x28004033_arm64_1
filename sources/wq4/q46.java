package wq4;

import java.util.LinkedList;

/* loaded from: classes13.dex */
public class q46 extends yf5 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f408018d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public t46 f408019e;

    /* renamed from: f, reason: collision with root package name */
    public String f408020f;

    /* renamed from: g, reason: collision with root package name */
    public String f408021g;

    /* renamed from: h, reason: collision with root package name */
    public int f408022h;

    /* renamed from: i, reason: collision with root package name */
    public int f408023i;

    /* renamed from: m, reason: collision with root package name */
    public int f408024m;

    /* renamed from: n, reason: collision with root package name */
    public int f408025n;

    /* renamed from: o, reason: collision with root package name */
    public int f408026o;

    /* renamed from: p, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f408027p;

    /* renamed from: q, reason: collision with root package name */
    public int f408028q;

    /* renamed from: r, reason: collision with root package name */
    public String f408029r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f408030s;

    /* renamed from: t, reason: collision with root package name */
    public String f408031t;

    /* renamed from: u, reason: collision with root package name */
    public String f408032u;

    /* renamed from: v, reason: collision with root package name */
    public int f408033v;

    /* renamed from: w, reason: collision with root package name */
    public r46 f408034w;

    /* renamed from: x, reason: collision with root package name */
    public int f408035x;

    /* renamed from: y, reason: collision with root package name */
    public String f408036y;

    /* renamed from: z, reason: collision with root package name */
    public int f408037z;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof q46)) {
            return false;
        }
        q46 q46Var = (q46) fVar;
        return oy0.f.a(this.BaseResponse, q46Var.BaseResponse) && oy0.f.a(this.f408018d, q46Var.f408018d) && oy0.f.a(this.f408019e, q46Var.f408019e) && oy0.f.a(this.f408020f, q46Var.f408020f) && oy0.f.a(this.f408021g, q46Var.f408021g) && oy0.f.a(Integer.valueOf(this.f408022h), Integer.valueOf(q46Var.f408022h)) && oy0.f.a(Integer.valueOf(this.f408023i), Integer.valueOf(q46Var.f408023i)) && oy0.f.a(Integer.valueOf(this.f408024m), Integer.valueOf(q46Var.f408024m)) && oy0.f.a(Integer.valueOf(this.f408025n), Integer.valueOf(q46Var.f408025n)) && oy0.f.a(Integer.valueOf(this.f408026o), Integer.valueOf(q46Var.f408026o)) && oy0.f.a(this.f408027p, q46Var.f408027p) && oy0.f.a(Integer.valueOf(this.f408028q), Integer.valueOf(q46Var.f408028q)) && oy0.f.a(this.f408029r, q46Var.f408029r) && oy0.f.a(Boolean.valueOf(this.f408030s), Boolean.valueOf(q46Var.f408030s)) && oy0.f.a(this.f408031t, q46Var.f408031t) && oy0.f.a(this.f408032u, q46Var.f408032u) && oy0.f.a(Integer.valueOf(this.f408033v), Integer.valueOf(q46Var.f408033v)) && oy0.f.a(this.f408034w, q46Var.f408034w) && oy0.f.a(Integer.valueOf(this.f408035x), Integer.valueOf(q46Var.f408035x)) && oy0.f.a(this.f408036y, q46Var.f408036y) && oy0.f.a(Integer.valueOf(this.f408037z), Integer.valueOf(q46Var.f408037z));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f408018d;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            aVar.g(2, 8, linkedList);
            t46 t46Var = this.f408019e;
            if (t46Var != null) {
                aVar.i(3, t46Var.computeSize());
                this.f408019e.writeFields(aVar);
            }
            String str = this.f408020f;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f408021g;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            aVar.e(6, this.f408022h);
            aVar.e(9, this.f408023i);
            aVar.e(10, this.f408024m);
            aVar.e(11, this.f408025n);
            aVar.e(15, this.f408026o);
            com.tencent.mm.protobuf.g gVar = this.f408027p;
            if (gVar != null) {
                aVar.b(16, gVar);
            }
            aVar.e(17, this.f408028q);
            String str3 = this.f408029r;
            if (str3 != null) {
                aVar.j(18, str3);
            }
            aVar.a(19, this.f408030s);
            String str4 = this.f408031t;
            if (str4 != null) {
                aVar.j(20, str4);
            }
            String str5 = this.f408032u;
            if (str5 != null) {
                aVar.j(21, str5);
            }
            aVar.e(22, this.f408033v);
            r46 r46Var = this.f408034w;
            if (r46Var != null) {
                aVar.i(23, r46Var.computeSize());
                this.f408034w.writeFields(aVar);
            }
            aVar.e(24, this.f408035x);
            String str6 = this.f408036y;
            if (str6 != null) {
                aVar.j(25, str6);
            }
            aVar.e(27, this.f408037z);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = (kdVar2 != null ? gl5.a.i(1, kdVar2.computeSize()) + 0 : 0) + gl5.a.g(2, 8, linkedList);
            t46 t46Var2 = this.f408019e;
            if (t46Var2 != null) {
                i17 += gl5.a.i(3, t46Var2.computeSize());
            }
            String str7 = this.f408020f;
            if (str7 != null) {
                i17 += gl5.a.j(4, str7);
            }
            String str8 = this.f408021g;
            if (str8 != null) {
                i17 += gl5.a.j(5, str8);
            }
            int iE = i17 + gl5.a.e(6, this.f408022h) + gl5.a.e(9, this.f408023i) + gl5.a.e(10, this.f408024m) + gl5.a.e(11, this.f408025n) + gl5.a.e(15, this.f408026o);
            com.tencent.mm.protobuf.g gVar2 = this.f408027p;
            if (gVar2 != null) {
                iE += gl5.a.b(16, gVar2);
            }
            int iE2 = iE + gl5.a.e(17, this.f408028q);
            String str9 = this.f408029r;
            if (str9 != null) {
                iE2 += gl5.a.j(18, str9);
            }
            int iA = iE2 + gl5.a.a(19, this.f408030s);
            String str10 = this.f408031t;
            if (str10 != null) {
                iA += gl5.a.j(20, str10);
            }
            String str11 = this.f408032u;
            if (str11 != null) {
                iA += gl5.a.j(21, str11);
            }
            int iE3 = iA + gl5.a.e(22, this.f408033v);
            r46 r46Var2 = this.f408034w;
            if (r46Var2 != null) {
                iE3 += gl5.a.i(23, r46Var2.computeSize());
            }
            int iE4 = iE3 + gl5.a.e(24, this.f408035x);
            String str12 = this.f408036y;
            if (str12 != null) {
                iE4 += gl5.a.j(25, str12);
            }
            return iE4 + gl5.a.e(27, this.f408037z);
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
        q46 q46Var = (q46) objArr[1];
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
                    q46Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    o46 o46Var = new o46();
                    if (bArr3 != null && bArr3.length > 0) {
                        o46Var.parseFrom(bArr3);
                    }
                    q46Var.f408018d.add(o46Var);
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    t46 t46Var3 = new t46();
                    if (bArr4 != null && bArr4.length > 0) {
                        t46Var3.parseFrom(bArr4);
                    }
                    q46Var.f408019e = t46Var3;
                }
                return 0;
            case 4:
                q46Var.f408020f = aVar3.k(iIntValue);
                return 0;
            case 5:
                q46Var.f408021g = aVar3.k(iIntValue);
                return 0;
            case 6:
                q46Var.f408022h = aVar3.g(iIntValue);
                return 0;
            case 7:
            case 8:
            case 12:
            case 13:
            case 14:
            case 26:
            default:
                return -1;
            case 9:
                q46Var.f408023i = aVar3.g(iIntValue);
                return 0;
            case 10:
                q46Var.f408024m = aVar3.g(iIntValue);
                return 0;
            case 11:
                q46Var.f408025n = aVar3.g(iIntValue);
                return 0;
            case 15:
                q46Var.f408026o = aVar3.g(iIntValue);
                return 0;
            case 16:
                q46Var.f408027p = aVar3.d(iIntValue);
                return 0;
            case 17:
                q46Var.f408028q = aVar3.g(iIntValue);
                return 0;
            case 18:
                q46Var.f408029r = aVar3.k(iIntValue);
                return 0;
            case 19:
                q46Var.f408030s = aVar3.c(iIntValue);
                return 0;
            case 20:
                q46Var.f408031t = aVar3.k(iIntValue);
                return 0;
            case 21:
                q46Var.f408032u = aVar3.k(iIntValue);
                return 0;
            case 22:
                q46Var.f408033v = aVar3.g(iIntValue);
                return 0;
            case 23:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    r46 r46Var3 = new r46();
                    if (bArr5 != null && bArr5.length > 0) {
                        r46Var3.parseFrom(bArr5);
                    }
                    q46Var.f408034w = r46Var3;
                }
                return 0;
            case 24:
                q46Var.f408035x = aVar3.g(iIntValue);
                return 0;
            case 25:
                q46Var.f408036y = aVar3.k(iIntValue);
                return 0;
            case 27:
                q46Var.f408037z = aVar3.g(iIntValue);
                return 0;
        }
    }
}
