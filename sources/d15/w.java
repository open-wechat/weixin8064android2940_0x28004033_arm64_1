package d15;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class w extends a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f207556d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f207557e;

    public w(di5.l lVar, Context context) {
        this.f207556d = lVar;
        this.f207557e = context;
    }

    @Override // d15.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        if (((Boolean) this.f207556d.invoke(activity)).booleanValue()) {
            m2.j("ViewFluentPerformer", "unregisterActivityLifecycleCallbacks destroy activity: " + activity, null);
            ((Application) this.f207557e).unregisterActivityLifecycleCallbacks(this);
        }
    }
}
