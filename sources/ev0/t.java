package ev0;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import dv0.j2;
import dv0.m0;
import java.util.LinkedList;
import java.util.Queue;
import rd5.t0;
import rg0.j1;
import wq4.vi4;

/* loaded from: classes11.dex */
public final class t implements d4 {
    public static boolean C;

    /* renamed from: d */
    public final m0 f224120d;

    /* renamed from: e */
    public int f224121e;

    /* renamed from: f */
    public int f224122f;

    /* renamed from: g */
    public boolean f224123g;

    /* renamed from: h */
    public u0 f224124h;

    /* renamed from: i */
    public boolean f224125i;

    /* renamed from: m */
    public final vi4 f224126m;

    /* renamed from: n */
    public int f224127n;

    /* renamed from: o */
    public int f224128o;

    /* renamed from: p */
    public boolean f224129p;

    /* renamed from: q */
    public final e4 f224130q;

    /* renamed from: r */
    public final Queue f224131r;

    /* renamed from: s */
    public final oh5.g f224132s;

    /* renamed from: t */
    public final oh5.g f224133t;

    /* renamed from: u */
    public final oh5.g f224134u;

    /* renamed from: v */
    public long f224135v;

    /* renamed from: w */
    public long f224136w;

    /* renamed from: x */
    public final oh5.g f224137x;

    /* renamed from: y */
    public Long f224138y;

    /* renamed from: z */
    public Thread f224139z;
    public static final g A = new g(null);
    public static final oh5.g B = oh5.h.a(c.f224101d);
    public static final oh5.g D = oh5.h.a(d.f224102d);
    public static final oh5.g E = oh5.h.a(b.f224098d);
    public static final oh5.g F = oh5.h.a(e.f224103d);
    public static final oh5.g G = oh5.h.a(f.f224104d);

    public t(m0 initScene) {
        kotlin.jvm.internal.o.g(initScene, "initScene");
        this.f224120d = initScene;
        this.f224122f = 3;
        this.f224126m = new vi4();
        this.f224130q = new e4(j1.e().a(), (d4) this, true);
        this.f224131r = new LinkedList();
        this.f224132s = oh5.h.a(k.f224108d);
        this.f224133t = oh5.h.a(new l(this));
        this.f224134u = oh5.h.a(new m(this));
        this.f224137x = oh5.h.a(new h(this));
    }

    public final a0 a() {
        return (a0) ((oh5.n) this.f224134u).getValue();
    }

    public final boolean b() {
        Object objM = j1.u().d().m(y2.USERINFO_SYNC_CONTROL_USE_INIT_CONTACT_INT_SYNC, null);
        Integer num = objM instanceof Integer ? (Integer) objM : null;
        return (num != null ? num.intValue() : 0) != 0;
    }

    public final void c(int i16, int i17, String str) {
        this.f224125i = true;
        u0 u0Var = this.f224124h;
        if (u0Var != null) {
            u0Var.onSceneEnd(i16, i17, str, this.f224120d);
        }
        a().b(i16, i17, this.f224127n, this.f224121e);
        m2.j("MicroMsg.NetSceneInit.dkInit", "removeBlockDetect", null);
        ((t0) t0.f344539d).A("initBlockDetector");
    }

    public final void d(boolean z16) {
        this.f224120d.trackState().d(true);
        if (!z16) {
            c(3, -1, "");
        } else {
            this.f224123g = true;
            e(new w(a(), 0, 0, "", this.f224120d));
        }
    }

    public final void e(a aVar) {
        ((oh5.n) this.f224137x).getValue();
        if (((Boolean) ((oh5.n) this.f224132s).getValue()).booleanValue()) {
            if (!this.f224129p) {
                a().c();
            }
            ((t0) t0.f344539d).h(new s(this, aVar), j2.f216355f);
            return;
        }
        ((LinkedList) this.f224131r).add(aVar);
        if (this.f224130q.e()) {
            a().c();
            this.f224130q.c(50L, 50L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x0053 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean f() {
        /*
            Method dump skipped, instructions count: 574
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ev0.t.f():boolean");
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        return f();
    }
}
