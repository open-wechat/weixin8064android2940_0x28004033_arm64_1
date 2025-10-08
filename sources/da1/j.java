package da1;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.d4;
import wd1.a2;
import wd1.g1;

/* loaded from: classes8.dex */
public class j implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandRuntime f209389d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f209390e;

    public j(k kVar, AppBrandRuntime appBrandRuntime) {
        this.f209390e = kVar;
        this.f209389d = appBrandRuntime;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        k kVar = this.f209390e;
        if (!kVar.f209396i && !kVar.f209397m) {
            AppBrandRuntime appBrandRuntime = this.f209389d;
            Context contextU = appBrandRuntime.U();
            if (contextU == null) {
                contextU = appBrandRuntime.f70463d;
            }
            o0.a aVar = kVar.f209391d;
            a2 g1Var = aVar == null ? null : (a2) aVar.apply(contextU);
            if (g1Var == null) {
                g1Var = new g1(contextU);
            }
            g1 g1Var2 = (g1) g1Var;
            g1Var2.setOnCancelListener(kVar.f209394g);
            g1Var2.setCancelable(true);
            g1Var2.setCanceledOnTouchOutside(false);
            ((wd1.c0) appBrandRuntime.W()).b(g1Var2);
            kVar.f209393f = g1Var2;
            int i16 = kVar.f209395h;
            if (i16 > 0 && (g1Var2 instanceof g1)) {
                g1Var2.setProgress(i16);
            }
        }
        return false;
    }
}
