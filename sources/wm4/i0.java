package wm4;

import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class i0 implements o0 {

    /* renamed from: a, reason: collision with root package name */
    public final z0 f393781a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f393782b;

    /* renamed from: c, reason: collision with root package name */
    public lc0.y f393783c;

    /* renamed from: d, reason: collision with root package name */
    public long f393784d;

    /* renamed from: e, reason: collision with root package name */
    public xd5.a f393785e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f393786f;

    /* renamed from: g, reason: collision with root package name */
    public n0 f393787g;

    /* renamed from: h, reason: collision with root package name */
    public final h0 f393788h;

    public i0(z0 weVisionJsonCallbackBucket) {
        kotlin.jvm.internal.o.g(weVisionJsonCallbackBucket, "weVisionJsonCallbackBucket");
        this.f393781a = weVisionJsonCallbackBucket;
        this.f393786f = new ArrayList();
        this.f393788h = new h0(this);
    }

    @Override // wm4.e2
    public void a(lc0.y yVar) {
        if (this.f393782b && yVar != null && ((k4) yVar).f393821f != this.f393784d) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLive.FallingGiftEffect", "Cannot attach twice!", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("attach WeVision=");
        if (qa5.i.f334114a == 0) {
            qa5.i.f334114a = 2014100;
        }
        sb6.append(qa5.i.f334114a);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLive.FallingGiftEffect", sb6.toString(), null);
        lc0.y yVar2 = this.f393783c;
        if (yVar2 != null) {
            ((k4) yVar2).v(this);
        }
        this.f393783c = yVar;
        if (yVar != null) {
            ((k4) yVar).f(this);
        }
        h0 c16 = this.f393788h;
        z0 z0Var = this.f393781a;
        if (yVar != null) {
            long j16 = ((k4) yVar).f393821f;
            this.f393784d = j16;
            if (j16 == 0) {
                return;
            }
            z0Var.getClass();
            kotlin.jvm.internal.o.g(c16, "c");
            z0Var.f393978a.add(c16);
            this.f393782b = true;
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLive.FallingGiftEffect", "#destroy", null);
        z0Var.getClass();
        kotlin.jvm.internal.o.g(c16, "c");
        z0Var.f393978a.remove(c16);
        this.f393787g = null;
        this.f393785e = null;
        this.f393784d = 0L;
        this.f393782b = false;
    }

    @Override // wm4.e2
    public int b() {
        return 0;
    }

    public void c(m0 m0Var, xd5.a aVar, n0 n0Var) {
        xd5.a aVar2;
        String str;
        com.tencent.mm.vfs.x1 x1Var;
        Object next;
        String str2;
        String str3;
        if (!this.f393782b) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLive.FallingGiftEffect", "This effect is not attached!", null);
        }
        if (this.f393782b) {
            String str4 = "";
            if (m0Var == null || (str3 = m0Var.f393858c) == null) {
                aVar2 = aVar;
                str = "";
            } else {
                str = str3;
                aVar2 = aVar;
            }
            this.f393785e = aVar2;
            com.tencent.mm.sdk.platformtools.m2.j("FinderLive.FallingGiftEffect", "#change path=".concat(str), null);
            ArrayList arrayList = this.f393786f;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                d0 d0Var = (d0) it.next();
                lc0.y yVar = this.f393783c;
                if (yVar != null) {
                    ((k4) yVar).u(d0Var.f393717a);
                }
                lc0.y yVar2 = this.f393783c;
                if (yVar2 != null) {
                    ((k4) yVar2).A(d0Var.f393717a, null);
                }
            }
            arrayList.clear();
            if (m0Var != null && (str2 = m0Var.f393857b) != null) {
                str4 = str2;
            }
            boolean zK = w6.k(str4);
            if (m0Var != null) {
                if (!(str.length() == 0)) {
                    if (!(m0Var.f393857b.length() == 0) && zK && m0Var.f393856a > 0) {
                        Iterable iterableT = w6.t(str, false);
                        if (iterableT != null) {
                            Iterator it5 = iterableT.iterator();
                            while (true) {
                                if (!it5.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it5.next();
                                com.tencent.mm.vfs.x1 x1Var2 = (com.tencent.mm.vfs.x1) next;
                                if (x1Var2.f199922f && kotlin.jvm.internal.o.b(x1Var2.f199918b, "Lua")) {
                                    break;
                                }
                            }
                            x1Var = (com.tencent.mm.vfs.x1) next;
                        } else {
                            x1Var = null;
                        }
                        if (x1Var != null) {
                            com.tencent.mm.sdk.platformtools.m2.j("FinderLive.FallingGiftEffect", "#change new way, data = " + m0Var, null);
                            lc0.y yVar3 = this.f393783c;
                            long jD = yVar3 != null ? ((k4) yVar3).d(str.concat("/Lua")) : -1L;
                            final f0 f0Var = new f0(System.currentTimeMillis(), 100L, new e0(this, jD, n0Var, str, m0Var));
                            xd5.a aVar3 = this.f393785e;
                            if (aVar3 != null) {
                                aVar3.postDelayed(new Runnable(f0Var) { // from class: wm4.g0

                                    /* renamed from: d, reason: collision with root package name */
                                    public final /* synthetic */ di5.a f393763d;

                                    {
                                        kotlin.jvm.internal.o.g(f0Var, "function");
                                        this.f393763d = f0Var;
                                    }

                                    @Override // java.lang.Runnable
                                    public final /* synthetic */ void run() {
                                        this.f393763d.invoke();
                                    }
                                }, 100L);
                            } else {
                                com.tencent.mm.sdk.platformtools.m2.e("FinderLive.FallingGiftEffect", "#glThread holy.. where is your threadHandler", null);
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("FinderLive.FallingGiftEffect", "#change ptr=" + jD, null);
                            return;
                        }
                        return;
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLive.FallingGiftEffect", "[change] return. " + m0Var, null);
        }
    }
}
