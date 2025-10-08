package wq4;

import java.util.LinkedList;

/* loaded from: classes8.dex */
public class gm6 extends com.tencent.mm.protobuf.f {

    /* renamed from: d, reason: collision with root package name */
    public String f400051d;

    /* renamed from: e, reason: collision with root package name */
    public int f400052e;

    /* renamed from: f, reason: collision with root package name */
    public int f400053f;

    /* renamed from: g, reason: collision with root package name */
    public w30 f400054g;

    /* renamed from: h, reason: collision with root package name */
    public iq f400055h;

    /* renamed from: i, reason: collision with root package name */
    public k6 f400056i;

    /* renamed from: m, reason: collision with root package name */
    public hc0 f400057m;

    /* renamed from: n, reason: collision with root package name */
    public int f400058n;

    /* renamed from: o, reason: collision with root package name */
    public int f400059o;

    /* renamed from: p, reason: collision with root package name */
    public int f400060p;

    /* renamed from: q, reason: collision with root package name */
    public ql6 f400061q;

    /* renamed from: r, reason: collision with root package name */
    public oh0 f400062r;

    /* renamed from: s, reason: collision with root package name */
    public String f400063s;

    /* renamed from: t, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f400064t;

    /* renamed from: u, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f400065u;

    /* renamed from: v, reason: collision with root package name */
    public String f400066v;

    /* renamed from: w, reason: collision with root package name */
    public kq0 f400067w;

    @Override // com.tencent.mm.protobuf.f
    public boolean compareContent(com.tencent.mm.protobuf.f fVar) {
        if (fVar == null || !(fVar instanceof gm6)) {
            return false;
        }
        gm6 gm6Var = (gm6) fVar;
        return oy0.f.a(this.f400051d, gm6Var.f400051d) && oy0.f.a(Integer.valueOf(this.f400052e), Integer.valueOf(gm6Var.f400052e)) && oy0.f.a(Integer.valueOf(this.f400053f), Integer.valueOf(gm6Var.f400053f)) && oy0.f.a(this.f400054g, gm6Var.f400054g) && oy0.f.a(this.f400055h, gm6Var.f400055h) && oy0.f.a(this.f400056i, gm6Var.f400056i) && oy0.f.a(this.f400057m, gm6Var.f400057m) && oy0.f.a(Integer.valueOf(this.f400058n), Integer.valueOf(gm6Var.f400058n)) && oy0.f.a(Integer.valueOf(this.f400059o), Integer.valueOf(gm6Var.f400059o)) && oy0.f.a(Integer.valueOf(this.f400060p), Integer.valueOf(gm6Var.f400060p)) && oy0.f.a(this.f400061q, gm6Var.f400061q) && oy0.f.a(this.f400062r, gm6Var.f400062r) && oy0.f.a(this.f400063s, gm6Var.f400063s) && oy0.f.a(this.f400064t, gm6Var.f400064t) && oy0.f.a(this.f400065u, gm6Var.f400065u) && oy0.f.a(this.f400066v, gm6Var.f400066v) && oy0.f.a(this.f400067w, gm6Var.f400067w);
    }

