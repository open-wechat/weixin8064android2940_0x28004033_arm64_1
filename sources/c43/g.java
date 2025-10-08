package c43;

import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;
import j23.k;
import j23.n;
import java.util.List;
import kotlin.jvm.internal.o;
import lk0.a0;
import nk0.x;
import oh5.f0;
import oh5.h;
import org.json.JSONException;
import org.json.JSONObject;
import pk0.j0;
import pk0.k0;
import pk0.l0;

/* loaded from: classes8.dex */
public final class g implements SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: d, reason: collision with root package name */
    public final n f19523d;

    /* renamed from: e, reason: collision with root package name */
    public final Handler f19524e;

    /* renamed from: f, reason: collision with root package name */
    public final SurfaceTexture f19525f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f19526g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f19527h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f19528i;

    /* renamed from: m, reason: collision with root package name */
    public int f19529m;

    /* renamed from: n, reason: collision with root package name */
    public int f19530n;

    /* renamed from: o, reason: collision with root package name */
    public List f19531o;

    /* renamed from: p, reason: collision with root package name */
    public int f19532p;

    /* renamed from: q, reason: collision with root package name */
    public k f19533q;

    /* renamed from: r, reason: collision with root package name */
    public Rect f19534r;

    /* renamed from: s, reason: collision with root package name */
    public Rect f19535s;

    /* renamed from: t, reason: collision with root package name */
    public SurfaceTexture.OnFrameAvailableListener f19536t;

    /* renamed from: u, reason: collision with root package name */
    public final Runnable f19537u;

    public g(n viewDelegate) {
        o.g(viewDelegate, "viewDelegate");
        this.f19523d = viewDelegate;
        this.f19524e = new Handler(Looper.getMainLooper());
        this.f19525f = new f(this);
        this.f19526g = h.a(new d(this));
        this.f19534r = new Rect();
        this.f19535s = new Rect();
        this.f19537u = new b(this);
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) throws JSONException {
        f0 f0Var;
        l0 l0Var;
        k0 k0VarA;
        o.g(surfaceTexture, "surfaceTexture");
        if (!o.b(Looper.myLooper(), Looper.getMainLooper())) {
            throw new IllegalStateException("onFrameAvailable should be called on main thread");
        }
        Rect rect = this.f19535s;
        boolean zB = o.b(rect, this.f19534r);
        n nVar = this.f19523d;
        if (!zB) {
            ((a0) nVar).l(this.f19532p, this, rect.left, rect.top, rect.width(), rect.height());
            this.f19534r = rect;
        }
        if (!this.f19528i) {
            this.f19528i = true;
            int i16 = this.f19532p;
            a0 a0Var = (a0) nVar;
            a0Var.getClass();
            m2.j("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "onCanvasViewFirstFrameRendered id[" + i16 + "] true", null);
            j0 j0VarN = a0Var.n();
            x xVarM = j0VarN != null ? j0VarN.M(i16) : null;
            j0 j0VarN2 = a0Var.n();
            if (j0VarN2 != null && (l0Var = j0VarN2.f327890m) != null && (k0VarA = l0Var.a(i16)) != null) {
                k0VarA.f327915l = true;
                if (k0VarA.f327905b.length() > 0) {
                    a0Var.f298527d.a(k0VarA.b());
                    if (xVarM != null) {
                        boolean z16 = k0VarA.f327918o;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("preCreateCanvas", z16);
                        a0Var.p(xVarM, jSONObject);
                    }
                } else {
                    k0VarA.f327912i = true;
                }
            }
        }
        SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener = this.f19536t;
        if (onFrameAvailableListener != null) {
            onFrameAvailableListener.onFrameAvailable(surfaceTexture);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("MBExternalViewStub", "onFrameAvailable but listener not found !!!", null);
        }
    }
}
