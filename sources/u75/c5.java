package u75;

import android.app.Activity;
import android.content.res.Resources;
import com.tencent.mm.R;
import io.flutter.plugin.common.PluginRegistry;

/* loaded from: classes10.dex */
public final class c5 implements PluginRegistry.RequestPermissionsResultListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f370903d;

    public c5(Activity activity) {
        this.f370903d = activity;
    }

    @Override // io.flutter.plugin.common.PluginRegistry.RequestPermissionsResultListener
    public final boolean onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoIPMPFlutterPlugin", "observePermission", null);
        int i17 = 0;
        if (i16 != 19) {
            return false;
        }
        Resources resources = com.tencent.mm.sdk.platformtools.a3.f181964e;
        Activity activity = this.f370903d;
        int length = permissions.length;
        int i18 = 0;
        while (i17 < length) {
            String str = permissions[i17];
            int i19 = i18 + 1;
            if (grantResults[i18] != 0) {
                tw4.e1.B(activity, resources.getString(kotlin.jvm.internal.o.b(str, "android.permission.CAMERA") ? R.string.hh8 : R.string.hhn), resources.getString(kotlin.jvm.internal.o.b(str, "android.permission.CAMERA") ? R.string.f46760aq2 : R.string.gv_), resources.getString(R.string.kct), resources.getString(R.string.f46425vi), false, new a5(activity), b5.f370859d);
                return true;
            }
            j85.h.f278564a.c();
            i17++;
            i18 = i19;
        }
        return true;
    }
}
