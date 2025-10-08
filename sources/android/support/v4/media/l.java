package android.support.v4.media;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;

/* loaded from: classes11.dex */
public final class l {

    /* renamed from: b */
    public static final /* synthetic */ int f4791b = 0;

    /* renamed from: a */
    public final e f4792a;

    static {
        Log.isLoggable("MediaBrowserCompat", 3);
    }

    public l(Context context, ComponentName componentName, d dVar, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f4792a = new h(context, componentName, dVar, bundle);
        } else {
            this.f4792a = new g(context, componentName, dVar, bundle);
        }
    }
}
