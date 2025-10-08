package qo4;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes9.dex */
public class n2 extends com.tencent.mm.app.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f338544d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j11.z0 f338545e;

    public n2(o2 o2Var, Context context, j11.z0 z0Var) {
        this.f338544d = context;
        this.f338545e = z0Var;
    }

    @Override // com.tencent.mm.app.e, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (activity == this.f338544d) {
            ((Application) a3.f181960a).unregisterActivityLifecycleCallbacks(this);
            ((oc) ((b5) bv4.n0.c(b5.class))).Na(this.f338545e);
        }
    }
}
