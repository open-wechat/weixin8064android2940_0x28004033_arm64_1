package m83;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PaintFlagsDrawFilter;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.view.Surface;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import k83.h3;
import k83.i3;
import k83.j3;
import k83.k3;
import k83.l3;
import k83.m3;
import k83.n3;
import k83.o3;
import s65.u2;

/* loaded from: classes13.dex */
public abstract class v0 extends RelativeLayout implements b {
    public boolean A;
    public float B;
    public de5.c C;
    public de5.c D;
    public q3 E;
    public volatile boolean F;

    /* renamed from: d */
    public k f303513d;

    /* renamed from: e */
    public int f303514e;

    /* renamed from: f */
    public int f303515f;

    /* renamed from: g */
    public k1 f303516g;

    /* renamed from: h */
    public long f303517h;

    /* renamed from: i */
    public FrameLayout f303518i;

    /* renamed from: m */
    public FrameLayout f303519m;

    /* renamed from: n */
    public FrameLayout f303520n;

    /* renamed from: o */
    public FrameLayout f303521o;

    /* renamed from: p */
    public FrameLayout f303522p;

    /* renamed from: q */
    public c f303523q;

    /* renamed from: r */
    public l0 f303524r;

    /* renamed from: s */
    public j1 f303525s;

    /* renamed from: t */
    public b0 f303526t;

    /* renamed from: u */
    public f1 f303527u;

    /* renamed from: v */
    public q83.g f303528v;

    /* renamed from: w */
    public volatile Surface f303529w;

    /* renamed from: x */
    public boolean f303530x;

    /* renamed from: y */
    public boolean f303531y;

