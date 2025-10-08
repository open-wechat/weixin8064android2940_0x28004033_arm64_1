package to;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import com.tencent.mm.danmaku.render.NativeDanmakuView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Formatter;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes14.dex */
public class j implements wo.h, View.OnTouchListener {
    public static Paint U;
    public static int V;
    public static final StringBuilder Y;
    public static final Formatter Z;

    /* renamed from: p0 */
    public static final Handler f366063p0;
    public int A;
    public long B;
    public long C;
    public String D;
    public long E;
    public long F;
    public vo.d G;

    /* renamed from: J */
    public final a f366064J;
    public o K;
    public w L;
    public int M;
    public i N;

    /* renamed from: d */
    public final String f366065d;

    /* renamed from: f */
    public volatile boolean f366067f;

    /* renamed from: g */
    public volatile boolean f366068g;

    /* renamed from: h */
    public final wo.i f366069h;

    /* renamed from: i */
    public final l f366070i;

    /* renamed from: m */
    public final m f366071m;

    /* renamed from: n */
    public final b f366072n;

    /* renamed from: o */
    public final t f366073o;

    /* renamed from: p */
    public final xo.i f366074p;

    /* renamed from: q */
    public final xo.e f366075q;

    /* renamed from: r */
    public long f366076r;

    /* renamed from: s */
    public long f366077s;

    /* renamed from: t */
    public boolean f366078t;

    /* renamed from: v */
    public long f366080v;

    /* renamed from: w */
    public long f366081w;

    /* renamed from: x */
    public long f366082x;

    /* renamed from: y */
    public int f366083y;

    /* renamed from: z */
    public int f366084z;
    public static final DecimalFormat S = new DecimalFormat("00.00");
    public static final DecimalFormat T = new DecimalFormat("00");
    public static final SimpleDateFormat W = new SimpleDateFormat("yy\u5e74M\u6708d\u65e5 hh:mm:ss");
    public static final Date X = new Date();

    /* renamed from: e */
    public volatile boolean f366066e = true;

    /* renamed from: u */
    public volatile boolean f366079u = true;
    public final Queue H = new LinkedBlockingDeque();
    public final List I = new LinkedList();
    public uo.e P = null;
    public Paint Q = null;
    public boolean R = false;

    static {
        StringBuilder sb6 = new StringBuilder();
        Y = sb6;
        Z = new Formatter(sb6, Locale.getDefault());
        new Paint().setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        f366063p0 = new h(Looper.getMainLooper());
    }

    public j(View view, vo.d dVar) {
        boolean z16;
        boolean z17;
        this.f366065d = "";
        this.M = 0;
        this.G = dVar;
        String str = dVar.f385238i + "_DanmakuController";
        this.f366065d = str;
        vo.a aVar = dVar.f385237h;
        if (aVar != null) {
            z16 = aVar.f385212l;
            z17 = aVar.f385214n;
        } else {
            z16 = false;
            z17 = false;
        }
        wo.i lVar = view instanceof SurfaceView ? new wo.l((SurfaceView) view, this, z17) : view instanceof TextureView ? new wo.m((TextureView) view, z16) : view instanceof NativeDanmakuView ? new wo.k((NativeDanmakuView) view) : null;
        this.f366069h = lVar;
        if (lVar == null) {
            throw new RuntimeException("root view not a IDanmakuView");
        }
        lVar.a(this);
        lVar.setOnTouchListener(this);
        xo.i iVar = new xo.i();
        this.f366074p = iVar;
        xo.e eVar = new xo.e();
        this.f366075q = eVar;
        b bVar = new b();
        this.f366072n = bVar;
        this.f366073o = new t(dVar);
        n nVar = new n();
        this.f366070i = new l(iVar, nVar);
        this.f366064J = new x(dVar, bVar, nVar, iVar, eVar);
        this.f366071m = new m(dVar);
        w wVar = new w(this);
        this.L = wVar;
        if (lVar instanceof wo.k) {
            wVar.f366108e = 1;
        } else {
            vo.a aVar2 = dVar.f385237h;
            if (aVar2 != null) {
                wVar.f366108e = aVar2.f385209i;
            }
        }
        if (aVar == null || !aVar.f385215o) {
            if (lVar instanceof wo.k) {
                this.M = 0;
            } else {
                this.M = 1;
            }
            m2.j(str, "initUpdateMethod mUpdateMethod:" + this.M, null);
        } else {
            this.M = 0;
        }
        if (this.M == 0) {
            this.N = new i(this, null);
        }
    }

