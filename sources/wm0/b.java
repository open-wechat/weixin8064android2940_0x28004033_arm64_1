package wm0;

import android.content.Context;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraAccessException;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Size;
import android.view.SurfaceHolder;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.PermissionShowDlgEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import tw4.e1;
import v63.g0;
import v63.s;
import v63.t;
import wk5.i0;

/* loaded from: classes13.dex */
public abstract class b implements o {

    /* renamed from: a, reason: collision with root package name */
    public final Context f393499a;

    /* renamed from: b, reason: collision with root package name */
    public final String f393500b;

    /* renamed from: c, reason: collision with root package name */
    public final String f393501c;

    /* renamed from: d, reason: collision with root package name */
    public final int f393502d;

    /* renamed from: e, reason: collision with root package name */
    public final xm0.c f393503e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f393504f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f393505g;

    /* renamed from: h, reason: collision with root package name */
    public a f393506h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f393507i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f393508j;

    /* renamed from: k, reason: collision with root package name */
    public final g0 f393509k;

    /* renamed from: l, reason: collision with root package name */
    public final c f393510l;

    /* renamed from: m, reason: collision with root package name */
    public jn0.c f393511m;

    /* renamed from: n, reason: collision with root package name */
    public SurfaceTexture f393512n;

    /* renamed from: o, reason: collision with root package name */
    public SurfaceHolder f393513o;

    /* renamed from: p, reason: collision with root package name */
    public int f393514p;

    /* renamed from: q, reason: collision with root package name */
    public Size f393515q;

    /* renamed from: r, reason: collision with root package name */
    public Float f393516r;

    /* renamed from: s, reason: collision with root package name */
    public Point f393517s;

    /* renamed from: t, reason: collision with root package name */
    public int f393518t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f393519u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f393520v;

    public b(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f393499a = context;
        this.f393500b = "MicroMsg.BaseCommonCamera";
        this.f393501c = "MicroMsg.MMSightCameraSetting";
        this.f393502d = 2100;
        Looper mainLooper = Looper.getMainLooper();
        kotlin.jvm.internal.o.f(mainLooper, "getMainLooper(...)");
        this.f393503e = new xm0.c(mainLooper, context, this);
        this.f393505g = true;
        this.f393506h = a.f393495d;
        this.f393507i = true;
        this.f393509k = g0.a();
        this.f393510l = c.f393521a;
        this.f393514p = CodecError.DEQUEUEINPUTBUFFER_ILLEGAL;
        this.f393518t = -1;
    }

    public Size C(Point displaySize) {
        String str = this.f393500b;
        kotlin.jvm.internal.o.g(displaySize, "displaySize");
        try {
            boolean zD = D();
            Size[] sizeArrF = F();
            if (sizeArrF == null) {
                m2.e(str, "preview size null!!", null);
                return null;
            }
            s sVarC = t.c(sizeArrF, displaySize, this.f393514p, zD);
            if (sVarC.f379426a == null) {
                m2.e(str, "preview size still null!!", null);
                sVarC = t.h(sizeArrF, new Point(Math.min(displaySize.x, displaySize.y), Math.max(displaySize.x, displaySize.y)), this.f393502d, zD);
            }
            if (sVarC.f379426a == null) {
                m2.j(str, "checkMore start %s", sVarC.toString());
                sVarC.f379426a = sVarC.f379429d;
                sVarC.f379427b = sVarC.f379430e;
                sVarC.f379428c = sVarC.f379431f;
            }
            Point point = sVarC.f379426a;
            Size size = new Size(point.x, point.y);
            m2.j(str, "final set camera preview size: " + size + ", cropSize: " + this.f393517s, null);
            return size;
        } catch (CameraAccessException e16) {
            m2.n(str, e16, "selectNoCropPreviewSize Exception by camera access exception, %s, %s", Looper.myLooper(), e16.getMessage());
            return null;
        } catch (Exception e17) {
            m2.n(str, e17, "selectNoCropPreviewSize Exception, %s, %s", Looper.myLooper(), e17.getMessage());
            return null;
        }
    }

    public abstract boolean D();

    public final Point E() {
        if (this.f393515q == null) {
            return s63.d.f(this.f393499a);
        }
        Size size = this.f393515q;
        kotlin.jvm.internal.o.d(size);
        int width = size.getWidth();
        Size size2 = this.f393515q;
        kotlin.jvm.internal.o.d(size2);
        return new Point(width, size2.getHeight());
    }

