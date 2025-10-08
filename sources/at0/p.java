package at0;

import android.content.Intent;
import io.flutter.plugin.common.PluginRegistry;

/* loaded from: classes12.dex */
public final class p implements PluginRegistry.ActivityResultListener {

    /* renamed from: d */
    public final /* synthetic */ r f9083d;

    public p(r rVar) {
        this.f9083d = rVar;
    }

    @Override // io.flutter.plugin.common.PluginRegistry.ActivityResultListener
    public final boolean onActivityResult(int i16, int i17, Intent intent) {
        PluginRegistry.ActivityResultListener activityResultListener = this.f9083d.f9089g;
        if (activityResultListener != null) {
            return activityResultListener.onActivityResult(i16, i17, intent);
        }
        return false;
    }
}