    public static String g(long j16) {
        if (j16 >= 86400000) {
            Date date = X;
            date.setTime(j16);
            return W.format(date);
        }
        long j17 = j16 / 1000;
        long j18 = j17 % 60;
        long j19 = (j17 / 60) % 60;
        long j26 = j17 / 3600;
        if (j18 < 0) {
            j18 = 0;
        }
        if (j19 < 0) {
            j19 = 0;
        }
        if (j26 < 0) {
            j26 = 0;
        }
        Y.setLength(0);
        Formatter formatter = Z;
        return j26 > 0 ? formatter.format("%d:%02d:%02d", Long.valueOf(j26), Long.valueOf(j19), Long.valueOf(j18)).toString() : formatter.format("%02d:%02d", Long.valueOf(j19), Long.valueOf(j18)).toString();
    }

    public boolean a(Point point, int i16) {
        point.y = (int) (point.y - this.f366069h.b());
        xo.m mVar = new xo.m(this.f366075q.f425669a, point, i16);
        if (m2.g() <= 0) {
            mVar.toString();
        }
        ((LinkedBlockingDeque) this.H).add(mVar);
        boolean z16 = false;
        if (this.L.f366108e == 1) {
            return h();
        }
        try {
            if (this.f366064J.d(mVar) != null) {
                z16 = true;
            }
        } catch (Exception e16) {
            m2.e(this.f366065d, "addClickPoint:" + e16, null);
        }
        this.L.b(10);
        return z16;
    }

    public final boolean b(uo.a aVar, xo.m mVar) {
        if (aVar == null) {
            this.K.b(false);
            return false;
        }
        uo.f fVar = (uo.f) aVar;
        float f16 = fVar.A + vo.d.d().f385245e;
        float f17 = fVar.B + vo.d.d().f385244d;
        mVar.f425686d = f16;
        mVar.f425687e = f17;
        xo.d dVarG = aVar.g(mVar);
        if (!((this.f366068g && !this.f366066e) && dVarG.f425668a != -1)) {
            this.K.b(false);
            return false;
        }
        this.K.b(true);
        dVarG.getClass();
        this.K.a(aVar, mVar, dVarG);
        return true;
    }

    public final void c() {
        Canvas canvasLockCanvas;
        StringBuilder sb6;
        wo.i iVar = this.f366069h;
        try {
            canvasLockCanvas = iVar.lockCanvas();
        } catch (Throwable th6) {
            th = th6;
            canvasLockCanvas = null;
        }
        try {
            StringBuilder sb7 = new StringBuilder("clearDrawing lockCanvas ");
            sb7.append(canvasLockCanvas == null ? "null" : Integer.valueOf(canvasLockCanvas.hashCode()));
            m2.j("surface_lock", sb7.toString(), null);
            if (canvasLockCanvas != null) {
                canvasLockCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
            }
            if (canvasLockCanvas != null) {
                try {
                    iVar.unlockCanvasAndPost(canvasLockCanvas);
                    m2.j("surface_lock", "clearDrawing unlockCanvas " + canvasLockCanvas.hashCode(), null);
                } catch (Throwable th7) {
                    th = th7;
                    sb6 = new StringBuilder("clearDrawing unlockCanvasAndPost exception: ");
                    sb6.append(canvasLockCanvas.hashCode());
                    sb6.append(th);
                    m2.e("surface_lock", sb6.toString(), null);
                }
            }
        } catch (Throwable th8) {
            th = th8;
            try {
                m2.e("surface_lock", "clearDrawing lockCanvas exception: " + canvasLockCanvas.hashCode() + th, null);
                try {
                    iVar.unlockCanvasAndPost(canvasLockCanvas);
                    m2.j("surface_lock", "clearDrawing unlockCanvas " + canvasLockCanvas.hashCode(), null);
                } catch (Throwable th9) {
                    th = th9;
                    sb6 = new StringBuilder("clearDrawing unlockCanvasAndPost exception: ");
                    sb6.append(canvasLockCanvas.hashCode());
                    sb6.append(th);
                    m2.e("surface_lock", sb6.toString(), null);
                }
            } catch (Throwable th10) {
                if (canvasLockCanvas != null) {
                    try {
                        iVar.unlockCanvasAndPost(canvasLockCanvas);
                        m2.j("surface_lock", "clearDrawing unlockCanvas " + canvasLockCanvas.hashCode(), null);
                    } catch (Throwable th11) {
                        m2.e("surface_lock", "clearDrawing unlockCanvasAndPost exception: " + canvasLockCanvas.hashCode() + th11, null);
                    }
                }
                throw th10;
            }
        }
    }

