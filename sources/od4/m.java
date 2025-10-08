package od4;

import com.tencent.mm.plugin.voip.video.GLTextureView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGLDisplay;

/* loaded from: classes11.dex */
public class m extends Thread {

    /* renamed from: d, reason: collision with root package name */
    public boolean f318821d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f318822e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f318823f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f318824g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f318825h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f318826i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f318827m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f318828n;

    /* renamed from: s, reason: collision with root package name */
    public boolean f318833s;

    /* renamed from: v, reason: collision with root package name */
    public l f318836v;

    /* renamed from: w, reason: collision with root package name */
    public final WeakReference f318837w;

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList f318834t = new ArrayList();

    /* renamed from: u, reason: collision with root package name */
    public boolean f318835u = true;

    /* renamed from: o, reason: collision with root package name */
    public int f318829o = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f318830p = 0;

    /* renamed from: r, reason: collision with root package name */
    public boolean f318832r = true;

    /* renamed from: q, reason: collision with root package name */
    public int f318831q = 1;

    public m(WeakReference weakReference) {
        this.f318837w = weakReference;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x00de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x010f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x020c A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [int] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a() {
        /*
            Method dump skipped, instructions count: 552
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: od4.m.a():void");
    }

    public final boolean b() {
        return this.f318823f && !this.f318824g && this.f318829o > 0 && this.f318830p > 0 && (this.f318832r || this.f318831q == 1);
    }

    public void c() {
        n nVar = GLTextureView.f166987r;
        synchronized (nVar) {
            this.f318821d = true;
            nVar.notifyAll();
            while (!this.f318822e) {
                try {
                    GLTextureView.f166987r.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public final void d() {
        if (this.f318826i) {
            l lVar = this.f318836v;
            lVar.getClass();
            Thread.currentThread().getId();
            if (lVar.f318819f != null) {
                GLTextureView gLTextureView = (GLTextureView) lVar.f318814a.get();
                if (gLTextureView != null) {
                    gLTextureView.f166993i.destroyContext(lVar.f318815b, lVar.f318816c, lVar.f318819f);
                }
                lVar.f318819f = null;
            }
            EGLDisplay eGLDisplay = lVar.f318816c;
            if (eGLDisplay != null) {
                lVar.f318815b.eglTerminate(eGLDisplay);
                lVar.f318816c = null;
            }
            this.f318826i = false;
            n nVar = GLTextureView.f166987r;
            if (nVar.f318841d == this) {
                nVar.f318841d = null;
            }
            nVar.notifyAll();
        }
    }

    public final void e() {
        if (this.f318827m) {
            this.f318827m = false;
            l lVar = this.f318836v;
            lVar.getClass();
            Thread.currentThread().getId();
            lVar.b();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        setName("GLThread " + getId());
        getId();
        try {
            a();
        } catch (InterruptedException | RuntimeException unused) {
        } catch (Throwable th6) {
            n nVar = GLTextureView.f166987r;
            GLTextureView.f166987r.b(this);
            throw th6;
        }
        GLTextureView.f166987r.b(this);
    }
}