    /* renamed from: z */
    public boolean f303532z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.A = true;
    }

    public final void setBitmapBackgroundRenderTarget(Surface surface) {
        this.f303529w = surface;
    }

    public static /* synthetic */ void u(v0 v0Var, boolean z16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stopScreenProjectSend");
        }
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        v0Var.t(z16);
    }

    @Override // m83.b
    public int a() {
        return 1;
    }

    @Override // m83.b
    public boolean b() {
        return this.f303531y;
    }

    @Override // m83.b
    public boolean d() {
        return this.f303532z;
    }

    public void e(a status, Bundle bundle) {
        b0 b0Var;
        z zVar;
        i83.h hVar;
        i83.g multiTalkEditPhotoWrapper;
        u2 u2Var;
        v65.g gVar;
        b0 b0Var2;
        z zVar2;
        i83.h hVar2;
        i83.g multiTalkEditPhotoWrapper2;
        u2 u2Var2;
        v65.g gVar2;
        Bitmap bitmapN;
        Context context;
        Bitmap bitmapN2;
        Context context2;
        Bitmap bitmapN3;
        Context context3;
        kotlin.jvm.internal.o.g(status, "status");
        m2.o("MicroMsg.MultiTalkScreenProjectorView", "statusChange %s and param is %s", status, bundle);
        boolean z16 = true;
        switch (status.ordinal()) {
            case 0:
                m2.o("MicroMsg.MultiTalkScreenProjectorView", "startScreenProjectSend", new Object[0]);
                r83.g.f343355a.b(2, 1);
                getRenderBitmap();
                e3.sa().a0(101);
                setScreenProjectSending(true);
                break;
            case 1:
                r83.g.f343355a.b(8, 1);
                u(this, false, 1, null);
                break;
            case 2:
                r83.g.f343355a.b(7, 1);
                this.f303531y = true;
                FrameLayout frameLayout = this.f303520n;
                if (frameLayout != null) {
                    frameLayout.setVisibility(4);
                }
                c cVar = this.f303523q;
                if (cVar != null && (hVar = cVar.f303405j) != null && (multiTalkEditPhotoWrapper = hVar.getMultiTalkEditPhotoWrapper()) != null && (u2Var = multiTalkEditPhotoWrapper.f268308m) != null && (gVar = (v65.g) u2Var.getBaseBoardView()) != null) {
                    gVar.setEnableToResponseSlid(true);
                }
                m();
                if ((f() == 90 || f() == 270) && (b0Var = this.f303526t) != null && (zVar = b0Var.f303373g) != null) {
                    zVar.f();
                    break;
                }
                break;
            case 3:
                r83.g.f343355a.b(7, 1);
                c cVar2 = this.f303523q;
                if (cVar2 != null && (hVar2 = cVar2.f303405j) != null && (multiTalkEditPhotoWrapper2 = hVar2.getMultiTalkEditPhotoWrapper()) != null && (u2Var2 = multiTalkEditPhotoWrapper2.f268308m) != null && (gVar2 = (v65.g) u2Var2.getBaseBoardView()) != null) {
                    gVar2.setEnableToResponseSlid(false);
                }
                this.f303531y = false;
                FrameLayout frameLayout2 = this.f303520n;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(0);
                }
                m();
                if ((f() == 90 || f() == 270) && (b0Var2 = this.f303526t) != null && (zVar2 = b0Var2.f303373g) != null) {
                    zVar2.f();
                    break;
                }
                break;
            case 4:
                if (bundle != null) {
                    e3.sa().Q(bundle.getBoolean("mic_mute_status"));
                    break;
                }
                break;
            case 5:
                j();
                break;
            case 6:
                u(this, false, 1, null);
                break;
            case 7:
                if (bundle != null) {
                    ArrayList<String> stringArrayList = bundle.getStringArrayList("avatar_available_speaker");
                    b0 b0Var3 = this.f303526t;
                    if (b0Var3 != null) {
                        kotlin.jvm.internal.o.d(stringArrayList);
                        b0Var3.f(stringArrayList);
                    } else {
                        z16 = false;
                    }
                    this.f303532z = z16;
                    break;
                }
                break;
            case 8:
                this.f303532z = false;
                break;
            case 10:
                if (!this.f303531y && !this.A) {
                    ((rd5.t0) rd5.t0.f344539d).B(new u0(this));
                    break;
                }
                break;
            case 14:
                this.F = false;
                break;
            case 15:
                FrameLayout frameLayout3 = this.f303518i;
                if (frameLayout3 != null) {
                    frameLayout3.setVisibility(8);
                }
                setReadyNotAllowClick(false);
                break;
            case 16:
                View backgroundView = getBackgroundView();
                if (backgroundView != null && (bitmapN = n(backgroundView)) != null && (context = getContext()) != null) {
                    h3 h3Var = new h3(bitmapN, context);
                    i3 i3Var = new i3(context);
                    if (!(context instanceof Activity)) {
                        i3Var.run();
                        break;
                    } else {
                        ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).ma(context, h3Var, i3Var);
                        break;
                    }
                }
                break;
            case 17:
                View backgroundView2 = getBackgroundView();
                if (backgroundView2 != null && (bitmapN2 = n(backgroundView2)) != null && (context2 = getContext()) != null) {
                    j3 j3Var = new j3(bitmapN2, context2);
                    k3 k3Var = new k3(context2);
                    if (!(context2 instanceof Activity)) {
                        k3Var.run();
                        break;
                    } else {
                        ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).ma(context2, j3Var, k3Var);
                        break;
                    }
                }
                break;
            case 18:
                View backgroundView3 = getBackgroundView();
                if (backgroundView3 != null && (bitmapN3 = n(backgroundView3)) != null && (context3 = getContext()) != null) {
                    l3 l3Var = new l3(bitmapN3, context3);
                    m3 m3Var = new m3(context3);
                    if (!(context3 instanceof Activity)) {
                        m3Var.run();
                        break;
                    } else {
                        ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).ma(context3, l3Var, m3Var);
                        break;
                    }
                }
                break;
        }
    }

    @Override // m83.b
    public int f() {
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Object systemService = context.getSystemService("window");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        int rotation = ((WindowManager) systemService).getDefaultDisplay().getRotation();
        if (rotation != 0) {
            if (rotation == 1) {
                return 90;
            }
            if (rotation == 2) {
                return 180;
            }
            if (rotation == 3) {
                return 270;
            }
        }
        return 0;
    }

    public final b0 getAvatarLayout() {
        return this.f303526t;
    }

    public final FrameLayout getAvatarRoot() {
        return this.f303522p;
    }

    public abstract View getBackgroundView();

    public final q83.g getBitmapRenderPrco() {
        return this.f303528v;
    }

    public final FrameLayout getBottomRoot() {
        return this.f303521o;
    }

    public final l0 getBottomUiLayout() {
        return this.f303524r;
    }

    public abstract /* synthetic */ String getCurrentFileMd5();

    @Override // m83.b
    public boolean getCurrentStatus() {
        return this.f303530x;
    }

    public abstract int getLayoutId();

    public final int getMCurrentPageHeight() {
        return this.f303515f;
    }

    public final int getMCurrentPageWidth() {
        return this.f303514e;
    }

    public final float getMCurrentScale() {
        return this.B;
    }

    public final FrameLayout getMEditLayout() {
        return this.f303519m;
    }

    public final FrameLayout getMReadyLayout() {
        return this.f303518i;
    }

    public final k1 getMScreenReportData() {
        return this.f303516g;
    }

    public final long getMStartTimes() {
        return this.f303517h;
    }

    public final c getMultiTalkStrokeContext() {
        return this.f303523q;
    }

    public final j1 getReadyUI() {
        return this.f303525s;
    }

    public final void getRenderBitmap() {
        if (this.C != null) {
            return;
        }
        this.D = ((rd5.t0) rd5.t0.f344539d).d(new o0(this), 1000L, 1000L);
        this.E = new q3("screen_project");
        this.C = ((rd5.t0) rd5.t0.f344539d).d(new n0(this), 0L, 1000 / ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_multitalk_screen_project_fps, 5));
    }

    public final k getScreenFuncConfig() {
        return this.f303513d;
    }

    public final q3 getSendData() {
        return this.E;
    }

    public final FrameLayout getTopRoot() {
        return this.f303520n;
    }

    public final f1 getTopUiLayout() {
        return this.f303527u;
    }

    public void h() {
    }

    public void i() {
    }

    public final void j() {
        i83.h hVar;
        v65.g gVar;
        c cVar = this.f303523q;
        if (cVar == null || (hVar = cVar.f303405j) == null) {
            return;
        }
        i83.g gVar2 = hVar.f268321o;
        gVar2.f268312q = null;
        u2 u2Var = gVar2.f268308m;
        if (u2Var == null || (gVar = (v65.g) u2Var.getBaseBoardView()) == null) {
            return;
        }
        Iterator it = ((qq4.n) gVar.getPresenter()).f339132d.iterator();
        while (it.hasNext()) {
            gk.b bVar = (gk.b) it.next();
            bVar.f247727g = null;
            bVar.d().clear();
        }
        gVar.postInvalidate();
    }

    public void k() {
        q83.g gVar = this.f303528v;
        if (gVar != null) {
            gVar.f333683d.removeCallbacksAndMessages(null);
            gVar.a(new q83.c(gVar));
            HandlerThread handlerThread = gVar.f333684e;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
            Surface surface = gVar.f333688i;
            if (surface != null) {
                surface.release();
            }
            SurfaceTexture surfaceTexture = gVar.f333686g;
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
        }
    }

    public void l() {
        k1 k1Var = this.f303516g;
        if (k1Var != null) {
            long j16 = this.f303517h;
            boolean z16 = x8.f182599a;
            k1Var.f303461b = SystemClock.elapsedRealtime() - j16;
        }
        k1 k1Var2 = null;
        this.f303529w = null;
        k();
        b0 b0Var = this.f303526t;
        if (b0Var != null) {
            b0Var.g();
        }
        setVisibility(8);
        de5.c cVar = this.D;
        if (cVar != null) {
            cVar.cancel(false);
        }
        this.D = null;
        de5.c cVar2 = this.C;
        if (cVar2 != null) {
            cVar2.cancel(false);
        }
        this.C = null;
        FrameLayout frameLayout = this.f303518i;
        if (frameLayout != null) {
            frameLayout.clearAnimation();
        }
        q3 q3Var = this.E;
        if (q3Var != null) {
            q3Var.removeCallbacksAndMessages(null);
        }
        q3 q3Var2 = this.E;
        if (q3Var2 != null) {
            q3Var2.quitSafely();
        }
        this.E = null;
        j1 j1Var = this.f303525s;
        if (j1Var != null) {
            e4 e4Var = j1Var.f303455j;
            e4Var.d();
            TextView textView = j1Var.f303452g;
            if (textView != null) {
                textView.setScaleX(1.0f);
            }
            TextView textView2 = j1Var.f303452g;
            if (textView2 != null) {
                textView2.setScaleY(1.0f);
            }
            j1Var.f303454i = j1Var.f303449d;
            e4Var.quitSafely();
        }
        e3.sa().o().getClass();
        com.tencent.mm.plugin.multitalk.model.v0 v0VarSa = e3.sa();
        if (v0VarSa != null) {
            v0VarSa.a0(104);
        }
        k1 k1Var3 = this.f303516g;
        if (k1Var3 != null) {
            String str = k1Var3.f303466g;
            long j17 = k1Var3.f303467h;
            String str2 = k1Var3.f303468i;
            int i16 = k1Var3.f303460a;
            long j18 = k1Var3.f303461b;
            int i17 = k1Var3.f303469j;
            long j19 = k1Var3.f303462c;
            long j26 = k1Var3.f303463d;
            long j27 = k1Var3.f303464e;
            int i18 = k1Var3.f303465f;
            m2.j("MicroMsg.ScreenProjectReportHelper", "reportScreenProjectDone,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", str, Long.valueOf(j17), str2, Integer.valueOf(i16), Long.valueOf(j18), Integer.valueOf(i17), Long.valueOf(j19), Long.valueOf(j26), Long.valueOf(j27), Integer.valueOf(i18));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(21350, str, Long.valueOf(j17), str2, Integer.valueOf(i16), Long.valueOf(j18), Integer.valueOf(i17), Long.valueOf(j19), Long.valueOf(j26), Long.valueOf(j27), Integer.valueOf(i18));
            k1Var2 = null;
        }
        this.f303516g = k1Var2;
    }

    public final void m() {
        c cVar = this.f303523q;
        if (cVar != null) {
            boolean z16 = cVar.f303407l;
            i83.h hVar = cVar.f303405j;
            if (z16) {
                if (hVar != null) {
                    hVar.setVisibility(0);
                }
                if (hVar != null) {
                    hVar.f268320n.onClick(null);
                }
                cVar.f303407l = false;
                return;
            }
            if (hVar != null) {
                hVar.f268320n.onClick(null);
            }
            if (hVar != null) {
                hVar.setVisibility(0);
            }
            cVar.f303407l = true;
        }
    }

    public final Bitmap n(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        int measuredWidth = view.getMeasuredWidth() - (view.getMeasuredWidth() % 4);
        int measuredHeight = view.getMeasuredHeight() - (view.getMeasuredHeight() % 4);
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            return null;
        }
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(measuredHeight));
        arrayList.add(Integer.valueOf(measuredWidth));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectRootView", "getBitmapShot", "(Landroid/view/View;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectRootView", "getBitmapShot", "(Landroid/view/View;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (bitmapCreateBitmap.isRecycled()) {
            return null;
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawPaint(new Paint());
        canvas.setDrawFilter(new PaintFlagsDrawFilter(0, 3));
        view.draw(canvas);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
        k1 k1Var = this.f303516g;
        if (k1Var != null) {
            k1Var.f303464e = (k1Var.f303464e + jElapsedRealtime2) / 2;
        }
        long jElapsedRealtime3 = SystemClock.elapsedRealtime();
        c cVar = this.f303523q;
        if (cVar != null) {
            cVar.a(canvas);
        }
        long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime3;
        k1 k1Var2 = this.f303516g;
        if (k1Var2 != null) {
            k1Var2.f303463d = (k1Var2.f303463d + jElapsedRealtime4) / 2;
        }
        if (measuredWidth <= measuredHeight) {
            return bitmapCreateBitmap;
        }
        Bitmap bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(bitmapCreateBitmap, 90.0f);
        kotlin.jvm.internal.o.f(bitmapS0, "rotate(...)");
        return bitmapS0;
    }

    public final void o() {
        Resources resources;
        if (!this.f303530x) {
            e3.sa().h();
            return;
        }
        Context context = getContext();
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        Resources resources2 = getContext().getResources();
        Integer numValueOf = null;
        aVar.f198335s = resources2 != null ? resources2.getString(R.string.ibt) : null;
        aVar.f198338v = c05.b.a(context).getString(R.string.ibs);
        aVar.E = new p0(this);
        Context context2 = getContext();
        if (context2 != null && (resources = context2.getResources()) != null) {
            numValueOf = Integer.valueOf(resources.getColor(R.color.ac));
        }
        kotlin.jvm.internal.o.d(numValueOf);
        aVar.W = numValueOf.intValue();
        aVar.f198339w = c05.b.a(context).getString(R.string.sg);
        aVar.F = q0.f303494d;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        g0Var.show();
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0329  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void p() {
        /*
            Method dump skipped, instructions count: 858
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: m83.v0.p():void");
    }

    public int q() {
        FrameLayout frameLayout = this.f303520n;
        int i16 = frameLayout != null && frameLayout.getVisibility() == 0 ? 4 : false ? 4 : 0;
        FrameLayout frameLayout2 = this.f303520n;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(i16);
        }
        FrameLayout frameLayout3 = this.f303521o;
        if (frameLayout3 != null) {
            frameLayout3.setVisibility(i16);
        }
        FrameLayout frameLayout4 = this.f303518i;
        if (frameLayout4 != null) {
            frameLayout4.setVisibility(i16);
        }
        return i16;
    }

    public void r(boolean z16) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator startDelay;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        FrameLayout frameLayout;
        View view;
        boolean z17 = x8.f182599a;
        this.f303517h = SystemClock.elapsedRealtime();
        FrameLayout frameLayout2 = this.f303519m;
        if (frameLayout2 != null) {
            frameLayout2.setVisibility(z16 ? 0 : 8);
        }
        l0 l0Var = this.f303524r;
        if (l0Var != null && (view = l0Var.f303474d) != null) {
            int i16 = z16 ? 0 : 8;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectBottomUI", "showReaderContent", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/projector/ScreenProjectBottomUI", "showReaderContent", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        c cVar = this.f303523q;
        if (cVar != null && (frameLayout = this.f303519m) != null) {
            frameLayout.addView(cVar.f303397b);
        }
        FrameLayout frameLayout3 = this.f303518i;
        if (frameLayout3 != null) {
            frameLayout3.setVisibility(0);
        }
        FrameLayout frameLayout4 = this.f303518i;
        if (frameLayout4 != null) {
            frameLayout4.clearAnimation();
        }
        FrameLayout frameLayout5 = this.f303518i;
        if (frameLayout5 == null || (viewPropertyAnimatorAnimate = frameLayout5.animate()) == null || (startDelay = viewPropertyAnimatorAnimate.setStartDelay(3000L)) == null || (duration = startDelay.setDuration(150L)) == null || (viewPropertyAnimatorAlpha = duration.alpha(0.0f)) == null) {
            return;
        }
        viewPropertyAnimatorAlpha.start();
    }

    public final void s(boolean z16) {
        FrameLayout frameLayout;
        c cVar = this.f303523q;
        if (cVar != null && (frameLayout = cVar.f303397b) != null) {
            frameLayout.setVisibility(0);
        }
        if (this.f303530x || this.A) {
            return;
        }
        b.c(this, a.f303347d, null, 2, null);
        f1 f1Var = this.f303527u;
        if (f1Var != null) {
            View view = f1Var.f303421d;
            Context context = f1Var.f303418a;
            if (view != null) {
                view.setBackground(gk.e(context, R.drawable.aft, Color.parseColor("#FA5151")));
            }
            n3 n3Var = o3.f287539e;
            if (n3Var.a(context) == 90 || n3Var.a(context) == 270) {
                TextView textView = f1Var.f303422e;
                if (textView != null) {
                    textView.setText(R.string.ibs);
                    return;
                }
                return;
            }
            TextView textView2 = f1Var.f303422e;
            if (textView2 != null) {
                textView2.setText(R.string.ibl);
            }
        }
    }

    public final void setAvatarLayout(b0 b0Var) {
        this.f303526t = b0Var;
    }

    public final void setAvatarLayoutOn(boolean z16) {
        this.f303532z = z16;
    }

    public final void setAvatarRoot(FrameLayout frameLayout) {
        this.f303522p = frameLayout;
    }

    public final void setBitmapRenderPrco(q83.g gVar) {
        this.f303528v = gVar;
    }

    public final void setBottomRoot(FrameLayout frameLayout) {
        this.f303521o = frameLayout;
    }

    public final void setBottomUiLayout(l0 l0Var) {
        this.f303524r = l0Var;
    }

    public final void setDoodleLayoutOn(boolean z16) {
        this.f303531y = z16;
    }

    public final void setLockGenerateBitmap(boolean z16) {
        this.F = z16;
    }

    public final void setMCurrentPageHeight(int i16) {
        this.f303515f = i16;
    }

    public final void setMCurrentPageWidth(int i16) {
        this.f303514e = i16;
    }

    public final void setMCurrentScale(float f16) {
        this.B = f16;
    }

    public final void setMEditLayout(FrameLayout frameLayout) {
        this.f303519m = frameLayout;
    }

    public final void setMReadyLayout(FrameLayout frameLayout) {
        this.f303518i = frameLayout;
    }

    public final void setMScreenReportData(k1 k1Var) {
        this.f303516g = k1Var;
    }

    public final void setMStartTimes(long j16) {
        this.f303517h = j16;
    }

    public final void setMultiTalkStrokeContext(c cVar) {
        this.f303523q = cVar;
    }

    public final void setReadyNotAllowClick(boolean z16) {
        this.A = z16;
        c cVar = this.f303523q;
        if (cVar != null) {
            boolean z17 = !z16;
            i83.h hVar = cVar.f303405j;
            if (hVar != null) {
                hVar.setDrawingEnable(z17);
            }
        }
        l0 l0Var = this.f303524r;
        if (l0Var != null) {
            l0Var.f303483m = !z16;
        }
    }

    public final void setReadyUI(j1 j1Var) {
        this.f303525s = j1Var;
    }

    public final void setScreenFuncConfig(k kVar) {
        this.f303513d = kVar;
    }

    public final void setScreenProjectSending(boolean z16) {
        this.f303530x = z16;
        e3.sa().f141358m = z16;
    }

    public final void setSendData(q3 q3Var) {
        this.E = q3Var;
    }

    public final void setTopRoot(FrameLayout frameLayout) {
        this.f303520n = frameLayout;
    }

    public final void setTopUiLayout(f1 f1Var) {
        this.f303527u = f1Var;
    }

    public final void t(boolean z16) {
        setScreenProjectSending(false);
        q3 q3Var = this.E;
        if (q3Var != null) {
            q3Var.removeCallbacksAndMessages(null);
        }
        q3 q3Var2 = this.E;
        if (q3Var2 != null) {
            q3Var2.quitSafely();
        }
        this.E = null;
        de5.c cVar = this.C;
        if (cVar != null) {
            cVar.cancel(false);
        }
        this.C = null;
        de5.c cVar2 = this.D;
        if (cVar2 != null) {
            cVar2.cancel(false);
        }
        this.D = null;
        if (z16) {
            e3.sa().a0(102);
        } else {
            e3.sa().a0(104);
        }
        e3.sa().h();
    }
}
