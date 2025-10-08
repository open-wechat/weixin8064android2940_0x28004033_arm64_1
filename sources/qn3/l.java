package qn3;

import an3.j0;
import android.content.Context;
import android.content.res.Configuration;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.scanner.box.ScanOCRDialogBackgroundOpView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.WxImageView;
import rg0.j1;
import tw4.e0;
import tw4.e1;
import tw4.f0;

/* loaded from: classes14.dex */
public final class l implements ym3.c, r {

    /* renamed from: a */
    public final Context f338235a;

    /* renamed from: b */
    public final int f338236b;

    /* renamed from: c */
    public xm3.l f338237c;

    /* renamed from: d */
    public View f338238d;

    /* renamed from: e */
    public View f338239e;

    /* renamed from: f */
    public ym3.a f338240f;

    /* renamed from: g */
    public long f338241g;

    /* renamed from: h */
    public boolean f338242h;

    /* renamed from: i */
    public ym3.e f338243i;

    /* renamed from: j */
    public final m f338244j;

    /* renamed from: k */
    public final p f338245k;

    /* renamed from: l */
    public final w f338246l;

    /* renamed from: m */
    public j0 f338247m;

    /* renamed from: n */
    public final an3.v f338248n;

    /* renamed from: o */
    public an3.q f338249o;

    /* renamed from: p */
    public final g f338250p;

    /* renamed from: q */
    public final e0 f338251q;

    /* renamed from: r */
    public boolean f338252r;

    /* renamed from: s */
    public final i f338253s;

    public l(Context context, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f338244j = new n();
        this.f338246l = new w(this);
        this.f338248n = new h(this);
        this.f338250p = new g(this);
        this.f338251q = new j(this);
        this.f338253s = new i(this);
        this.f338235a = context;
        this.f338236b = i16;
        this.f338245k = new p(context, this);
    }

    public void a(View view) {
        this.f338238d = view;
        if (view instanceof WxImageView) {
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.ui.base.WxImageView");
            ((WxImageView) view).setOnDoubleTapListener(new f(this));
        }
        KeyEvent.Callback callback = this.f338238d;
        if (callback instanceof f0) {
            kotlin.jvm.internal.o.e(callback, "null cannot be cast to non-null type com.tencent.mm.ui.base.IZoomableImageView");
            ((f0) callback).setOnZoomScaleChangedListener(this.f338251q);
        }
    }

    public boolean b(long j16) {
        boolean z16;
        m mVar;
        m2.j("MicroMsg.ImageGalleryImageOCRHelper", "cancelImageOCR sessionId: %s, uploadFinish: %s", Long.valueOf(j16), Boolean.valueOf(this.f338242h));
        boolean zIsShowing = false;
        if (j16 == 0 || this.f338242h) {
            z16 = false;
        } else {
            ((bo3.p) ((xm3.j) n0.c(xm3.j.class))).da().a(j16);
            z16 = true;
        }
        j0 j0Var = this.f338247m;
        if (j0Var != null && j0Var.w()) {
            j0 j0Var2 = this.f338247m;
            kotlin.jvm.internal.o.d(j0Var2);
            zIsShowing = j0Var2.isShowing();
            m2.j("MicroMsg.ImageGalleryImageOCRHelper", "cancelImageOCR dismiss dialog handled: %s", Boolean.valueOf(zIsShowing));
            j0 j0Var3 = this.f338247m;
            kotlin.jvm.internal.o.d(j0Var3);
            j0Var3.dismiss();
            z16 = true;
        }
        if (z16 && (mVar = this.f338244j) != null) {
            n nVar = (n) mVar;
            if (nVar.f338254a == j16 && !nVar.f338255b) {
                nVar.f338255b = true;
                g0.INSTANCE.c(21699, String.valueOf(j16), 1, -1);
            }
        }
        return zIsShowing;
    }

    public boolean c() {
        j0 j0Var = this.f338247m;
        if (j0Var != null) {
            kotlin.jvm.internal.o.d(j0Var);
            if (j0Var.isShowing()) {
                return true;
            }
        }
        return false;
    }

