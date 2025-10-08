package com.tencent.kinda.framework.widget.tools;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.app.h6;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes10.dex */
public class KindaStaticActivityLifeCycleCallbacks implements h6 {
    private static final String TAG = "KindaContext";

    private void printBackupContextStack() {
        Iterator<KindaBackContextObject> it = KindaContext.getBackupContextStack().iterator();
        while (it.hasNext()) {
            WeakReference<Context> context = it.next().getContext();
            m2.j("FixKindaContext", "BackContextObject.activity\uff1a" + (context.get() instanceof Activity ? ((Activity) context.get()).getComponentName().getClassName() : ""), null);
        }
    }

    private void printContextStack() {
        Iterator<WeakReference<Context>> it = KindaContext.getContextStack().iterator();
        while (it.hasNext()) {
            WeakReference<Context> next = it.next();
            m2.j("FixKindaContext", "ContextStack.activity\uff1a" + (next.get() instanceof Activity ? ((Activity) next.get()).getComponentName().getClassName() : ""), null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x007f  */
    @Override // com.tencent.mm.app.h6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityCreated(android.app.Activity r17, android.os.Bundle r18) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.kinda.framework.widget.tools.KindaStaticActivityLifeCycleCallbacks.onActivityCreated(android.app.Activity, android.os.Bundle):void");
    }

    @Override // com.tencent.mm.app.h6
    public void onActivityDestroyed(Activity activity) {
        WeakReference<Context> next;
        Iterator<WeakReference<Context>> it = KindaContext.getContextStack().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (next.get() == activity) {
                    break;
                }
            }
        }
        if (next != null) {
            KindaContext.getContextStack().remove(next);
            m2.j(TAG, "The context is destroy, so sContextStack.remove:[" + activity + "]", null);
        }
    }

    @Override // com.tencent.mm.app.h6
    public void onActivityPaused(Activity activity) {
        WeakReference<Context> next;
        Objects.toString(activity);
        if (activity.isFinishing()) {
            Iterator<WeakReference<Context>> it = KindaContext.getContextStack().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (next.get() == activity) {
                        break;
                    }
                }
            }
            if (next != null) {
                KindaContext.getContextStack().remove(next);
                m2.j(TAG, "The context is finishing, so sContextStack.remove:[" + activity + "]", null);
            }
        }
    }

    @Override // com.tencent.mm.app.h6
    public /* bridge */ /* synthetic */ void onActivityPostCreated(Activity activity, Bundle bundle) {
    }

    @Override // com.tencent.mm.app.h6
    public /* bridge */ /* synthetic */ void onActivityPostDestroyed(Activity activity) {
    }

    @Override // com.tencent.mm.app.h6
    public /* bridge */ /* synthetic */ void onActivityPostPaused(Activity activity) {
    }

    @Override // com.tencent.mm.app.h6
    public /* bridge */ /* synthetic */ void onActivityPostResumed(Activity activity) {
    }

    @Override // com.tencent.mm.app.h6
    public /* bridge */ /* synthetic */ void onActivityPostSaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // com.tencent.mm.app.h6
    public /* bridge */ /* synthetic */ void onActivityPostStarted(Activity activity) {
    }

    @Override // com.tencent.mm.app.h6
    public /* bridge */ /* synthetic */ void onActivityPostStopped(Activity activity) {
    }

    @Override // com.tencent.mm.app.h6
    public /* bridge */ /* synthetic */ void onActivityPreCreated(Activity activity, Bundle bundle) {
    }

    @Override // com.tencent.mm.app.h6
    public /* bridge */ /* synthetic */ void onActivityPreDestroyed(Activity activity) {
    }

    @Override // com.tencent.mm.app.h6
    public /* bridge */ /* synthetic */ void onActivityPrePaused(Activity activity) {
    }

    @Override // com.tencent.mm.app.h6
    public /* bridge */ /* synthetic */ void onActivityPreResumed(Activity activity) {
    }

    @Override // com.tencent.mm.app.h6
    public /* bridge */ /* synthetic */ void onActivityPreSaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // com.tencent.mm.app.h6
    public /* bridge */ /* synthetic */ void onActivityPreStarted(Activity activity) {
    }

    @Override // com.tencent.mm.app.h6
    public /* bridge */ /* synthetic */ void onActivityPreStopped(Activity activity) {
    }

    @Override // com.tencent.mm.app.h6
    public void onActivityResumed(Activity activity) {
    }

    @Override // com.tencent.mm.app.h6
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // com.tencent.mm.app.h6
    public void onActivityStarted(Activity activity) {
    }

    @Override // com.tencent.mm.app.h6
    public void onActivityStopped(Activity activity) {
    }
}
