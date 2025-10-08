package re5;

import he5.c0;
import he5.d0;
import he5.f0;
import he5.z;

/* loaded from: classes15.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final je5.b f344677a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f344678b;

    public e(f fVar, je5.b bVar) {
        this.f344678b = fVar;
        this.f344677a = bVar;
    }

    public void a(d0 d0Var) {
        int iB = d0Var.b();
        int i16 = -1;
        je5.a aVar = d0Var.f260955a;
        je5.b bVar = this.f344677a;
        if (iB == 0) {
            d0Var.a(0);
            d0Var.f260956b = -1;
            c0.d(bVar, 0, (byte) c0.a(aVar, d0Var.f260958d));
            return;
        }
        if (iB == 6) {
            c0.d(bVar, 6, d0Var.e());
            return;
        }
        if (iB == 2) {
            d0Var.a(2);
            d0Var.f260956b = -1;
            c0.d(bVar, 2, (short) c0.a(aVar, d0Var.f260958d));
            return;
        }
        if (iB == 3) {
            d0Var.a(3);
            d0Var.f260956b = -1;
            c0.e(bVar, 3, (char) c0.b(aVar, d0Var.f260958d, false));
            return;
        }
        if (iB == 4) {
            d0Var.a(4);
            d0Var.f260956b = -1;
            c0.d(bVar, 4, c0.a(aVar, d0Var.f260958d));
            return;
        }
        if (iB == 16) {
            d0Var.a(16);
            d0Var.f260956b = -1;
            c0.c(bVar, 16, Float.floatToIntBits(Float.intBitsToFloat(c0.b(aVar, d0Var.f260958d, true))) << 32);
            return;
        }
        if (iB == 17) {
            c0.c(bVar, 17, Double.doubleToLongBits(d0Var.d()));
            return;
        }
        f fVar = this.f344678b;
        switch (iB) {
            case 21:
                d0Var.a(21);
                d0Var.f260956b = -1;
                c0.e(bVar, 21, fVar.e(c0.b(aVar, d0Var.f260958d, false)));
                return;
            case 22:
                d0Var.a(22);
                d0Var.f260956b = -1;
                int iB2 = c0.b(aVar, d0Var.f260958d, false);
                i iVar = (i) fVar;
                me5.b bVar2 = iVar.f344687g;
                int iE = bVar2.e(iB2);
                if (iE >= 0) {
                    i16 = bVar2.f304618e[iE];
                } else if (iB2 < 0 || !iVar.f344703w.a(iB2)) {
                    i16 = iB2;
                }
                c0.e(bVar, 22, i16);
                return;
            case 23:
                d0Var.a(23);
                d0Var.f260956b = -1;
                c0.e(bVar, 23, fVar.f(c0.b(aVar, d0Var.f260958d, false)));
                return;
            case 24:
                d0Var.a(24);
                d0Var.f260956b = -1;
                c0.e(bVar, 24, fVar.g(c0.b(aVar, d0Var.f260958d, false)));
                return;
            case 25:
                d0Var.a(25);
                d0Var.f260956b = -1;
                c0.e(bVar, 25, fVar.b(c0.b(aVar, d0Var.f260958d, false)));
                return;
            case 26:
                d0Var.a(26);
                d0Var.f260956b = -1;
                c0.e(bVar, 26, fVar.c(c0.b(aVar, d0Var.f260958d, false)));
                return;
            case 27:
                d0Var.a(27);
                d0Var.f260956b = -1;
                c0.e(bVar, 27, fVar.b(c0.b(aVar, d0Var.f260958d, false)));
                return;
            case 28:
                bVar.e(28);
                int iC = d0Var.c();
                f0.d(bVar, iC);
                while (i < iC) {
                    a(d0Var);
                    i++;
                }
                return;
            case 29:
                bVar.e(29);
                b(d0Var);
                return;
            case 30:
                d0Var.a(30);
                d0Var.f260956b = -1;
                bVar.e(30);
                return;
            case 31:
                d0Var.a(31);
                d0Var.f260956b = -1;
                bVar.e(((d0Var.f260958d != 0 ? 1 : 0) << 5) | 31);
                return;
            default:
                throw new z("Unexpected type: " + Integer.toHexString(d0Var.b()));
        }
    }

    public final void b(d0 d0Var) {
        d0Var.a(29);
        d0Var.f260956b = -1;
        je5.a aVar = d0Var.f260955a;
        d0Var.f260957c = f0.b(aVar);
        int iB = f0.b(aVar);
        int i16 = d0Var.f260957c;
        f fVar = this.f344678b;
        int iG = fVar.g(i16);
        je5.b bVar = this.f344677a;
        f0.d(bVar, iG);
        f0.d(bVar, iB);
        for (int i17 = 0; i17 < iB; i17++) {
            f0.d(bVar, fVar.f(f0.b(d0Var.f260955a)));
            a(d0Var);
        }
    }
}
