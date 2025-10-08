package d15;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.fluent.ViewFluentTransparentActivity;

/* loaded from: classes8.dex */
public final class z extends a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewFluentTransparentActivity f207559d;

    public z(ViewFluentTransparentActivity viewFluentTransparentActivity) {
        this.f207559d = viewFluentTransparentActivity;
    }

    @Override // d15.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        kotlin.jvm.internal.o.g(activity, "activity");
        if (((Boolean) ((y) this.f207559d.f195514f).invoke(activity)).booleanValue()) {
            m2.j("ViewFluentTransparentActivity", "unregisterActivityLifecycleCallbacks activity: " + activity + ' ', null);
            Context context = a3.f181960a;
            Application application = context instanceof Application ? (Application) context : null;
            if (application != null) {
                application.unregisterActivityLifecycleCallbacks(this);
            }
        }
    }
}
