package sg4;

import android.app.Activity;
import android.os.Bundle;
import java.util.Iterator;

/* loaded from: classes8.dex */
public class f extends zc1.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f356063d;

    public f(i iVar) {
        this.f356063d = iVar;
    }

    @Override // zc1.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (activity instanceof com.tencent.mm.plugin.walletlock.ui.a) {
            i iVar = this.f356063d;
            Iterator it = iVar.f356067d.iterator();
            while (it.hasNext()) {
                ((Activity) it.next()).finish();
            }
            iVar.f356067d.clear();
            iVar.f356067d.add(activity);
        }
    }

    @Override // zc1.a, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (activity instanceof com.tencent.mm.plugin.walletlock.ui.a) {
            this.f356063d.f356067d.remove(activity);
        }
    }
}
