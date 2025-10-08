package lh4;

import com.tencent.mm.app.k2;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes6.dex */
public final class d extends k2 {

    /* renamed from: d, reason: collision with root package name */
    public de5.c f298199d;

    /* renamed from: e, reason: collision with root package name */
    public transient boolean f298200e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f298201f;

    public d(y yVar) {
        this.f298201f = yVar;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        m2.j(this.f298201f.C, "onAppBackground delay pause hashCode: " + hashCode(), null);
        this.f298200e = true;
        de5.c cVar = this.f298199d;
        if (cVar != null) {
            cVar.cancel(false);
        }
        this.f298199d = null;
        this.f298199d = ((t0) t0.f344539d).j(new c(this.f298201f, this), 30000L);
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        y yVar = this.f298201f;
        m2.j(yVar.C, "jsEngine resume", null);
        this.f298200e = false;
        de5.c cVar = this.f298199d;
        if (cVar != null) {
            cVar.cancel(false);
        }
        this.f298199d = null;
        if (yVar.f289563w) {
            return;
        }
        yVar.resume();
    }
}
