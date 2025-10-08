package n23;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes8.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f308339d;

    public c(k kVar) {
        this.f308339d = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f308339d.f308348g != null) {
            return;
        }
        m2.j("MagicBrushClientMgr", "bindServiceIfNeeded", null);
        ((t0) t0.f344539d).p(new b(this.f308339d));
        ((kz.a) ((lz.h) n0.c(lz.h.class))).da("appbrand");
        k.c(this.f308339d);
    }
}