    @Override // com.tencent.mm.protobuf.f
    public final int op(int i16, Object... objArr) {
        if (i16 == 0) {
            ll5.a aVar = (ll5.a) objArr[0];
            String str = this.f400051d;
            if (str != null) {
                aVar.j(1, str);
            }
            aVar.e(2, this.f400052e);
            aVar.e(3, this.f400053f);
            w30 w30Var = this.f400054g;
            if (w30Var != null) {
                aVar.i(4, w30Var.computeSize());
                this.f400054g.writeFields(aVar);
            }
            iq iqVar = this.f400055h;
            if (iqVar != null) {
                aVar.i(5, iqVar.computeSize());
                this.f400055h.writeFields(aVar);
            }
            k6 k6Var = this.f400056i;
            if (k6Var != null) {
                aVar.i(6, k6Var.computeSize());
                this.f400056i.writeFields(aVar);
            }
            hc0 hc0Var = this.f400057m;
            if (hc0Var != null) {
                aVar.i(7, hc0Var.computeSize());
                this.f400057m.writeFields(aVar);
            }
            aVar.e(8, this.f400058n);
            aVar.e(9, this.f400059o);
            aVar.e(10, this.f400060p);
            ql6 ql6Var = this.f400061q;
            if (ql6Var != null) {
                aVar.i(11, ql6Var.computeSize());
                this.f400061q.writeFields(aVar);
            }
            oh0 oh0Var = this.f400062r;
            if (oh0Var != null) {
                aVar.i(12, oh0Var.computeSize());
                this.f400062r.writeFields(aVar);
            }
            String str2 = this.f400063s;
            if (str2 != null) {
                aVar.j(13, str2);
            }
            com.tencent.mm.protobuf.g gVar = this.f400064t;
            if (gVar != null) {
                aVar.b(14, gVar);
            }
            com.tencent.mm.protobuf.g gVar2 = this.f400065u;
            if (gVar2 != null) {
                aVar.b(15, gVar2);
            }
            String str3 = this.f400066v;
            if (str3 != null) {
                aVar.j(16, str3);
            }
            kq0 kq0Var = this.f400067w;
            if (kq0Var != null) {
                aVar.i(17, kq0Var.computeSize());
                this.f400067w.writeFields(aVar);
            }
            return 0;
        }
        if (i16 == 1) {
            String str4 = this.f400051d;
            int iJ = (str4 != null ? gl5.a.j(1, str4) + 0 : 0) + gl5.a.e(2, this.f400052e) + gl5.a.e(3, this.f400053f);
            w30 w30Var2 = this.f400054g;
            if (w30Var2 != null) {
                iJ += gl5.a.i(4, w30Var2.computeSize());
            }
            iq iqVar2 = this.f400055h;
            if (iqVar2 != null) {
                iJ += gl5.a.i(5, iqVar2.computeSize());
            }
            k6 k6Var2 = this.f400056i;
            if (k6Var2 != null) {
                iJ += gl5.a.i(6, k6Var2.computeSize());
            }
            hc0 hc0Var2 = this.f400057m;
            if (hc0Var2 != null) {
                iJ += gl5.a.i(7, hc0Var2.computeSize());
            }
            int iE = iJ + gl5.a.e(8, this.f400058n) + gl5.a.e(9, this.f400059o) + gl5.a.e(10, this.f400060p);
            ql6 ql6Var2 = this.f400061q;
            if (ql6Var2 != null) {
                iE += gl5.a.i(11, ql6Var2.computeSize());
            }
            oh0 oh0Var2 = this.f400062r;
            if (oh0Var2 != null) {
                iE += gl5.a.i(12, oh0Var2.computeSize());
            }
            String str5 = this.f400063s;
            if (str5 != null) {
                iE += gl5.a.j(13, str5);
            }
            com.tencent.mm.protobuf.g gVar3 = this.f400064t;
            if (gVar3 != null) {
                iE += gl5.a.b(14, gVar3);
            }
            com.tencent.mm.protobuf.g gVar4 = this.f400065u;
            if (gVar4 != null) {
                iE += gl5.a.b(15, gVar4);
            }
            String str6 = this.f400066v;
            if (str6 != null) {
                iE += gl5.a.j(16, str6);
            }
            kq0 kq0Var2 = this.f400067w;
            return kq0Var2 != null ? iE + gl5.a.i(17, kq0Var2.computeSize()) : iE;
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
        gm6 gm6Var = (gm6) objArr[1];
        int iIntValue = ((Integer) objArr[2]).intValue();
        switch (iIntValue) {
            case 1:
                gm6Var.f400051d = aVar3.k(iIntValue);
                return 0;
            case 2:
                gm6Var.f400052e = aVar3.g(iIntValue);
                return 0;
            case 3:
                gm6Var.f400053f = aVar3.g(iIntValue);
                return 0;
            case 4:
                LinkedList linkedListJ = aVar3.j(iIntValue);
                int size = linkedListJ.size();
                for (int i17 = 0; i17 < size; i17++) {
                    byte[] bArr = (byte[]) linkedListJ.get(i17);
                    w30 w30Var3 = new w30();
                    if (bArr != null && bArr.length > 0) {
                        w30Var3.parseFrom(bArr);
                    }
                    gm6Var.f400054g = w30Var3;
                }
                return 0;
            case 5:
                LinkedList linkedListJ2 = aVar3.j(iIntValue);
                int size2 = linkedListJ2.size();
                for (int i18 = 0; i18 < size2; i18++) {
                    byte[] bArr2 = (byte[]) linkedListJ2.get(i18);
                    iq iqVar3 = new iq();
                    if (bArr2 != null && bArr2.length > 0) {
                        iqVar3.parseFrom(bArr2);
                    }
                    gm6Var.f400055h = iqVar3;
                }
                return 0;
            case 6:
                LinkedList linkedListJ3 = aVar3.j(iIntValue);
                int size3 = linkedListJ3.size();
                for (int i19 = 0; i19 < size3; i19++) {
                    byte[] bArr3 = (byte[]) linkedListJ3.get(i19);
                    k6 k6Var3 = new k6();
                    if (bArr3 != null && bArr3.length > 0) {
                        k6Var3.parseFrom(bArr3);
                    }
                    gm6Var.f400056i = k6Var3;
                }
                return 0;
            case 7:
                LinkedList linkedListJ4 = aVar3.j(iIntValue);
                int size4 = linkedListJ4.size();
                for (int i26 = 0; i26 < size4; i26++) {
                    byte[] bArr4 = (byte[]) linkedListJ4.get(i26);
                    hc0 hc0Var3 = new hc0();
                    if (bArr4 != null && bArr4.length > 0) {
                        hc0Var3.parseFrom(bArr4);
                    }
                    gm6Var.f400057m = hc0Var3;
                }
                return 0;
            case 8:
                gm6Var.f400058n = aVar3.g(iIntValue);
                return 0;
            case 9:
                gm6Var.f400059o = aVar3.g(iIntValue);
                return 0;
            case 10:
                gm6Var.f400060p = aVar3.g(iIntValue);
                return 0;
            case 11:
                LinkedList linkedListJ5 = aVar3.j(iIntValue);
                int size5 = linkedListJ5.size();
                for (int i27 = 0; i27 < size5; i27++) {
                    byte[] bArr5 = (byte[]) linkedListJ5.get(i27);
                    ql6 ql6Var3 = new ql6();
                    if (bArr5 != null && bArr5.length > 0) {
                        ql6Var3.parseFrom(bArr5);
                    }
                    gm6Var.f400061q = ql6Var3;
                }
                return 0;
            case 12:
                LinkedList linkedListJ6 = aVar3.j(iIntValue);
                int size6 = linkedListJ6.size();
                for (int i28 = 0; i28 < size6; i28++) {
                    byte[] bArr6 = (byte[]) linkedListJ6.get(i28);
                    oh0 oh0Var3 = new oh0();
                    if (bArr6 != null && bArr6.length > 0) {
                        oh0Var3.parseFrom(bArr6);
                    }
                    gm6Var.f400062r = oh0Var3;
                }
                return 0;
            case 13:
                gm6Var.f400063s = aVar3.k(iIntValue);
                return 0;
            case 14:
                gm6Var.f400064t = aVar3.d(iIntValue);
                return 0;
            case 15:
                gm6Var.f400065u = aVar3.d(iIntValue);
                return 0;
            case 16:
                gm6Var.f400066v = aVar3.k(iIntValue);
                return 0;
            case 17:
                LinkedList linkedListJ7 = aVar3.j(iIntValue);
                int size7 = linkedListJ7.size();
                for (int i29 = 0; i29 < size7; i29++) {
                    byte[] bArr7 = (byte[]) linkedListJ7.get(i29);
                    kq0 kq0Var3 = new kq0();
                    if (bArr7 != null && bArr7.length > 0) {
                        kq0Var3.parseFrom(bArr7);
                    }
                    gm6Var.f400067w = kq0Var3;
                }
                return 0;
            default:
                return -1;
        }
    }
}
