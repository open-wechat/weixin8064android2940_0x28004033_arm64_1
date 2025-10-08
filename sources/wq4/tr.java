package wq4;

import java.util.LinkedList;

/* loaded from: classes4.dex */
public class tr extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public bp3 f410959d;

    /* renamed from: e, reason: collision with root package name */
    public g86 f410960e;

    /* renamed from: g, reason: collision with root package name */
    public String f410962g;

    /* renamed from: h, reason: collision with root package name */
    public String f410963h;

    /* renamed from: i, reason: collision with root package name */
    public jh5 f410964i;

    /* renamed from: m, reason: collision with root package name */
    public int f410965m;

    /* renamed from: n, reason: collision with root package name */
    public int f410966n;

    /* renamed from: o, reason: collision with root package name */
    public int f410967o;

    /* renamed from: p, reason: collision with root package name */
    public String f410968p;

    /* renamed from: q, reason: collision with root package name */
    public g86 f410969q;

    /* renamed from: r, reason: collision with root package name */
    public String f410970r;

    /* renamed from: t, reason: collision with root package name */
    public g86 f410972t;

    /* renamed from: u, reason: collision with root package name */
    public g86 f410973u;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f410961f = new LinkedList();

    /* renamed from: s, reason: collision with root package name */
    public final LinkedList f410971s = new LinkedList();

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof tr)) {
            return false;
        }
        tr trVar = (tr) fVar;
        return oy0.f.a(this.f410959d, trVar.f410959d) && oy0.f.a(this.f410960e, trVar.f410960e) && oy0.f.a(this.f410961f, trVar.f410961f) && oy0.f.a(this.f410962g, trVar.f410962g) && oy0.f.a(this.f410963h, trVar.f410963h) && oy0.f.a(this.f410964i, trVar.f410964i) && oy0.f.a(Integer.valueOf(this.f410965m), Integer.valueOf(trVar.f410965m)) && oy0.f.a(Integer.valueOf(this.f410966n), Integer.valueOf(trVar.f410966n)) && oy0.f.a(Integer.valueOf(this.f410967o), Integer.valueOf(trVar.f410967o)) && oy0.f.a(this.f410968p, trVar.f410968p) && oy0.f.a(this.f410969q, trVar.f410969q) && oy0.f.a(this.f410970r, trVar.f410970r) && oy0.f.a(this.f410971s, trVar.f410971s) && oy0.f.a(this.f410972t, trVar.f410972t) && oy0.f.a(this.f410973u, trVar.f410973u);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        LinkedList linkedList = this.f410971s;
        LinkedList linkedList2 = this.f410961f;
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            bp3 bp3Var = this.f410959d;
            if (bp3Var != null) {
                aVar.i(1, bp3Var.computeSize());
                this.f410959d.writeFields(aVar);
            }
            g86 g86Var = this.f410960e;
            if (g86Var != null) {
                aVar.i(2, g86Var.computeSize());
                this.f410960e.writeFields(aVar);
            }
            aVar.g(3, 8, linkedList2);
            String str = this.f410962g;
            if (str != null) {
                aVar.j(4, str);
            }
            String str2 = this.f410963h;
            if (str2 != null) {
                aVar.j(5, str2);
            }
            jh5 jh5Var = this.f410964i;
            if (jh5Var != null) {
                aVar.i(6, jh5Var.computeSize());
                this.f410964i.writeFields(aVar);
            }
            aVar.e(7, this.f410965m);
            aVar.e(8, this.f410966n);
            aVar.e(9, this.f410967o);
            String str3 = this.f410968p;
            if (str3 != null) {
                aVar.j(10, str3);
            }
            g86 g86Var2 = this.f410969q;
            if (g86Var2 != null) {
                aVar.i(11, g86Var2.computeSize());
                this.f410969q.writeFields(aVar);
            }
            String str4 = this.f410970r;
            if (str4 != null) {
                aVar.j(12, str4);
            }
            aVar.g(13, 8, linkedList);
            g86 g86Var3 = this.f410972t;
            if (g86Var3 != null) {
                aVar.i(14, g86Var3.computeSize());
                this.f410972t.writeFields(aVar);
            }
            g86 g86Var4 = this.f410973u;
            if (g86Var4 != null) {
                aVar.i(15, g86Var4.computeSize());
                this.f410973u.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            bp3 bp3Var2 = this.f410959d;
            int i17 = bp3Var2 != null ? gl5.a.i(1, bp3Var2.computeSize()) + 0 : 0;
            g86 g86Var5 = this.f410960e;
            if (g86Var5 != null) {
                i17 += gl5.a.i(2, g86Var5.computeSize());
            }
            int iG = i17 + gl5.a.g(3, 8, linkedList2);
            String str5 = this.f410962g;
            if (str5 != null) {
                iG += gl5.a.j(4, str5);
            }
            String str6 = this.f410963h;
            if (str6 != null) {
                iG += gl5.a.j(5, str6);
            }
            jh5 jh5Var2 = this.f410964i;
            if (jh5Var2 != null) {
                iG += gl5.a.i(6, jh5Var2.computeSize());
            }
            int iE = iG + gl5.a.e(7, this.f410965m) + gl5.a.e(8, this.f410966n) + gl5.a.e(9, this.f410967o);
            String str7 = this.f410968p;
            if (str7 != null) {
                iE += gl5.a.j(10, str7);
            }
            g86 g86Var6 = this.f410969q;
            if (g86Var6 != null) {
                iE += gl5.a.i(11, g86Var6.computeSize());
            }
            String str8 = this.f410970r;
            if (str8 != null) {
                iE += gl5.a.j(12, str8);
            }
            int iG2 = iE + gl5.a.g(13, 8, linkedList);
            g86 g86Var7 = this.f410972t;
            if (g86Var7 != null) {
                iG2 += gl5.a.i(14, g86Var7.computeSize());
            }
            g86 g86Var8 = this.f410973u;
            return g86Var8 != null ? iG2 + gl5.a.i(15, g86Var8.computeSize()) : iG2;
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
        tr trVar = (tr) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i18 = 0; i18 < size; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ.get(i18);
                    bp3 bp3Var3 = new bp3();
                    if (bArr2 != null && bArr2.length > 0) {
                        bp3Var3.parseFrom(bArr2);
                    }
                    trVar.f410959d = bp3Var3;
                }
                return 0;
            case 2:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i19 = 0; i19 < size2; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ2.get(i19);
                    g86 g86Var9 = new g86();
                    if (bArr3 != null && bArr3.length > 0) {
                        g86Var9.parseFrom(bArr3);
                    }
                    trVar.f410960e = g86Var9;
                }
                return 0;
            case 3:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i26 = 0; i26 < size3; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ3.get(i26);
                    g86 g86Var10 = new g86();
                    if (bArr4 != null && bArr4.length > 0) {
                        g86Var10.parseFrom(bArr4);
                    }
                    trVar.f410961f.add(g86Var10);
                }
                return 0;
            case 4:
                trVar.f410962g = aVar3.k(iIntValue);
                return 0;
            case 5:
                trVar.f410963h = aVar3.k(iIntValue);
                return 0;
            case 6:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i27 = 0; i27 < size4; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ4.get(i27);
                    jh5 jh5Var3 = new jh5();
                    if (bArr5 != null && bArr5.length > 0) {
                        jh5Var3.parseFrom(bArr5);
                    }
                    trVar.f410964i = jh5Var3;
                }
                return 0;
            case 7:
                trVar.f410965m = aVar3.g(iIntValue);
                return 0;
            case 8:
                trVar.f410966n = aVar3.g(iIntValue);
                return 0;
            case 9:
                trVar.f410967o = aVar3.g(iIntValue);
                return 0;
            case 10:
                trVar.f410968p = aVar3.k(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i28 = 0; i28 < size5; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ5.get(i28);
                    g86 g86Var11 = new g86();
                    if (bArr6 != null && bArr6.length > 0) {
                        g86Var11.parseFrom(bArr6);
                    }
                    trVar.f410969q = g86Var11;
                }
                return 0;
            case 12:
                trVar.f410970r = aVar3.k(iIntValue);
                return 0;
            case 13:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i29 = 0; i29 < size6; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ6.get(i29);
                    wf4 wf4Var = new wf4();
                    if (bArr7 != null && bArr7.length > 0) {
                        wf4Var.parseFrom(bArr7);
                    }
                    trVar.f410971s.add(wf4Var);
                }
                return 0;
            case 14:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i36 = 0; i36 < size7; i36++) {
                    byte[] bArr8 = (byte[]) linkedListJ7.get(i36);
                    g86 g86Var12 = new g86();
                    if (bArr8 != null && bArr8.length > 0) {
                        g86Var12.parseFrom(bArr8);
                    }
                    trVar.f410972t = g86Var12;
                }
                return 0;
            case 15:
                LinkedList linkedListJ8 = aVar3.j(iIntValue);
                int size8 = linkedListJ8.size();
                for (int i37 = 0; i37 < size8; i37++) {
                    byte[] bArr9 = (byte[]) linkedListJ8.get(i37);
                    g86 g86Var13 = new g86();
                    if (bArr9 != null && bArr9.length > 0) {
                        g86Var13.parseFrom(bArr9);
                    }
                    trVar.f410973u = g86Var13;
                }
                return 0;
            default:
                return -1;
        }
    }
}
