package aw0;

import android.content.Context;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.vfs.w6;

@cv4.b
/* loaded from: classes7.dex */
public class m2 extends bv4.w {

    /* renamed from: m */
    public static q3 f9814m;

    /* renamed from: d */
    public volatile u2 f9815d;

    /* renamed from: e */
    public volatile i3 f9816e;

    /* renamed from: f */
    public volatile n3 f9817f = null;

    /* renamed from: g */
    public hu0.w2 f9818g = null;

    /* renamed from: h */
    public a2 f9819h = null;

    /* renamed from: i */
    public final com.tencent.mm.app.k2 f9820i = new k2(this);

    public static i3 Ba() {
        if (!rg0.j1.a()) {
            throw new nt0.c();
        }
        if (fa().f9816e == null) {
            fa().f9816e = new i3(rg0.j1.u().f345459f);
        }
        return fa().f9816e;
    }

    public static n3 Ca() {
        if (!rg0.j1.a()) {
            throw new nt0.c();
        }
        if (fa().f9817f == null) {
            fa().f9817f = new n3();
        }
        return fa().f9817f;
    }

    public static boolean Fa(Runnable runnable, long j16) {
        if (runnable == null) {
            return false;
        }
        aa();
        if (j16 > 0) {
            f9814m.postDelayed(runnable, j16);
            return true;
        }
        f9814m.post(runnable);
        return true;
    }

    public static boolean Ia(Runnable runnable) {
        if (runnable == null) {
            return true;
        }
        aa();
        q3 q3Var = f9814m;
        if (q3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SubCoreVideo", "short video decoder handler is null", null);
            return false;
        }
        q3Var.removeCallbacks(runnable);
        return true;
    }

    public static void aa() {
        q3 q3Var = f9814m;
        if (q3Var == null || q3Var.isQuit()) {
            q3 q3Var2 = new q3("Short-Video-Decoder-Thread-" + System.currentTimeMillis());
            f9814m = q3Var2;
            q3Var2.setLogging(false);
        }
    }

    public static m2 fa() {
        return (m2) bv4.n0.c(m2.class);
    }

    public static hu0.w2 ga() {
        rg0.j1.b().c();
        if (fa().f9818g == null) {
            fa().f9818g = new hu0.w2();
        }
        ((wv.a) ((xv.w) bv4.n0.c(xv.w.class))).getClass();
        if (hu0.c3.Ka().f264953v == null) {
            xv.w wVar = (xv.w) bv4.n0.c(xv.w.class);
            hu0.w2 w2Var = fa().f9818g;
            ((wv.a) wVar).getClass();
            hu0.h1 h1VarKa = hu0.c3.Ka();
            h1VarKa.f264953v = w2Var;
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(h1VarKa.hashCode());
            objArr[1] = Integer.valueOf(w2Var != null ? w2Var.hashCode() : 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CdnTransportEngine", "set cdn online video callback hash[%d] onlineVideoCallback[%d]", objArr);
        }
        return fa().f9818g;
    }

    public static a2 ma() {
        rg0.j1.b().c();
        if (fa().f9819h == null) {
            fa().f9819h = new a2();
        }
        return fa().f9819h;
    }

    public static synchronized u2 ya() {
        if (!rg0.j1.a()) {
            throw new nt0.c();
        }
        if (fa().f9815d == null) {
            fa().f9815d = new u2(rg0.j1.u().f345459f);
            fa().f9815d.b(Ca(), Looper.getMainLooper());
        }
        return fa().f9815d;
    }

    public String da() {
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.i();
        sb6.append(rg0.j1.u().e());
        sb6.append("video/");
        return w6.i(sb6.toString(), true);
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreVideo", "%d onAccountPostReset ", Integer.valueOf(hashCode()));
        this.f9820i.alive();
        q3 q3Var = f9814m;
        if (q3Var != null) {
            q3Var.removeCallbacksAndMessages(null);
        }
        rg0.j1.e().j(new l2(this));
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreVideo", "%d onAccountRelease ", Integer.valueOf(hashCode()));
        this.f9820i.dead();
        try {
            if (fa().f9817f != null) {
                n3 n3Var = fa().f9817f;
                n3Var.f9843s = 0;
                if (n3Var.f9845u != null) {
                    rg0.j1.d().d(n3Var.f9845u);
                }
                if (n3Var.f9846v != null) {
                    rg0.j1.d().d(n3Var.f9846v);
                }
                n3Var.f9848x.clear();
            }
            fa().getClass();
            if (fa().f9819h != null) {
                a2 a2Var = fa().f9819h;
                a2Var.g();
                a2Var.f9677a.clear();
            }
            if (fa().f9818g != null) {
                hu0.w2 w2Var = fa().f9818g;
                w2Var.getClass();
                rg0.j1.d().s(379, w2Var);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SubCoreVideo", e16, "", new Object[0]);
        }
        q3 q3Var = f9814m;
        if (q3Var != null) {
            q3Var.removeCallbacksAndMessages(null);
        }
        try {
            n3 n3VarCa = Ca();
            n3VarCa.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoService", "quitVideoSendThread", null);
            q3 q3Var2 = n3VarCa.f9831d;
            if (q3Var2 != null) {
                try {
                    q3Var2.quit();
                    n3VarCa.f9832e = false;
                    n3VarCa.f9831d = null;
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VideoService", "quitVideoSendThread error: %s", e17.getMessage());
                }
            }
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SubCoreVideo", "onAccountRelease, quitVideoSendThread error: %s", e18.getMessage());
        }
        w63.x.f389385d.c();
    }

    public String sa() {
        StringBuilder sb6 = new StringBuilder();
        rg0.j1.i();
        sb6.append(rg0.j1.u().e());
        sb6.append("subvideo/");
        return w6.i(sb6.toString(), true);
    }
}
