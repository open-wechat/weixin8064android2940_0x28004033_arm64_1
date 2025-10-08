package vz1;

import android.os.Looper;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class w1 {

    /* renamed from: h, reason: collision with root package name */
    public static w1 f387459h;

    /* renamed from: a, reason: collision with root package name */
    public boolean f387460a = false;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f387461b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public long f387462c = -1;

    /* renamed from: d, reason: collision with root package name */
    public long f387463d = -1;

    /* renamed from: e, reason: collision with root package name */
    public final Object f387464e = new Object();

    /* renamed from: f, reason: collision with root package name */
    public final Runnable f387465f = new t1(this);

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f387466g = new u1(this, Looper.getMainLooper());

    public static synchronized w1 b() {
        if (f387459h == null) {
            f387459h = new w1();
        }
        return f387459h;
    }

    public void a(v1 v1Var) {
        synchronized (this.f387464e) {
            if (((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERFINO_FAV_HAS_DB_DATATOTALLENGTH_BOOLEAN, Boolean.FALSE)).booleanValue()) {
                if (v1Var != null) {
                    ((com.tencent.mm.plugin.fav.ui.u0) v1Var).a();
                }
                return;
            }
            if (v1Var != null) {
                this.f387461b.add(v1Var);
            }
            if (this.f387460a) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavCleanFirstLoader", "isLoading is true, ignore", null);
                return;
            }
            this.f387460a = true;
            this.f387462c = System.currentTimeMillis();
            ot4.d.b(this.f387465f, "FavCleanFirstLoader_CalFavDataLength");
        }
    }
}
