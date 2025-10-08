package w8;

import c8.s;
import com.google.android.exoplayer2.Format;
import java.io.IOException;
import java.util.LinkedList;
import t8.h0;
import t8.k0;
import t8.l0;

/* loaded from: classes15.dex */
public final class l implements l0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f389681a;

    /* renamed from: b, reason: collision with root package name */
    public final o f389682b;

    public l(o oVar, int i16) {
        this.f389682b = oVar;
        this.f389681a = i16;
    }

    @Override // t8.l0
    public int a(s sVar, e8.g gVar, boolean z16) {
        o oVar = this.f389682b;
        if (oVar.u()) {
            return -3;
        }
        LinkedList linkedList = oVar.f389693p;
        if (!linkedList.isEmpty()) {
            while (true) {
                boolean z17 = true;
                if (linkedList.size() <= 1) {
                    break;
                }
                int i16 = ((i) linkedList.getFirst()).f389643j;
                int i17 = 0;
                while (true) {
                    k0[] k0VarArr = oVar.f389696s;
                    if (i17 >= k0VarArr.length) {
                        break;
                    }
                    if (oVar.C[i17]) {
                        h0 h0Var = k0VarArr[i17].f362176c;
                        if ((h0Var.f() ? h0Var.f362146b[h0Var.e(h0Var.f362156l)] : h0Var.f362162r) == i16) {
                            z17 = false;
                            break;
                        }
                    }
                    i17++;
                }
                if (!z17) {
                    break;
                }
                linkedList.removeFirst();
            }
            i iVar = (i) linkedList.getFirst();
            Format format = iVar.f371288c;
            if (!format.equals(oVar.f389701x)) {
                int i18 = oVar.f389684d;
                int i19 = iVar.f371289d;
                Object obj = iVar.f371290e;
                long j16 = iVar.f371291f;
                t8.h hVar = oVar.f389691n;
                if (hVar.f362144b != null) {
                    hVar.f362143a.post(new t8.f(hVar, i18, format, i19, obj, j16));
                }
            }
            oVar.f389701x = format;
        }
        return oVar.f389696s[this.f389681a].k(sVar, gVar, z16, oVar.I, oVar.E);
    }

    @Override // t8.l0
    public void b() throws IOException {
        o oVar = this.f389682b;
        oVar.f389690m.b();
        f fVar = oVar.f389686f;
        IOException iOException = fVar.f389635j;
        if (iOException != null) {
            throw iOException;
        }
        x8.a aVar = fVar.f389636k;
        if (aVar != null) {
            x8.i iVar = (x8.i) fVar.f389630e.f421431g.get(aVar);
            iVar.f421418e.b();
            IOException iOException2 = iVar.f421426p;
            if (iOException2 != null) {
                throw iOException2;
            }
        }
    }

    @Override // t8.l0
    public void c(long j16) {
        long j17;
        o oVar = this.f389682b;
        k0 k0Var = oVar.f389696s[this.f389681a];
        if (oVar.I) {
            h0 h0Var = k0Var.f362176c;
            synchronized (h0Var) {
                j17 = h0Var.f362158n;
            }
            if (j16 > j17) {
                h0 h0Var2 = k0Var.f362176c;
                synchronized (h0Var2) {
                    if (h0Var2.f()) {
                        h0Var2.f362156l = h0Var2.f362153i;
                        return;
                    }
                    return;
                }
            }
        }
        k0Var.e(j16, true, true);
    }

    @Override // t8.l0
    public boolean isReady() {
        o oVar = this.f389682b;
        return oVar.I || (!oVar.u() && oVar.f389696s[this.f389681a].f362176c.f());
    }
}
