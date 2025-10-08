package com.tencent.mm.app;

import android.app.Activity;
import android.os.Bundle;

/* loaded from: classes15.dex */
public interface h6 extends zq.n {
    void onActivityCreated(Activity activity, Bundle bundle);

    void onActivityDestroyed(Activity activity);

    void onActivityPaused(Activity activity);

    default void onActivityPostCreated(Activity activity, Bundle bundle) {
    }

    default void onActivityPostDestroyed(Activity activity) {
    }

    default void onActivityPostPaused(Activity activity) {
    }

    default void onActivityPostResumed(Activity activity) {
    }

    default void onActivityPostSaveInstanceState(Activity activity, Bundle bundle) {
    }

    default void onActivityPostStarted(Activity activity) {
    }

    default void onActivityPostStopped(Activity activity) {
    }

    default void onActivityPreCreated(Activity activity, Bundle bundle) {
    }

    default void onActivityPreDestroyed(Activity activity) {
    }

    default void onActivityPrePaused(Activity activity) {
    }

    default void onActivityPreResumed(Activity activity) {
    }

    default void onActivityPreSaveInstanceState(Activity activity, Bundle bundle) {
    }

    default void onActivityPreStarted(Activity activity) {
    }

    default void onActivityPreStopped(Activity activity) {
    }

    void onActivityResumed(Activity activity);

    void onActivitySaveInstanceState(Activity activity, Bundle bundle);

    void onActivityStarted(Activity activity);

    void onActivityStopped(Activity activity);
}
