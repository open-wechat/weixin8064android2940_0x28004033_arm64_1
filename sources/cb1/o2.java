package cb1;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public class o2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f21638d;

    /* renamed from: e */
    public final /* synthetic */ l2 f21639e;

    public o2(l2 l2Var, int i16) {
        this.f21639e = l2Var;
        this.f21638d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context contextU;
        l2 l2Var = this.f21639e;
        try {
            AppBrandRuntime appBrandRuntime = ((g) l2Var.f21605o).f21540e;
            try {
                contextU = appBrandRuntime.d0().getCurrentPage().getCurrentPageView().H.getContext();
            } catch (NullPointerException unused) {
                contextU = appBrandRuntime.U();
            }
            l2Var.b(contextU.getResources().getString(this.f21638d));
        } catch (Resources.NotFoundException unused2) {
            l2Var.b(null);
        }
    }
}
