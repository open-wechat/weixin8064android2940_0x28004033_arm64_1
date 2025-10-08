package c8;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes15.dex */
public class h0 implements i {

    /* renamed from: a */
    public final b0[] f20503a;

    /* renamed from: b */
    public final i f20504b;

    /* renamed from: c */
    public final CopyOnWriteArraySet f20505c;

    /* renamed from: d */
    public final CopyOnWriteArraySet f20506d;

    /* renamed from: e */
    public final CopyOnWriteArraySet f20507e;

    /* renamed from: f */
    public final int f20508f;

    /* renamed from: g */
    public final int f20509g;

    /* renamed from: h */
    public Surface f20510h;

    /* renamed from: i */
    public boolean f20511i;

    /* renamed from: j */
    public float f20512j;

    public h0(e0 e0Var, g9.o oVar, u uVar) {
        g0 g0Var = new g0(this, null);
        this.f20505c = new CopyOnWriteArraySet();
        this.f20506d = new CopyOnWriteArraySet();
        this.f20507e = new CopyOnWriteArraySet();
        Handler handler = new Handler(Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper());
        d dVar = (d) e0Var;
        dVar.getClass();
        ArrayList arrayList = new ArrayList();
        Context context = dVar.f20495a;
        o8.e eVar = o8.e.f317278a;
        arrayList.add(new k9.i(context, eVar, 5000L, null, false, handler, g0Var, 50));
        arrayList.add(new d8.b0(eVar, null, true, handler, g0Var, d8.d.a(dVar.f20495a), new d8.f[0]));
        arrayList.add(new y8.l(g0Var, handler.getLooper()));
        arrayList.add(new p8.g(g0Var, handler.getLooper()));
        b0[] b0VarArr = (b0[]) arrayList.toArray(new b0[arrayList.size()]);
        this.f20503a = b0VarArr;
        int i16 = 0;
        int i17 = 0;
        for (b0 b0Var : b0VarArr) {
            int i18 = ((a) b0Var).f20478d;
            if (i18 == 1) {
                i17++;
            } else if (i18 == 2) {
                i16++;
            }
        }
        this.f20508f = i16;
        this.f20509g = i17;
        this.f20512j = 1.0f;
        this.f20504b = new k(this.f20503a, oVar, uVar);
    }

    public static void g(h0 h0Var, Surface surface, boolean z16) {
        h[] hVarArr = new h[h0Var.f20508f];
        int i16 = 0;
        for (b0 b0Var : h0Var.f20503a) {
            if (((a) b0Var).f20478d == 2) {
                hVarArr[i16] = new h(b0Var, 1, surface);
                i16++;
            }
        }
        Surface surface2 = h0Var.f20510h;
        i iVar = h0Var.f20504b;
        if (surface2 == null || surface2 == surface) {
            ((k) iVar).d(hVarArr);
        } else {
            ((k) iVar).f(hVarArr);
            if (h0Var.f20511i) {
                h0Var.f20510h.release();
            }
        }
        h0Var.f20510h = surface;
        h0Var.f20511i = z16;
    }

    @Override // c8.a0
    public void a(y yVar) {
        ((k) this.f20504b).a(yVar);
    }

    @Override // c8.a0
    public void b(z zVar) {
        ((k) this.f20504b).b(zVar);
    }

    @Override // c8.a0
    public boolean c() {
        return ((k) this.f20504b).f20533i;
    }

    @Override // c8.i
    public void d(h... hVarArr) {
        ((k) this.f20504b).d(hVarArr);
    }

    @Override // c8.a0
    public void e(boolean z16) {
        ((k) this.f20504b).e(z16);
    }

    @Override // c8.i
    public void f(h... hVarArr) {
        ((k) this.f20504b).f(hVarArr);
    }

    @Override // c8.a0
    public long getCurrentPosition() {
        return ((k) this.f20504b).getCurrentPosition();
    }

    @Override // c8.a0
    public long getDuration() {
        return ((k) this.f20504b).getDuration();
    }

    public void h(z zVar) {
        ((k) this.f20504b).f20529e.add(zVar);
    }

    public void i(int i16) {
        int i17 = j9.d0.f278579a;
        int i18 = 4;
        int i19 = i16 != 0 ? i16 != 1 ? i16 != 2 ? i16 != 4 ? i16 != 5 ? i16 != 8 ? 1 : 3 : 5 : 4 : 6 : 13 : 2;
        if (i16 == 0) {
            i18 = 1;
        } else if (i16 != 1 && i16 != 2 && i16 != 4 && i16 != 5 && i16 != 8) {
            i18 = 2;
        }
        d8.c cVar = new d8.c(i18, 0, i19, null);
        h[] hVarArr = new h[this.f20509g];
        int i26 = 0;
        for (b0 b0Var : this.f20503a) {
            if (((a) b0Var).f20478d == 1) {
                hVarArr[i26] = new h(b0Var, 3, cVar);
                i26++;
            }
        }
        ((k) this.f20504b).d(hVarArr);
    }

    public void j(int i16) {
        k kVar = (k) this.f20504b;
        if (kVar.f20534j != i16) {
            kVar.f20534j = i16;
            kVar.f20528d.f20590i.obtainMessage(12, i16, 0).sendToTarget();
            Iterator it = kVar.f20529e.iterator();
            while (it.hasNext()) {
                ((z) it.next()).x(i16);
            }
        }
    }

    public void k(float f16) {
        this.f20512j = f16;
        h[] hVarArr = new h[this.f20509g];
        int i16 = 0;
        for (b0 b0Var : this.f20503a) {
            if (((a) b0Var).f20478d == 1) {
                hVarArr[i16] = new h(b0Var, 2, Float.valueOf(f16));
                i16++;
            }
        }
        ((k) this.f20504b).d(hVarArr);
    }

    public void l() {
        ((k) this.f20504b).f20528d.f20590i.sendEmptyMessage(5);
    }

    @Override // c8.a0
    public int r() {
        return ((k) this.f20504b).f20535k;
    }

    @Override // c8.a0
    public void release() {
        ((k) this.f20504b).release();
        Surface surface = this.f20510h;
        if (surface != null) {
            if (this.f20511i) {
                surface.release();
            }
            this.f20510h = null;
        }
    }

    @Override // c8.a0
    public void seekTo(long j16) {
        ((k) this.f20504b).seekTo(j16);
    }
}