    public final boolean d() {
        boolean z16;
        Canvas canvasLockCanvas;
        StringBuilder sb6;
        x xVar = (x) this.f366064J;
        int size = ((ArrayList) xVar.f366114n).size();
        int i16 = 0;
        while (true) {
            if (i16 >= size) {
                z16 = false;
                break;
            }
            if (((List) ((ArrayList) xVar.f366114n).get(i16)).size() > 0) {
                z16 = true;
                break;
            }
            i16++;
        }
        if (!z16) {
            if (this.R) {
                c();
            }
            this.R = false;
            return true;
        }
        this.R = true;
        try {
            canvasLockCanvas = this.f366069h.lockCanvas();
        } catch (Throwable th6) {
            m2.e("surface_lock", "draw exception " + ((Object) "null") + th6, null);
            canvasLockCanvas = null;
        }
        if (canvasLockCanvas != null) {
            try {
                if (this.f366068g) {
                    canvasLockCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
                    this.f366064J.b(canvasLockCanvas, this.f366074p.f425675a, this.f366069h.getView());
                    f(canvasLockCanvas);
                    e(canvasLockCanvas);
                }
                try {
                    p(canvasLockCanvas);
                } catch (Throwable th7) {
                    th = th7;
                    sb6 = new StringBuilder("unlockCanvas exception ");
                    sb6.append(canvasLockCanvas.hashCode());
                    sb6.append(th);
                    m2.e("surface_lock", sb6.toString(), null);
                    return true;
                }
            } catch (Throwable th8) {
                try {
                    m2.e("surface_lock", "draw exception " + Integer.valueOf(canvasLockCanvas.hashCode()) + th8, null);
                    try {
                        p(canvasLockCanvas);
                    } catch (Throwable th9) {
                        th = th9;
                        sb6 = new StringBuilder("unlockCanvas exception ");
                        sb6.append(canvasLockCanvas.hashCode());
                        sb6.append(th);
                        m2.e("surface_lock", sb6.toString(), null);
                        return true;
                    }
                } catch (Throwable th10) {
                    try {
                        p(canvasLockCanvas);
                    } catch (Throwable th11) {
                        m2.e("surface_lock", "unlockCanvas exception " + canvasLockCanvas.hashCode() + th11, null);
                    }
                    throw th10;
                }
            }
        } else if (this.f366068g) {
            this.f366064J.b(null, this.f366074p.f425675a, this.f366069h.getView());
        }
        return true;
    }

