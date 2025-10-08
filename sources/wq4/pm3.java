package wq4;

import java.util.LinkedList;

/* loaded from: classes14.dex */
public class pm3 extends com.tencent.mm.protobuf.f {

    /* renamed from: e */
    public q96 f407482e;

    /* renamed from: f */
    public q96 f407483f;

    /* renamed from: h */
    public String f407485h;

    /* renamed from: i */
    public int f407486i;

    /* renamed from: m */
    public String f407487m;

    /* renamed from: n */
    public String f407488n;

    /* renamed from: o */
    public String f407489o;

    /* renamed from: q */
    public boolean f407491q;

    /* renamed from: s */
    public tm3 f407493s;

    /* renamed from: u */
    public pm6 f407495u;

    /* renamed from: v */
    public int f407496v;

    /* renamed from: w */
    public t73 f407497w;

    /* renamed from: d */
    public int f407481d = -1;

    /* renamed from: g */
    public boolean f407484g = false;

    /* renamed from: p */
    public boolean f407490p = false;

    /* renamed from: r */
    public boolean f407492r = false;

    /* renamed from: t */
    public long f407494t = 0;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof pm3)) {
            return false;
        }
        pm3 pm3Var = (pm3) fVar;
        return oy0.f.a(Integer.valueOf(this.f407481d), Integer.valueOf(pm3Var.f407481d)) && oy0.f.a(this.f407482e, pm3Var.f407482e) && oy0.f.a(this.f407483f, pm3Var.f407483f) && oy0.f.a(Boolean.valueOf(this.f407484g), Boolean.valueOf(pm3Var.f407484g)) && oy0.f.a(this.f407485h, pm3Var.f407485h) && oy0.f.a(Integer.valueOf(this.f407486i), Integer.valueOf(pm3Var.f407486i)) && oy0.f.a(this.f407487m, pm3Var.f407487m) && oy0.f.a(this.f407488n, pm3Var.f407488n) && oy0.f.a(this.f407489o, pm3Var.f407489o) && oy0.f.a(Boolean.valueOf(this.f407490p), Boolean.valueOf(pm3Var.f407490p)) && oy0.f.a(Boolean.valueOf(this.f407491q), Boolean.valueOf(pm3Var.f407491q)) && oy0.f.a(Boolean.valueOf(this.f407492r), Boolean.valueOf(pm3Var.f407492r)) && oy0.f.a(this.f407493s, pm3Var.f407493s) && oy0.f.a(Long.valueOf(this.f407494t), Long.valueOf(pm3Var.f407494t)) && oy0.f.a(this.f407495u, pm3Var.f407495u) && oy0.f.a(Integer.valueOf(this.f407496v), Integer.valueOf(pm3Var.f407496v)) && oy0.f.a(this.f407497w, pm3Var.f407497w);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            aVar.e(1, this.f407481d);
            q96 q96Var = this.f407482e;
            if (q96Var != null) {
                aVar.i(2, q96Var.computeSize());
                this.f407482e.writeFields(aVar);
            }
            q96 q96Var2 = this.f407483f;
            if (q96Var2 != null) {
                aVar.i(3, q96Var2.computeSize());
                this.f407483f.writeFields(aVar);
            }
            aVar.a(4, this.f407484g);
            String str = this.f407485h;
            if (str != null) {
                aVar.j(5, str);
            }
            aVar.e(6, this.f407486i);
            String str2 = this.f407487m;
            if (str2 != null) {
                aVar.j(7, str2);
            }
            String str3 = this.f407488n;
            if (str3 != null) {
                aVar.j(8, str3);
            }
            String str4 = this.f407489o;
            if (str4 != null) {
                aVar.j(9, str4);
            }
            aVar.a(10, this.f407490p);
            aVar.a(11, this.f407491q);
            aVar.a(12, this.f407492r);
            tm3 tm3Var = this.f407493s;
            if (tm3Var != null) {
                aVar.i(13, tm3Var.computeSize());
                this.f407493s.writeFields(aVar);
            }
            aVar.h(14, this.f407494t);
            pm6 pm6Var = this.f407495u;
            if (pm6Var != null) {
                aVar.i(15, pm6Var.computeSize());
                this.f407495u.writeFields(aVar);
            }
            aVar.e(16, this.f407496v);
            t73 t73Var = this.f407497w;
            if (t73Var != null) {
                aVar.i(17, t73Var.computeSize());
                this.f407497w.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            int iE = gl5.a.e(1, this.f407481d) + 0;
            q96 q96Var3 = this.f407482e;
            if (q96Var3 != null) {
                iE += gl5.a.i(2, q96Var3.computeSize());
            }
            q96 q96Var4 = this.f407483f;
            if (q96Var4 != null) {
                iE += gl5.a.i(3, q96Var4.computeSize());
            }
            int iA = iE + gl5.a.a(4, this.f407484g);
            String str5 = this.f407485h;
            if (str5 != null) {
                iA += gl5.a.j(5, str5);
            }
            int iE2 = iA + gl5.a.e(6, this.f407486i);
            String str6 = this.f407487m;
            if (str6 != null) {
                iE2 += gl5.a.j(7, str6);
            }
            String str7 = this.f407488n;
            if (str7 != null) {
                iE2 += gl5.a.j(8, str7);
            }
            String str8 = this.f407489o;
            if (str8 != null) {
                iE2 += gl5.a.j(9, str8);
            }
            int iA2 = iE2 + gl5.a.a(10, this.f407490p) + gl5.a.a(11, this.f407491q) + gl5.a.a(12, this.f407492r);
            tm3 tm3Var2 = this.f407493s;
            if (tm3Var2 != null) {
                iA2 += gl5.a.i(13, tm3Var2.computeSize());
            }
            int iH = iA2 + gl5.a.h(14, this.f407494t);
            pm6 pm6Var2 = this.f407495u;
            if (pm6Var2 != null) {
                iH += gl5.a.i(15, pm6Var2.computeSize());
            }
            int iE3 = iH + gl5.a.e(16, this.f407496v);
            t73 t73Var2 = this.f407497w;
            return t73Var2 != null ? iE3 + gl5.a.i(17, t73Var2.computeSize()) : iE3;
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
        pm3 pm3Var = (pm3) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                pm3Var.f407481d = aVar3.g(iIntValue);
                return 0;
            case 2:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    q96 q96Var5 = new q96();
                    if (bArr != null && bArr.length > 0) {
                        q96Var5.parseFrom(bArr);
                    }
                    pm3Var.f407482e = q96Var5;
                }
                return 0;
            case 3:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    q96 q96Var6 = new q96();
                    if (bArr2 != null && bArr2.length > 0) {
                        q96Var6.parseFrom(bArr2);
                    }
                    pm3Var.f407483f = q96Var6;
                }
                return 0;
            case 4:
                pm3Var.f407484g = aVar3.c(iIntValue);
                return 0;
            case 5:
                pm3Var.f407485h = aVar3.k(iIntValue);
                return 0;
            case 6:
                pm3Var.f407486i = aVar3.g(iIntValue);
                return 0;
            case 7:
                pm3Var.f407487m = aVar3.k(iIntValue);
                return 0;
            case 8:
                pm3Var.f407488n = aVar3.k(iIntValue);
                return 0;
            case 9:
                pm3Var.f407489o = aVar3.k(iIntValue);
                return 0;
            case 10:
                pm3Var.f407490p = aVar3.c(iIntValue);
                return 0;
            case 11:
                pm3Var.f407491q = aVar3.c(iIntValue);
                return 0;
            case 12:
                pm3Var.f407492r = aVar3.c(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    tm3 tm3Var3 = new tm3();
                    if (bArr3 != null && bArr3.length > 0) {
                        tm3Var3.parseFrom(bArr3);
                    }
                    pm3Var.f407493s = tm3Var3;
                }
                return 0;
            case 14:
                pm3Var.f407494t = aVar3.i(iIntValue);
                return 0;
            case 15:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    pm6 pm6Var3 = new pm6();
                    if (bArr4 != null && bArr4.length > 0) {
                        pm6Var3.parseFrom(bArr4);
                    }
                    pm3Var.f407495u = pm6Var3;
                }
                return 0;
            case 16:
                pm3Var.f407496v = aVar3.g(iIntValue);
                return 0;
            case 17:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    t73 t73Var3 = new t73();
                    if (bArr5 != null && bArr5.length > 0) {
                        t73Var3.parseFrom(bArr5);
                    }
                    pm3Var.f407497w = t73Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
