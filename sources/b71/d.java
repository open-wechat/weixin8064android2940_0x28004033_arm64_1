package b71;

import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appcache.g0;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.sdk.platformtools.z;

/* loaded from: classes8.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandInitConfigWC f12844d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f12845e;

    public d(e eVar, AppBrandInitConfigWC appBrandInitConfigWC) {
        this.f12845e = eVar;
        this.f12844d = appBrandInitConfigWC;
    }

    @Override // java.lang.Runnable
    public void run() {
        a aVar = new a(this);
        if (z.f182623h >= 654315264 && g0.b(this.f12845e.f12846a.I0().f70472o.f72851g)) {
            this.f12845e.f12846a.I0().e1(aVar);
            return;
        }
        wd1.b bVar = new wd1.b(this.f12845e.f12846a.getContext());
        bVar.setCanceledOnTouchOutside(false);
        bVar.setCancelable(false);
        bVar.s(this.f12845e.f12846a.getContext().getString(this.f12845e.f12846a.I0().M1() ? R.string.f46157n8 : R.string.f46158n9, this.f12845e.f12846a.I0().a0().f72849e));
        b bVar2 = new b(this, aVar);
        if (this.f12845e.f12846a.I0().i0().f258277r.f71036d != 0) {
            bVar.w(R.string.f46156n7, bVar2);
            bVar.t(R.string.f46154n5, new c(this));
        } else {
            bVar.w(R.string.f46155n6, bVar2);
        }
        this.f12845e.f12846a.getDialogContainer().b(bVar);
    }
}