    public final void e(Canvas canvas) {
        if (m2.g() <= 1) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long j16 = jUptimeMillis - this.f366080v;
            this.f366083y++;
            this.A = (int) (this.A + j16);
            if (j16 > 17) {
                this.f366084z++;
                if (m2.g() <= 0) {
                    m2.s(this.f366065d, "a draw block:" + j16, null);
                }
            }
            l lVar = this.f366070i;
            uo.a aVar = (uo.a) lVar.f366086b.f425679a.f425677b.f425676a;
            if (this.f366083y % 60 != 1) {
                String str = z.f182616a;
            } else {
                this.C = Math.max(this.C, this.f366081w - this.f366080v);
                this.B = Math.max(this.B, this.f366082x - this.f366081w);
                StringBuilder sb6 = new StringBuilder();
                sb6.append(m2.g());
                sb6.append(",t:");
                sb6.append(g(SystemClock.uptimeMillis()));
                sb6.append(",f:");
                long j17 = this.f366075q.f425670b;
                if (j17 == 0) {
                    j17 = 1;
                }
                sb6.append(1000 / j17);
                sb6.append(",ds:");
                sb6.append(this.f366064J.f366046a);
                sb6.append(",ts:");
                sb6.append(lVar.f366086b.f425682d);
                sb6.append(",mt:");
                DecimalFormat decimalFormat = T;
                sb6.append(decimalFormat.format(this.f366081w - this.f366080v));
                sb6.append(",lt:");
                sb6.append(decimalFormat.format(this.f366082x - this.f366081w));
                sb6.append(",dt:");
                sb6.append(decimalFormat.format(jUptimeMillis - this.f366082x));
                sb6.append(",tt:");
                sb6.append(decimalFormat.format(j16));
                sb6.append(",jc:");
                sb6.append(this.f366084z);
                sb6.append(",mlt:");
                sb6.append(this.B);
                sb6.append(",mmt:");
                sb6.append(this.C);
                sb6.append(",jp:");
                DecimalFormat decimalFormat2 = S;
                sb6.append(decimalFormat2.format((this.f366084z * 100.0f) / this.f366083y));
                sb6.append("%,at:");
                sb6.append(decimalFormat2.format(this.A / this.f366083y));
                sb6.append(",fd:");
                sb6.append(aVar == null ? "null" : g(aVar.f374528f));
                sb6.append(",cs:");
                b bVar = this.f366072n;
                sb6.append(decimalFormat2.format((bVar.f366054a.f425665d / 1024.0f) / 1024.0f));
                sb6.append(",uc:");
                xo.c cVar = bVar.f366054a;
                sb6.append(decimalFormat2.format((cVar.f425667f * 100.0f) / cVar.f425666e));
                this.D = sb6.toString();
            }
            String str2 = this.D;
            if (str2 != null) {
                if (U == null) {
                    Paint paint = new Paint();
                    U = paint;
                    paint.setColor(-256);
                    U.setTextSize(vo.d.a().getResources().getDisplayMetrics().density * 12.5f);
                    Paint.FontMetrics fontMetrics = U.getFontMetrics();
                    V = (int) Math.ceil(fontMetrics.descent - fontMetrics.ascent);
                }
                canvas.drawText(str2, 10.0f, canvas.getHeight() - V, U);
            }
        }
    }

    public final void f(Canvas canvas) {
        uo.e eVar;
        if (canvas == null || (eVar = this.P) == null || eVar.f374550a == null) {
            return;
        }
        if (this.Q == null) {
            Paint paint = new Paint(1);
            this.Q = paint;
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        uo.e eVar2 = this.P;
        canvas.drawBitmap(eVar2.f374550a, eVar2.f374551b, eVar2.f374552c, this.Q);
    }

    public boolean h() {
        boolean zB = false;
        if (this.K != null) {
            while (true) {
                Queue queue = this.H;
                if (queue.isEmpty()) {
                    break;
                }
                xo.m mVar = (xo.m) ((LinkedBlockingDeque) queue).poll();
                uo.a aVarD = this.f366064J.d(mVar);
                if (m2.g() <= 0) {
                    Objects.toString(mVar);
                    SystemClock.uptimeMillis();
                }
                if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                    zB = b(aVarD, mVar);
                } else {
                    f366063p0.post(new e(this, aVarD, mVar));
                }
            }
        }
        return zB;
    }

    public void i() {
        m2.j(this.f366065d, "handlePause()", null);
        q();
        this.f366067f = false;
        vo.g gVar = this.G.f385232c;
        this.f366077s = (gVar == null ? -1L : gVar.a()) < 0 ? this.f366074p.f425675a : this.f366075q.f425669a;
        m2.g();
    }

    public void j() {
        m2.j(this.f366065d, "handleResume()", null);
        if (!this.f366067f) {
            this.f366076r = SystemClock.uptimeMillis() - this.f366077s;
            m2.g();
            xo.e eVar = this.f366075q;
            eVar.getClass();
            eVar.f425671c = SystemClock.uptimeMillis();
        }
        this.f366067f = true;
        this.D = null;
        if (!this.f366066e && this.f366067f) {
            w wVar = this.L;
            if (wVar.a()) {
                wVar.f366104a.removeMessages(4);
                wVar.f366104a.sendEmptyMessage(4);
            }
        }
        m2.g();
    }

    /* JADX WARN: Removed duplicated region for block: B:226:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0175 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x01a2 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k() {
        /*
            Method dump skipped, instructions count: 653
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: to.j.k():void");
    }

    public void l() {
        m2.j("surface_lock", "surfaceChanged", null);
        this.f366068g = true;
        this.f366064J.f(true);
        if (!this.f366066e && this.f366067f) {
            w wVar = this.L;
            if (wVar.a()) {
                wVar.f366104a.removeMessages(4);
                wVar.f366104a.sendEmptyMessage(4);
            }
        }
    }

    public void m() {
        this.f366064J.f(false);
        this.f366068g = false;
        q();
        if (!this.f366066e) {
            this.L.b(14);
        }
        m2.j("surface_lock", "surfaceDestroyed mIsQuited:" + this.f366066e, null);
    }

    public void n() {
        this.f366066e = true;
        this.f366064J.f(false);
        this.L.b(6);
        if (this.M == 0 && this.N != null) {
            Choreographer.getInstance().removeFrameCallback(this.N);
        }
        q();
    }

    public final void o() {
        List<uo.a> list = this.I;
        a aVar = this.f366064J;
        ((LinkedList) list).addAll(aVar.f366048c);
        ((LinkedList) aVar.f366048c).clear();
        for (uo.a aVar2 : list) {
            Bitmap bitmap = aVar2.f374536n;
            if (bitmap != null) {
                aVar2.f374536n = null;
                aVar2.f374537o.setBitmap(null);
                this.f366072n.f366054a.b(bitmap);
            }
        }
        o oVar = this.K;
        if (oVar != null) {
            oVar.c(list);
        }
        for (uo.a aVar3 : list) {
            this.G.b(aVar3).f(aVar3);
            m mVar = this.f366071m;
            mVar.getClass();
            int iC = aVar3.c();
            SparseArray sparseArray = mVar.f366091b;
            BlockingQueue linkedBlockingQueue = (BlockingQueue) sparseArray.get(iC);
            if (linkedBlockingQueue == null) {
                linkedBlockingQueue = new LinkedBlockingQueue();
                sparseArray.put(iC, linkedBlockingQueue);
            }
            if (300 > linkedBlockingQueue.size()) {
                linkedBlockingQueue.add(aVar3);
            }
        }
        ((LinkedList) list).clear();
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/danmaku/core/DanmakuController", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        if (this.f366079u) {
            if (m2.g() <= 0) {
                Objects.toString(motionEvent);
            }
            if ((motionEvent.getAction() & 255) == 0) {
                a(new Point((int) motionEvent.getX(), (int) motionEvent.getY()), 0);
            }
        }
        ie0.a.i(false, this, "com/tencent/mm/danmaku/core/DanmakuController", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }

    public final void p(Canvas canvas) {
        if (canvas != null) {
            if (this.f366068g) {
                this.f366069h.unlockCanvasAndPost(canvas);
            } else {
                this.f366069h.unlock();
            }
        }
    }

    public final void q() {
        Handler handler = this.L.f366104a;
        if (handler != null) {
            handler.removeMessages(4);
        }
    }

    public final void r(long j16) {
        if (this.M == 0 && this.N != null) {
            return;
        }
        q();
        if (this.f366068g && !this.f366066e && this.f366067f) {
            w wVar = this.L;
            if (wVar.a()) {
                wVar.f366104a.removeMessages(4);
                wVar.f366104a.sendEmptyMessageDelayed(4, j16);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x0050 A[EDGE_INSN: B:151:0x0050->B:102:0x0050 BREAK  A[LOOP:0: B:86:0x0015->B:101:0x0048], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void s() {
        /*
            Method dump skipped, instructions count: 366
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: to.j.s():void");
    }
}