    public abstract Size[] F();

    public boolean G() {
        return this.f393506h == a.f393496e;
    }

    public void H() {
        xm0.c cVar = this.f393503e;
        ym0.l lVar = cVar.f424786g;
        if (lVar != null) {
            lVar.b();
        }
        HandlerThread handlerThread = cVar.f424784e;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
    }

    public boolean I(int i16) {
        g0 g0Var = this.f393509k;
        String str = this.f393500b;
        try {
            boolean zD = D();
            Point pointE = E();
            Size[] sizeArrF = F();
            if (sizeArrF == null) {
                m2.e(str, "preview size null!!", null);
                return false;
            }
            s sVarC = t.c(sizeArrF, pointE, i16, zD);
            if (sVarC.f379426a == null) {
                m2.e(str, "preview size still null!!", null);
                sVarC = t.h(sizeArrF, new Point(Math.min(pointE.x, pointE.y), Math.max(pointE.x, pointE.y)), this.f393502d, zD);
            }
            if (sVarC.f379426a == null) {
                m2.j(str, "checkMore start %s", sVarC.toString());
                sVarC.f379426a = sVarC.f379429d;
                sVarC.f379427b = sVarC.f379430e;
                sVarC.f379428c = sVarC.f379431f;
            }
            Point point = sVarC.f379426a;
            Size size = new Size(point.x, point.y);
            g0Var.f379380c = size.getWidth();
            g0Var.f379379b = size.getHeight();
            Point point2 = sVarC.f379428c;
            if (point2 != null) {
                this.f393517s = point2;
            }
            J(size.getWidth(), size.getHeight());
            m2.j(str, "final set camera preview size: " + size + ", cropSize: " + this.f393517s, null);
            return true;
        } catch (CameraAccessException e16) {
            m2.n(str, e16, "selectNoCropPreviewSize Exception by camera access exception, %s, %s", Looper.myLooper(), e16.getMessage());
            return false;
        } catch (Exception e17) {
            m2.n(str, e17, "selectNoCropPreviewSize Exception, %s, %s", Looper.myLooper(), e17.getMessage());
            return false;
        }
    }

    public abstract boolean J(int i16, int i17);

    public final void K() {
        Context context;
        if (this.f393504f || (context = this.f393499a) == null) {
            return;
        }
        if (!i0.n(Build.MANUFACTURER, "meizu", true) || yn.e.d()) {
            PermissionShowDlgEvent permissionShowDlgEvent = new PermissionShowDlgEvent();
            permissionShowDlgEvent.f51962g.f213302a = 2;
            permissionShowDlgEvent.e();
            permissionShowDlgEvent.f51963h.getClass();
            com.tencent.mm.ui.widget.dialog.g0 g0VarI = e1.i(context, R.string.j4f, R.string.f46545yv);
            if (g0VarI != null) {
                g0VarI.setCancelable(false);
                g0VarI.setCanceledOnTouchOutside(false);
                g0VarI.show();
                this.f393504f = true;
            }
        }
    }

    public abstract void L(SurfaceHolder surfaceHolder, boolean z16, int i16);

    public boolean M() {
        SurfaceTexture surfaceTexture = this.f393512n;
        String str = this.f393500b;
        if (surfaceTexture == null && this.f393513o == null) {
            m2.e(str, " do you forget override func startPreview", null);
            return false;
        }
        if (!G()) {
            m2.e(str, " now is cpature image and refuse to switchCamera", null);
            return false;
        }
        release();
        Context context = this.f393499a;
        kotlin.jvm.internal.o.d(context);
        e(context, !this.f393505g);
        m2.j(str, "useCpuCrop : " + this.f393507i + " , resolutionLimit: " + this.f393514p, null);
        SurfaceTexture surfaceTexture2 = this.f393512n;
        if (surfaceTexture2 != null) {
            kotlin.jvm.internal.o.d(surfaceTexture2);
            r(surfaceTexture2, this.f393507i, this.f393516r, this.f393514p);
            return this.f393505g;
        }
        SurfaceHolder surfaceHolder = this.f393513o;
        kotlin.jvm.internal.o.d(surfaceHolder);
        L(surfaceHolder, this.f393507i, this.f393514p);
        return this.f393505g;
    }

    @Override // wm0.o
    public boolean b() {
        return false;
    }

    @Override // wm0.o
    public boolean h(di5.l dataCallback) {
        kotlin.jvm.internal.o.g(dataCallback, "dataCallback");
        return false;
    }
}