    public void d(Configuration configuration) {
        j0 j0Var = this.f338247m;
        if (j0Var != null) {
            kotlin.jvm.internal.o.d(j0Var);
            if (j0Var.w()) {
                p pVar = this.f338245k;
                if (pVar != null) {
                    if (configuration != null && configuration.orientation == 2) {
                        pVar.n(false);
                        int i16 = pVar.f338271t;
                        if (i16 == 1) {
                            KeyEvent.Callback callback = pVar.f338261g;
                            if (callback instanceof f0) {
                                kotlin.jvm.internal.o.e(callback, "null cannot be cast to non-null type com.tencent.mm.ui.base.IZoomableImageView");
                                ((f0) callback).f();
                            }
                            pVar.i(-1, -1);
                        } else if (i16 == 2) {
                            pVar.i(-1, -1);
                        }
                        if (pVar.f338261g instanceof f0) {
                            pVar.m(true);
                            KeyEvent.Callback callback2 = pVar.f338261g;
                            kotlin.jvm.internal.o.e(callback2, "null cannot be cast to non-null type com.tencent.mm.ui.base.IZoomableImageView");
                            ((f0) callback2).i();
                            return;
                        }
                        return;
                    }
                    if (configuration != null && configuration.orientation == 1) {
                        int i17 = pVar.f338271t;
                        if (i17 == 1) {
                            pVar.o();
                            pVar.g();
                            pVar.n(true);
                            pVar.i(pVar.k(), pVar.j());
                        } else if (i17 == 2) {
                            pVar.n(false);
                            pVar.i(-1, -1);
                        }
                        if (pVar.f338261g instanceof f0) {
                            pVar.m(true);
                            KeyEvent.Callback callback3 = pVar.f338261g;
                            kotlin.jvm.internal.o.e(callback3, "null cannot be cast to non-null type com.tencent.mm.ui.base.IZoomableImageView");
                            ((f0) callback3).i();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
        View view = this.f338239e;
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -1;
            layoutParams.height = -1;
        } else {
            layoutParams = null;
        }
        view.setLayoutParams(layoutParams);
    }

    public boolean e(MotionEvent motionEvent) {
        j0 j0Var;
        if (motionEvent != null && (j0Var = this.f338247m) != null) {
            kotlin.jvm.internal.o.d(j0Var);
            if (j0Var.isShowing() && (this.f338238d instanceof f0)) {
                this.f338246l.c(tw4.s.b(motionEvent, 0), tw4.s.c(motionEvent, 0));
                return true;
            }
        }
        return false;
    }

    public final void f(int i16, int i17) {
        m2.e("MicroMsg.ImageGalleryImageOCRHelper", "onError errType: " + i16 + ", errCode: " + i17, null);
        ym3.e eVar = this.f338243i;
        if (eVar != null) {
            eVar.onError(i16, i17);
        }
        m mVar = this.f338244j;
        if (mVar != null) {
            n nVar = (n) mVar;
            if (i17 == 202) {
                g0.INSTANCE.c(21699, String.valueOf(nVar.f338254a), 7, -1);
            } else if (i16 == 4) {
                g0.INSTANCE.c(21699, String.valueOf(nVar.f338254a), 6, -1);
            } else if (i17 == 301 || i17 == 201) {
                g0.INSTANCE.c(21699, String.valueOf(nVar.f338254a), 6, -1);
            } else if (i16 == 3) {
                g0.INSTANCE.c(21699, String.valueOf(nVar.f338254a), 8, -1);
            } else {
                g0.INSTANCE.c(21699, String.valueOf(nVar.f338254a), 99, -1);
            }
        }
        boolean z16 = j1.d().o() == 6 || j1.d().o() == 4;
        Context context = this.f338235a;
        if (!z16) {
            String string = context.getString(R.string.i_7);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            h(string);
            return;
        }
        boolean z17 = i17 == 101 || i17 == 102 || i17 == 999;
        if (i16 == 4) {
            if (z17) {
                String string2 = context.getString(R.string.i_6);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                h(string2);
                return;
            } else {
                String string3 = context.getString(R.string.i_8);
                kotlin.jvm.internal.o.f(string3, "getString(...)");
                h(string3);
                return;
            }
        }
        if (i16 == 3 && z17) {
            String string4 = context.getString(R.string.i_6);
            kotlin.jvm.internal.o.f(string4, "getString(...)");
            h(string4);
        } else {
            String string5 = context.getString(R.string.i_7);
            kotlin.jvm.internal.o.f(string5, "getString(...)");
            h(string5);
        }
    }

    public void g() {
        p pVar = this.f338245k;
        if (pVar != null) {
            pVar.f338273v = false;
        }
        w wVar = this.f338246l;
        wVar.f338288f = 0.0f;
        wVar.f338287e = 0;
        wVar.f338289g = 0;
        an3.q qVar = this.f338249o;
        if (qVar != null) {
            ((ScanOCRDialogBackgroundOpView) qVar).f149379d = null;
        }
        this.f338249o = null;
        this.f338247m = null;
        View view = this.f338238d;
        if (view instanceof WxImageView) {
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.ui.base.WxImageView");
            ((WxImageView) view).setOnDoubleTapListener(null);
        }
        KeyEvent.Callback callback = this.f338238d;
        if (callback instanceof f0) {
            kotlin.jvm.internal.o.e(callback, "null cannot be cast to non-null type com.tencent.mm.ui.base.IZoomableImageView");
            ((f0) callback).setOnZoomScaleChangedListener(null);
        }
        this.f338238d = null;
        if (this.f338241g != 0) {
            xm3.j jVar = (xm3.j) n0.c(xm3.j.class);
            ((bo3.p) jVar).da().a(this.f338241g);
            this.f338241g = 0L;
        }
        try {
            d.f338225b.clear();
        } catch (Throwable th6) {
            m2.n("MicroMsg.BizImageOCRManager", th6, "clearOCRResult exception", new Object[0]);
        }
    }

    public final void h(String str) {
        Context context = this.f338235a;
        e1.D(context, str, "", context.getResources().getString(R.string.vj), false, null);
    }

    public long i(xm3.o oVar, xm3.l lVar, ym3.e eVar) {
        if (oVar == null) {
            return 0L;
        }
        this.f338242h = false;
        this.f338237c = lVar;
        this.f338243i = eVar;
        long j16 = oVar.f425340a;
        this.f338241g = j16;
        if (eVar != null) {
            eVar.c(j16);
        }
        m mVar = this.f338244j;
        if (mVar != null) {
            n nVar = (n) mVar;
            nVar.f338254a = this.f338241g;
            nVar.f338255b = false;
        }
        if (!(j1.d().o() == 6 || j1.d().o() == 4)) {
            f(3, 301);
            return 0L;
        }
        KeyEvent.Callback callback = this.f338238d;
        w wVar = this.f338246l;
        if (callback != null) {
            wVar.f338290h = 0.01f;
            wVar.f338291i = 0.01f;
            f0 f0Var = callback instanceof f0 ? (f0) callback : null;
            if (f0Var != null) {
                wVar.f338284b = new z(f0Var);
            }
        }
        ym3.a aVar = this.f338240f;
        if (aVar != null) {
            wVar.f338284b = aVar;
            wVar.f338287e = 1;
            wVar.f338290h = 0.0f;
            wVar.f338291i = 0.0f;
            wVar.d();
            aVar.d(new t(wVar));
        }
        wVar.f338285c = mVar;
        KeyEvent.Callback callback2 = this.f338238d;
        if (callback2 instanceof f0) {
            kotlin.jvm.internal.o.e(callback2, "null cannot be cast to non-null type com.tencent.mm.ui.base.IZoomableImageView");
            ((f0) callback2).i();
        }
        xm3.j jVar = (xm3.j) n0.c(xm3.j.class);
        k kVar = new k(this, oVar);
        bo3.p pVar = (bo3.p) jVar;
        pVar.getClass();
        oVar.f425341b = 3;
        if (oVar.f425340a == 0) {
            oVar.f425340a = System.currentTimeMillis();
        }
        pVar.da().e(oVar.f425340a, oVar, new bo3.n(kVar));
        long j17 = oVar.f425340a;
        this.f338241g = j17;
        m2.j("MicroMsg.ImageGalleryImageOCRHelper", "startImageOCR uploadSessionId: %s, scene: %s", Long.valueOf(j17), Integer.valueOf(this.f338236b));
        return this.f338241g;
    }
}
