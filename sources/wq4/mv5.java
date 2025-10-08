package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class mv5 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f405204d;

    /* renamed from: e, reason: collision with root package name */
    public String f405205e;

    /* renamed from: f, reason: collision with root package name */
    public int f405206f;

    /* renamed from: g, reason: collision with root package name */
    public int f405207g;

    /* renamed from: h, reason: collision with root package name */
    public String f405208h;

    /* renamed from: i, reason: collision with root package name */
    public int f405209i;

    /* renamed from: m, reason: collision with root package name */
    public int f405210m;

    /* renamed from: n, reason: collision with root package name */
    public int f405211n;

    /* renamed from: o, reason: collision with root package name */
    public String f405212o;

    /* renamed from: p, reason: collision with root package name */
    public int f405213p;

    /* renamed from: q, reason: collision with root package name */
    public long f405214q;

    /* renamed from: r, reason: collision with root package name */
    public long f405215r;

    /* renamed from: s, reason: collision with root package name */
    public int f405216s;

    /* renamed from: t, reason: collision with root package name */
    public int f405217t;

    /* renamed from: v, reason: collision with root package name */
    public int f405219v;

    /* renamed from: w, reason: collision with root package name */
    public nh5 f405220w;

    /* renamed from: x, reason: collision with root package name */
    public nh5 f405221x;

    /* renamed from: y, reason: collision with root package name */
    public int f405222y;

    /* renamed from: z, reason: collision with root package name */
    public int f405223z;

    /* renamed from: u, reason: collision with root package name */
    public LinkedList f405218u = new LinkedList();
    public LinkedList A = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof mv5)) {
            return false;
        }
        mv5 mv5Var = (mv5) fVar;
        return oy0.f.a(this.f405204d, mv5Var.f405204d) && oy0.f.a(this.f405205e, mv5Var.f405205e) && oy0.f.a(Integer.valueOf(this.f405206f), Integer.valueOf(mv5Var.f405206f)) && oy0.f.a(Integer.valueOf(this.f405207g), Integer.valueOf(mv5Var.f405207g)) && oy0.f.a(this.f405208h, mv5Var.f405208h) && oy0.f.a(Integer.valueOf(this.f405209i), Integer.valueOf(mv5Var.f405209i)) && oy0.f.a(Integer.valueOf(this.f405210m), Integer.valueOf(mv5Var.f405210m)) && oy0.f.a(Integer.valueOf(this.f405211n), Integer.valueOf(mv5Var.f405211n)) && oy0.f.a(this.f405212o, mv5Var.f405212o) && oy0.f.a(Integer.valueOf(this.f405213p), Integer.valueOf(mv5Var.f405213p)) && oy0.f.a(Long.valueOf(this.f405214q), Long.valueOf(mv5Var.f405214q)) && oy0.f.a(Long.valueOf(this.f405215r), Long.valueOf(mv5Var.f405215r)) && oy0.f.a(Integer.valueOf(this.f405216s), Integer.valueOf(mv5Var.f405216s)) && oy0.f.a(Integer.valueOf(this.f405217t), Integer.valueOf(mv5Var.f405217t)) && oy0.f.a(this.f405218u, mv5Var.f405218u) && oy0.f.a(Integer.valueOf(this.f405219v), Integer.valueOf(mv5Var.f405219v)) && oy0.f.a(this.f405220w, mv5Var.f405220w) && oy0.f.a(this.f405221x, mv5Var.f405221x) && oy0.f.a(Integer.valueOf(this.f405222y), Integer.valueOf(mv5Var.f405222y)) && oy0.f.a(Integer.valueOf(this.f405223z), Integer.valueOf(mv5Var.f405223z)) && oy0.f.a(this.A, mv5Var.A);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f405204d;
            if (str != null) {
                aVar.j(1, str);
            }
            String str2 = this.f405205e;
            if (str2 != null) {
                aVar.j(2, str2);
            }
            aVar.e(3, this.f405206f);
            aVar.e(4, this.f405207g);
            String str3 = this.f405208h;
            if (str3 != null) {
                aVar.j(5, str3);
            }
            aVar.e(6, this.f405209i);
            aVar.e(7, this.f405210m);
            aVar.e(8, this.f405211n);
            String str4 = this.f405212o;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            aVar.e(10, this.f405213p);
            aVar.h(11, this.f405214q);
            aVar.h(12, this.f405215r);
            aVar.e(13, this.f405216s);
            aVar.e(14, this.f405217t);
            aVar.g(15, 8, this.f405218u);
            aVar.e(16, this.f405219v);
            nh5 nh5Var = this.f405220w;
            if (nh5Var != null) {
                aVar.i(17, nh5Var.computeSize());
                this.f405220w.writeFields(aVar);
            }
            nh5 nh5Var2 = this.f405221x;
            if (nh5Var2 != null) {
                aVar.i(18, nh5Var2.computeSize());
                this.f405221x.writeFields(aVar);
            }
            aVar.e(19, this.f405222y);
            aVar.e(20, this.f405223z);
            aVar.g(21, 8, this.A);
            return 0;
        }
        if (i16 == 1) {
            String str5 = this.f405204d;
            int iJ = str5 != null ? gl5.a.j(1, str5) + 0 : 0;
            String str6 = this.f405205e;
            if (str6 != null) {
                iJ += gl5.a.j(2, str6);
            }
            int iE = iJ + gl5.a.e(3, this.f405206f) + gl5.a.e(4, this.f405207g);
            String str7 = this.f405208h;
            if (str7 != null) {
                iE += gl5.a.j(5, str7);
            }
            int iE2 = iE + gl5.a.e(6, this.f405209i) + gl5.a.e(7, this.f405210m) + gl5.a.e(8, this.f405211n);
            String str8 = this.f405212o;
            if (str8 != null) {
                iE2 += gl5.a.j(9, str8);
            }
            int iE3 = iE2 + gl5.a.e(10, this.f405213p) + gl5.a.h(11, this.f405214q) + gl5.a.h(12, this.f405215r) + gl5.a.e(13, this.f405216s) + gl5.a.e(14, this.f405217t) + gl5.a.g(15, 8, this.f405218u) + gl5.a.e(16, this.f405219v);
            nh5 nh5Var3 = this.f405220w;
            if (nh5Var3 != null) {
                iE3 += gl5.a.i(17, nh5Var3.computeSize());
            }
            nh5 nh5Var4 = this.f405221x;
            if (nh5Var4 != null) {
                iE3 += gl5.a.i(18, nh5Var4.computeSize());
            }
            return iE3 + gl5.a.e(19, this.f405222y) + gl5.a.e(20, this.f405223z) + gl5.a.g(21, 8, this.A);
        }
        if (i16 == 2) {
            byte[] bArr = (byte[]) objArr[0];
            this.f405218u.clear();
            this.A.clear();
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
        mv5 mv5Var = (mv5) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                mv5Var.f405204d = aVar3.k(iIntValue);
                return 0;
            case 2:
                mv5Var.f405205e = aVar3.k(iIntValue);
                return 0;
            case 3:
                mv5Var.f405206f = aVar3.g(iIntValue);
                return 0;
            case 4:
                mv5Var.f405207g = aVar3.g(iIntValue);
                return 0;
            case 5:
                mv5Var.f405208h = aVar3.k(iIntValue);
                return 0;
            case 6:
                mv5Var.f405209i = aVar3.g(iIntValue);
                return 0;
            case 7:
                mv5Var.f405210m = aVar3.g(iIntValue);
                return 0;
            case 8:
                mv5Var.f405211n = aVar3.g(iIntValue);
                return 0;
            case 9:
                mv5Var.f405212o = aVar3.k(iIntValue);
                return 0;
            case 10:
                mv5Var.f405213p = aVar3.g(iIntValue);
                return 0;
            case 11:
                mv5Var.f405214q = aVar3.i(iIntValue);
                return 0;
            case 12:
                mv5Var.f405215r = aVar3.i(iIntValue);
                return 0;
            case 13:
                mv5Var.f405216s = aVar3.g(iIntValue);
                return 0;
            case 14:
                mv5Var.f405217t = aVar3.g(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i17);
                    tv5 tv5Var = new tv5();
                    if (bArr2 != null && bArr2.length > 0) {
                        tv5Var.parseFrom(bArr2);
                    }
                    mv5Var.f405218u.add(tv5Var);
                }
                return 0;
            case 16:
                mv5Var.f405219v = aVar3.g(iIntValue);
                return 0;
            case 17:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i18);
                    nh5 nh5Var5 = new nh5();
                    if (bArr3 != null && bArr3.length > 0) {
                        nh5Var5.b(bArr3);
                    }
                    mv5Var.f405220w = nh5Var5;
                }
                return 0;
            case 18:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i19);
                    nh5 nh5Var6 = new nh5();
                    if (bArr4 != null && bArr4.length > 0) {
                        nh5Var6.b(bArr4);
                    }
                    mv5Var.f405221x = nh5Var6;
                }
                return 0;
            case 19:
                mv5Var.f405222y = aVar3.g(iIntValue);
                return 0;
            case 20:
                mv5Var.f405223z = aVar3.g(iIntValue);
                return 0;
            case 21:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i26);
                    lv5 lv5Var = new lv5();
                    if (bArr5 != null && bArr5.length > 0) {
                        lv5Var.parseFrom(bArr5);
                    }
                    mv5Var.A.add(lv5Var);
                }
                return 0;
            default:
                return -1;
        }
    }
}
