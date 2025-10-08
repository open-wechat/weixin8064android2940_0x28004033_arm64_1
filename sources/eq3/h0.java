package eq3;

import android.content.Context;
import android.os.Looper;
import bv4.n0;
import com.tencent.mm.plugin.shake.model.ShakeMgrImpl;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.e7;
import com.tencent.mm.storage.h7;
import com.tencent.mm.storage.i7;
import com.tencent.mm.storage.o3;
import com.tencent.mm.storage.o7;
import com.tencent.mm.vfs.r6;
import nt0.n8;
import rg0.j1;

@cv4.b
/* loaded from: classes9.dex */
public class h0 extends bv4.w implements k90.i, cq3.e {

    /* renamed from: q */
    public static r6 f223130q;

    /* renamed from: d */
    public s f223131d;

    /* renamed from: e */
    public u f223132e;

    /* renamed from: f */
    public hq3.i f223133f;

    /* renamed from: g */
    public hq3.c f223134g;

    /* renamed from: h */
    public jq3.i0 f223135h;

    /* renamed from: i */
    public final q3 f223136i = new q3(Looper.getMainLooper());

    /* renamed from: m */
    public final wo4.a f223137m = new d0(this);

    /* renamed from: n */
    public final e7 f223138n = new f0(this);

    /* renamed from: o */
    public final i7 f223139o = new g0(this);

    /* renamed from: p */
    public final ShakeMgrImpl f223140p = new ShakeMgrImpl();

    public static h0 aa() {
        return (h0) n0.c(h0.class);
    }

    public static String da(String str, String str2) {
        if (!j1.a() || x8.K0(str)) {
            return "";
        }
        if (f223130q == null) {
            r6 r6Var = new r6(n8.b().g());
            f223130q = r6Var;
            r6Var.H();
        }
        return String.format("%s/Sk%s_%s", n8.b().g(), str2, rj.k.g(str.getBytes()));
    }

    public static hq3.c fa() {
        j1.b().c();
        if (aa().f223134g == null) {
            aa().f223134g = new hq3.c();
        }
        return aa().f223134g;
    }

    public static hq3.i ga() {
        j1.b().c();
        if (aa().f223133f == null) {
            aa().f223133f = new hq3.i();
        }
        return aa().f223133f;
    }

    public static s ma() {
        j1.b().c();
        if (aa().f223131d == null) {
            aa().f223131d = new s(n8.b().t());
        }
        return aa().f223131d;
    }

    public static u sa() {
        j1.b().c();
        if (aa().f223132e == null) {
            aa().f223132e = new u(n8.b().t());
        }
        return aa().f223132e;
    }

    public static jq3.i0 ya() {
        j1.b().c();
        if (aa().f223135h == null) {
            aa().f223135h = new jq3.i0(n8.b().t());
        }
        return aa().f223135h;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        o7 o7VarS = n8.b().s();
        ((com.tencent.mm.storage.q3) o7VarS).f183702g.a(this.f223139o, null);
        h7 h7VarR = n8.b().r();
        ((o3) h7VarR).f183667i.f183645a.put(this.f223138n, new Object());
        j1.e().j(new e0(this));
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        o7 o7VarS = n8.b().s();
        ((com.tencent.mm.storage.q3) o7VarS).f183702g.j(this.f223139o);
        h7 h7VarR = n8.b().r();
        ((o3) h7VarR).f183667i.f183645a.remove(this.f223138n);
    }
}
