package we1;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes8.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f391271a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final SparseArray f391272b = new SparseArray();

    static {
        Context applicationContext = a3.f181960a.getApplicationContext();
        o.e(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new a());
    }

    public final Activity a(String invokeTicket) {
        Activity activity;
        ComponentName componentName;
        String className;
        o.g(invokeTicket, "invokeTicket");
        SparseArray sparseArray = f391272b;
        int iIndexOfKey = sparseArray.indexOfKey(invokeTicket.hashCode());
        if (iIndexOfKey >= 0) {
            activity = (Activity) sparseArray.valueAt(iIndexOfKey);
            sparseArray.removeAt(iIndexOfKey);
        } else {
            activity = null;
        }
        if (activity == null) {
            m2.e("MicroMsg.WxaRedirectingPageExportApi.WXBizEntryActivityPendingMap", "finish with ticket:" + invokeTicket + ", get null wxBizEntryActivity", null);
            return null;
        }
        ActivityManager.RunningTaskInfo runningTaskInfoZ = x8.z(activity, activity.getTaskId());
        boolean z16 = false;
        if (runningTaskInfoZ != null && (componentName = runningTaskInfoZ.baseActivity) != null && (className = componentName.getClassName()) != null && i0.l(className, "WXEntryActivity", false)) {
            z16 = true;
        }
        if (z16) {
            activity.finishAndRemoveTask();
            m2.j("MicroMsg.WxaRedirectingPageExportApi.WXBizEntryActivityPendingMap", "finish with ticket:" + invokeTicket + ", invoke finishAndRemoveTask(), wxBizEntryActivity:" + activity.hashCode(), null);
        } else {
            activity.finish();
            m2.j("MicroMsg.WxaRedirectingPageExportApi.WXBizEntryActivityPendingMap", "finish with ticket:" + invokeTicket + ", invoke finish(), wxBizEntryActivity:" + activity.hashCode(), null);
        }
        return activity;
    }
}
