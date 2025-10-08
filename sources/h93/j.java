package h93;

import com.tencent.mm.plugin.multitask.ui.MultiTaskFloatBallView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f260171d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f260172e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f260173f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k75.a f260174g;

    public j(l lVar, boolean z16, boolean z17, k75.a aVar) {
        this.f260171d = lVar;
        this.f260172e = z16;
        this.f260173f = z17;
        this.f260174g = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = this.f260171d.f260178d;
        boolean z16 = eVar != null;
        k75.a aVar = this.f260174g;
        if (!z16) {
            if (aVar != null) {
                aVar.a(null);
                return;
            }
            return;
        }
        if (eVar != null) {
            if (eVar.f260161a == null) {
                if (aVar != null) {
                    aVar.a(null);
                    return;
                }
                return;
            }
            StringBuilder sb6 = new StringBuilder("hide MultiTaskFloatBallView, transAnim:");
            boolean z17 = this.f260172e;
            sb6.append(z17);
            sb6.append(", alphaAnim:");
            boolean z18 = this.f260173f;
            sb6.append(z18);
            m2.j("MicroMsg.FloatBallContainer", sb6.toString(), null);
            MultiTaskFloatBallView multiTaskFloatBallView = eVar.f260161a;
            if (multiTaskFloatBallView != null) {
                multiTaskFloatBallView.l(z17, z18, aVar);
            }
        }
    }
}
