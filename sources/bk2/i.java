package bk2;

import android.content.res.Configuration;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class i extends com.tencent.mm.plugin.finder.live.plugin.e {

    /* renamed from: p, reason: collision with root package name */
    public final String f16716p;

    /* renamed from: q, reason: collision with root package name */
    public yj2.p f16717q;

    /* renamed from: r, reason: collision with root package name */
    public yj2.a1 f16718r;

    /* renamed from: s, reason: collision with root package name */
    public yj2.o f16719s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f16720t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f16716p = "ReplayBulletLazyPlugin";
        this.f16720t = oh5.h.a(new e(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        yj2.p pVar = this.f16717q;
        if (pVar != null) {
            pVar.onDetach();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void f1(Configuration configuration) {
        yj2.o oVar = this.f16719s;
        if (oVar != null) {
            ((yj2.e) oVar).k(v0());
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        zj2.h hVar = (zj2.h) T0(zj2.h.class);
        boolean z16 = false;
        if (hVar != null && hVar.f445242s) {
            z16 = true;
        }
        return !z16;
    }
}
