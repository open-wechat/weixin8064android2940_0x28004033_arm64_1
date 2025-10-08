package wq4;

import com.tencent.mm.protocal.protobuf.SnsObject;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class xx5 extends yf5 {
    public long A;
    public int B;
    public nh5 C;

    /* renamed from: d */
    public String f414708d;

    /* renamed from: e */
    public int f414709e;

    /* renamed from: g */
    public int f414711g;

    /* renamed from: h */
    public int f414712h;

    /* renamed from: i */
    public int f414713i;

    /* renamed from: m */
    public kx5 f414714m;

    /* renamed from: n */
    public int f414715n;

    /* renamed from: p */
    public nh5 f414717p;

    /* renamed from: q */
    public int f414718q;

    /* renamed from: s */
    public int f414720s;

    /* renamed from: u */
    public int f414722u;

    /* renamed from: x */
    public nh5 f414725x;

    /* renamed from: y */
    public int f414726y;

    /* renamed from: f */
    public final LinkedList f414710f = new LinkedList();

    /* renamed from: o */
    public final LinkedList f414716o = new LinkedList();

    /* renamed from: r */
    public final LinkedList f414719r = new LinkedList();

    /* renamed from: t */
    public final LinkedList f414721t = new LinkedList();

    /* renamed from: v */
    public LinkedList f414723v = new LinkedList();

    /* renamed from: w */
    public LinkedList f414724w = new LinkedList();

    /* renamed from: z */
    public final LinkedList f414727z = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof xx5)) {
            return false;
        }
        xx5 xx5Var = (xx5) fVar;
        return oy0.f.a(this.BaseResponse, xx5Var.BaseResponse) && oy0.f.a(this.f414708d, xx5Var.f414708d) && oy0.f.a(Integer.valueOf(this.f414709e), Integer.valueOf(xx5Var.f414709e)) && oy0.f.a(this.f414710f, xx5Var.f414710f) && oy0.f.a(Integer.valueOf(this.f414711g), Integer.valueOf(xx5Var.f414711g)) && oy0.f.a(Integer.valueOf(this.f414712h), Integer.valueOf(xx5Var.f414712h)) && oy0.f.a(Integer.valueOf(this.f414713i), Integer.valueOf(xx5Var.f414713i)) && oy0.f.a(this.f414714m, xx5Var.f414714m) && oy0.f.a(Integer.valueOf(this.f414715n), Integer.valueOf(xx5Var.f414715n)) && oy0.f.a(this.f414716o, xx5Var.f414716o) && oy0.f.a(this.f414717p, xx5Var.f414717p) && oy0.f.a(Integer.valueOf(this.f414718q), Integer.valueOf(xx5Var.f414718q)) && oy0.f.a(this.f414719r, xx5Var.f414719r) && oy0.f.a(Integer.valueOf(this.f414720s), Integer.valueOf(xx5Var.f414720s)) && oy0.f.a(this.f414721t, xx5Var.f414721t) && oy0.f.a(Integer.valueOf(this.f414722u), Integer.valueOf(xx5Var.f414722u)) && oy0.f.a(this.f414723v, xx5Var.f414723v) && oy0.f.a(this.f414724w, xx5Var.f414724w) && oy0.f.a(this.f414725x, xx5Var.f414725x) && oy0.f.a(Integer.valueOf(this.f414726y), Integer.valueOf(xx5Var.f414726y)) && oy0.f.a(this.f414727z, xx5Var.f414727z) && oy0.f.a(Long.valueOf(this.A), Long.valueOf(xx5Var.A)) && oy0.f.a(Integer.valueOf(this.B), Integer.valueOf(xx5Var.B)) && oy0.f.a(this.C, xx5Var.C);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f414727z;
        LinkedList linkedList2 = this.f414721t;
        LinkedList linkedList3 = this.f414719r;
        LinkedList linkedList4 = this.f414716o;
        LinkedList linkedList5 = this.f414710f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            kd kdVar = this.BaseResponse;
            if (kdVar != null) {
                aVar.i(1, kdVar.computeSize());
                this.BaseResponse.writeFields(aVar);
            }
            String str = this.f414708d;
            if (str != null) {
                aVar.j(2, str);
            }
            aVar.e(3, this.f414709e);
            aVar.g(4, 8, linkedList5);
            aVar.e(5, this.f414711g);
            aVar.e(6, this.f414712h);
            aVar.e(7, this.f414713i);
            kx5 kx5Var = this.f414714m;
            if (kx5Var != null) {
                aVar.i(8, kx5Var.computeSize());
                this.f414714m.writeFields(aVar);
            }
            aVar.e(9, this.f414715n);
            aVar.g(10, 8, linkedList4);
            nh5 nh5Var = this.f414717p;
            if (nh5Var != null) {
                aVar.i(11, nh5Var.computeSize());
                this.f414717p.writeFields(aVar);
            }
            aVar.e(12, this.f414718q);
            aVar.g(13, 8, linkedList3);
            aVar.e(14, this.f414720s);
            aVar.g(15, 8, linkedList2);
            aVar.e(16, this.f414722u);
            aVar.k(17, 3, this.f414723v);
            aVar.k(18, 2, this.f414724w);
            nh5 nh5Var2 = this.f414725x;
            if (nh5Var2 != null) {
                aVar.i(19, nh5Var2.computeSize());
                this.f414725x.writeFields(aVar);
            }
            aVar.e(20, this.f414726y);
            aVar.g(21, 8, linkedList);
            aVar.h(22, this.A);
            aVar.e(24, this.B);
            nh5 nh5Var3 = this.C;
            if (nh5Var3 == null) {
                return 0;
            }
            aVar.i(25, nh5Var3.computeSize());
            this.C.writeFields(aVar);
            return 0;
        }
        if (i16 == 1) {
            kd kdVar2 = this.BaseResponse;
            int i17 = kdVar2 != null ? 0 + gl5.a.i(1, kdVar2.computeSize()) : 0;
            String str2 = this.f414708d;
            if (str2 != null) {
                i17 += gl5.a.j(2, str2);
            }
            int iE = i17 + gl5.a.e(3, this.f414709e) + gl5.a.g(4, 8, linkedList5) + gl5.a.e(5, this.f414711g) + gl5.a.e(6, this.f414712h) + gl5.a.e(7, this.f414713i);
            kx5 kx5Var2 = this.f414714m;
            if (kx5Var2 != null) {
                iE += gl5.a.i(8, kx5Var2.computeSize());
            }
            int iE2 = iE + gl5.a.e(9, this.f414715n) + gl5.a.g(10, 8, linkedList4);
            nh5 nh5Var4 = this.f414717p;
            if (nh5Var4 != null) {
                iE2 += gl5.a.i(11, nh5Var4.computeSize());
            }
            int iE3 = iE2 + gl5.a.e(12, this.f414718q) + gl5.a.g(13, 8, linkedList3) + gl5.a.e(14, this.f414720s) + gl5.a.g(15, 8, linkedList2) + gl5.a.e(16, this.f414722u) + gl5.a.k(17, 3, this.f414723v) + gl5.a.k(18, 2, this.f414724w);
            nh5 nh5Var5 = this.f414725x;
            if (nh5Var5 != null) {
                iE3 += gl5.a.i(19, nh5Var5.computeSize());
            }
            int iE4 = iE3 + gl5.a.e(20, this.f414726y) + gl5.a.g(21, 8, linkedList) + gl5.a.h(22, this.A) + gl5.a.e(24, this.B);
            nh5 nh5Var6 = this.C;
            return nh5Var6 != null ? iE4 + gl5.a.i(25, nh5Var6.computeSize()) : iE4;
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            linkedList5.clear();
            linkedList4.clear();
            linkedList3.clear();
            linkedList2.clear();
            this.f414723v.clear();
            this.f414724w.clear();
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
        xx5 xx5Var = (xx5) objArr[1];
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
                    xx5Var.BaseResponse = kdVar3;
                }
                return 0;
            case 2:
                xx5Var.f414708d = aVar3.k(iIntValue);
                return 0;
            case 3:
                xx5Var.f414709e = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    SnsObject snsObject = new SnsObject();
                    if (bArr3 != null && bArr3.length > 0) {
                        snsObject.parseFrom(bArr3);
                    }
                    xx5Var.f414710f.add(snsObject);
                }
                return 0;
            case 5:
                xx5Var.f414711g = aVar3.g(iIntValue);
                return 0;
            case 6:
                xx5Var.f414712h = aVar3.g(iIntValue);
                return 0;
            case 7:
                xx5Var.f414713i = aVar3.g(iIntValue);
                return 0;
            case 8:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    kx5 kx5Var3 = new kx5();
                    if (bArr4 != null && bArr4.length > 0) {
                        kx5Var3.parseFrom(bArr4);
                    }
                    xx5Var.f414714m = kx5Var3;
                }
                return 0;
            case 9:
                xx5Var.f414715n = aVar3.g(iIntValue);
                return 0;
            case 10:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    x4 x4Var = new x4();
                    if (bArr5 != null && bArr5.length > 0) {
                        x4Var.parseFrom(bArr5);
                    }
                    xx5Var.f414716o.add(x4Var);
                }
                return 0;
            case 11:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    nh5 nh5Var7 = new nh5();
                    if (bArr6 != null && bArr6.length > 0) {
                        nh5Var7.b(bArr6);
                    }
                    xx5Var.f414717p = nh5Var7;
                }
                return 0;
            case 12:
                xx5Var.f414718q = aVar3.g(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    b85 b85Var = new b85();
                    if (bArr7 != null && bArr7.length > 0) {
                        b85Var.parseFrom(bArr7);
                    }
                    xx5Var.f414719r.add(b85Var);
                }
                return 0;
            case 14:
                xx5Var.f414720s = aVar3.g(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    b80 b80Var = new b80();
                    if (bArr8 != null && bArr8.length > 0) {
                        b80Var.parseFrom(bArr8);
                    }
                    xx5Var.f414721t.add(b80Var);
                }
                return 0;
            case 16:
                xx5Var.f414722u = aVar3.g(iIntValue);
                return 0;
            case 17:
                byte[] bArr9 = aVar3.d(iIntValue).f181696a;
                jl5.a aVar4 = new jl5.a(bArr9, 0, bArr9.length);
                LinkedList linkedList6 = new LinkedList();
                while (aVar4.f280927c < aVar4.f280926b) {
                    linkedList6.add(Long.valueOf(aVar4.g()));
                }
                xx5Var.f414723v = linkedList6;
                return 0;
            case 18:
                byte[] bArr10 = aVar3.d(iIntValue).f181696a;
                jl5.a aVar5 = new jl5.a(bArr10, 0, bArr10.length);
                LinkedList linkedList7 = new LinkedList();
                while (aVar5.f280927c < aVar5.f280926b) {
                    linkedList7.add(Integer.valueOf(aVar5.f()));
                }
                xx5Var.f414724w = linkedList7;
                return 0;
            case 19:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr11 = (byte[]) linkedListJ8.get(i37);
                    nh5 nh5Var8 = new nh5();
                    if (bArr11 != null && bArr11.length > 0) {
                        nh5Var8.b(bArr11);
                    }
                    xx5Var.f414725x = nh5Var8;
                }
                return 0;
            case 20:
                xx5Var.f414726y = aVar3.g(iIntValue);
                return 0;
            case 21:
                LinkedList linkedListJ9 = aVar3.j(iIntValue);
                int size9 = linkedListJ9.size();
                for (int i38 = 0; i38 < size9; i38++) {
                    byte[] bArr12 = (byte[]) linkedListJ9.get(i38);
                    y4 y4Var = new y4();
                    if (bArr12 != null && bArr12.length > 0) {
                        y4Var.parseFrom(bArr12);
                    }
                    xx5Var.f414727z.add(y4Var);
                }
                return 0;
            case 22:
                xx5Var.A = aVar3.i(iIntValue);
                return 0;
            case 23:
            default:
                return -1;
            case 24:
                xx5Var.B = aVar3.g(iIntValue);
                return 0;
            case 25:
                LinkedList linkedListJ10 = aVar3.j(iIntValue);
                int size10 = linkedListJ10.size();
                for (int i39 = 0; i39 < size10; i39++) {
                    byte[] bArr13 = (byte[]) linkedListJ10.get(i39);
                    nh5 nh5Var9 = new nh5();
                    if (bArr13 != null && bArr13.length > 0) {
                        nh5Var9.b(bArr13);
                    }
                    xx5Var.C = nh5Var9;
                }
                return 0;
        }
    }
}
