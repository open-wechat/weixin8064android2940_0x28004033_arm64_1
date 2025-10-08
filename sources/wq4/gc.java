package wq4;

import java.util.LinkedList;

/* loaded from: classes7.dex */
public class gc extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public int f399767d;

    /* renamed from: e, reason: collision with root package name */
    public String f399768e;

    /* renamed from: f, reason: collision with root package name */
    public oh5 f399769f;

    /* renamed from: g, reason: collision with root package name */
    public oh5 f399770g;

    /* renamed from: h, reason: collision with root package name */
    public oh5 f399771h;

    /* renamed from: i, reason: collision with root package name */
    public int f399772i;

    /* renamed from: m, reason: collision with root package name */
    public int f399773m;

    /* renamed from: n, reason: collision with root package name */
    public String f399774n;

    /* renamed from: o, reason: collision with root package name */
    public int f399775o;

    /* renamed from: p, reason: collision with root package name */
    public int f399776p;

    /* renamed from: q, reason: collision with root package name */
    public final LinkedList f399777q = new LinkedList();

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f399778r = new LinkedList();

    /* renamed from: s, reason: collision with root package name */
    public nh5 f399779s;

    /* renamed from: t, reason: collision with root package name */
    public int f399780t;

    /* renamed from: u, reason: collision with root package name */
    public int f399781u;

    /* renamed from: v, reason: collision with root package name */
    public long f399782v;

    /* renamed from: w, reason: collision with root package name */
    public int f399783w;

    /* renamed from: x, reason: collision with root package name */
    public long f399784x;

    /* renamed from: y, reason: collision with root package name */
    public int f399785y;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gc)) {
            return false;
        }
        gc gcVar = (gc) fVar;
        return oy0.f.a(Integer.valueOf(this.f399767d), Integer.valueOf(gcVar.f399767d)) && oy0.f.a(this.f399768e, gcVar.f399768e) && oy0.f.a(this.f399769f, gcVar.f399769f) && oy0.f.a(this.f399770g, gcVar.f399770g) && oy0.f.a(this.f399771h, gcVar.f399771h) && oy0.f.a(Integer.valueOf(this.f399772i), Integer.valueOf(gcVar.f399772i)) && oy0.f.a(Integer.valueOf(this.f399773m), Integer.valueOf(gcVar.f399773m)) && oy0.f.a(this.f399774n, gcVar.f399774n) && oy0.f.a(Integer.valueOf(this.f399775o), Integer.valueOf(gcVar.f399775o)) && oy0.f.a(Integer.valueOf(this.f399776p), Integer.valueOf(gcVar.f399776p)) && oy0.f.a(this.f399777q, gcVar.f399777q) && oy0.f.a(this.f399778r, gcVar.f399778r) && oy0.f.a(this.f399779s, gcVar.f399779s) && oy0.f.a(Integer.valueOf(this.f399780t), Integer.valueOf(gcVar.f399780t)) && oy0.f.a(Integer.valueOf(this.f399781u), Integer.valueOf(gcVar.f399781u)) && oy0.f.a(Long.valueOf(this.f399782v), Long.valueOf(gcVar.f399782v)) && oy0.f.a(Integer.valueOf(this.f399783w), Integer.valueOf(gcVar.f399783w)) && oy0.f.a(Long.valueOf(this.f399784x), Long.valueOf(gcVar.f399784x)) && oy0.f.a(Integer.valueOf(this.f399785y), Integer.valueOf(gcVar.f399785y));
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f399778r;
        LinkedList linkedList2 = this.f399777q;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f399767d);
            String str = this.f399768e;
            if (str != null) {
                aVar.j(2, str);
            }
            oh5 oh5Var = this.f399769f;
            if (oh5Var != null) {
                aVar.i(3, oh5Var.computeSize());
                this.f399769f.writeFields(aVar);
            }
            oh5 oh5Var2 = this.f399770g;
            if (oh5Var2 != null) {
                aVar.i(4, oh5Var2.computeSize());
                this.f399770g.writeFields(aVar);
            }
            oh5 oh5Var3 = this.f399771h;
            if (oh5Var3 != null) {
                aVar.i(5, oh5Var3.computeSize());
                this.f399771h.writeFields(aVar);
            }
            aVar.e(6, this.f399772i);
            aVar.e(7, this.f399773m);
            String str2 = this.f399774n;
            if (str2 != null) {
                aVar.j(8, str2);
            }
            aVar.e(9, this.f399775o);
            aVar.e(10, this.f399776p);
            aVar.g(11, 8, linkedList2);
            aVar.g(12, 8, linkedList);
            nh5 nh5Var = this.f399779s;
            if (nh5Var != null) {
                aVar.i(13, nh5Var.computeSize());
                this.f399779s.writeFields(aVar);
            }
            aVar.e(14, this.f399780t);
            aVar.e(15, this.f399781u);
            aVar.h(16, this.f399782v);
            aVar.e(17, this.f399783w);
            aVar.h(18, this.f399784x);
            aVar.e(19, this.f399785y);
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f399767d) + 0;
            String str3 = this.f399768e;
            if (str3 != null) {
                iE += gl5.a.j(2, str3);
            }
            oh5 oh5Var4 = this.f399769f;
            if (oh5Var4 != null) {
                iE += gl5.a.i(3, oh5Var4.computeSize());
            }
            oh5 oh5Var5 = this.f399770g;
            if (oh5Var5 != null) {
                iE += gl5.a.i(4, oh5Var5.computeSize());
            }
            oh5 oh5Var6 = this.f399771h;
            if (oh5Var6 != null) {
                iE += gl5.a.i(5, oh5Var6.computeSize());
            }
            int iE2 = iE + gl5.a.e(6, this.f399772i) + gl5.a.e(7, this.f399773m);
            String str4 = this.f399774n;
            if (str4 != null) {
                iE2 += gl5.a.j(8, str4);
            }
            int iE3 = iE2 + gl5.a.e(9, this.f399775o) + gl5.a.e(10, this.f399776p) + gl5.a.g(11, 8, linkedList2) + gl5.a.g(12, 8, linkedList);
            nh5 nh5Var2 = this.f399779s;
            if (nh5Var2 != null) {
                iE3 += gl5.a.i(13, nh5Var2.computeSize());
            }
            return iE3 + gl5.a.e(14, this.f399780t) + gl5.a.e(15, this.f399781u) + gl5.a.h(16, this.f399782v) + gl5.a.e(17, this.f399783w) + gl5.a.h(18, this.f399784x) + gl5.a.e(19, this.f399785y);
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
        gc gcVar = (gc) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                gcVar.f399767d = aVar3.g(iIntValue);
                return 0;
            case 2:
                gcVar.f399768e = aVar3.k(iIntValue);
                return 0;
            case 3:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    oh5 oh5Var7 = new oh5();
                    if (bArr2 != null && bArr2.length > 0) {
                        oh5Var7.b(bArr2);
                    }
                    gcVar.f399769f = oh5Var7;
                }
                return 0;
            case 4:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    oh5 oh5Var8 = new oh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        oh5Var8.b(bArr3);
                    }
                    gcVar.f399770g = oh5Var8;
                }
                return 0;
            case 5:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    oh5 oh5Var9 = new oh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        oh5Var9.b(bArr4);
                    }
                    gcVar.f399771h = oh5Var9;
                }
                return 0;
            case 6:
                gcVar.f399772i = aVar3.g(iIntValue);
                return 0;
            case 7:
                gcVar.f399773m = aVar3.g(iIntValue);
                return 0;
            case 8:
                gcVar.f399774n = aVar3.k(iIntValue);
                return 0;
            case 9:
                gcVar.f399775o = aVar3.g(iIntValue);
                return 0;
            case 10:
                gcVar.f399776p = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    oh5 oh5Var10 = new oh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        oh5Var10.b(bArr5);
                    }
                    gcVar.f399777q.add(oh5Var10);
                }
                return 0;
            case 12:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i27);
                    ph5 ph5Var = new ph5();
                    if (bArr6 != null && bArr6.length > 0) {
                        ph5Var.b(bArr6);
                    }
                    gcVar.f399778r.add(ph5Var);
                }
                return 0;
            case 13:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i28);
                    nh5 nh5Var3 = new nh5();
                    if (bArr7 != null && bArr7.length > 0) {
                        nh5Var3.b(bArr7);
                    }
                    gcVar.f399779s = nh5Var3;
                }
                return 0;
            case 14:
                gcVar.f399780t = aVar3.g(iIntValue);
                return 0;
            case 15:
                gcVar.f399781u = aVar3.g(iIntValue);
                return 0;
            case 16:
                gcVar.f399782v = aVar3.i(iIntValue);
                return 0;
            case 17:
                gcVar.f399783w = aVar3.g(iIntValue);
                return 0;
            case 18:
                gcVar.f399784x = aVar3.i(iIntValue);
                return 0;
            case 19:
                gcVar.f399785y = aVar3.g(iIntValue);
                return 0;
            default:
                return -1;
        }
    }
}
