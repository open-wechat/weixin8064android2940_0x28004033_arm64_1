package qr2;

import android.app.Activity;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.voip.model.d0;
import com.tencent.mm.sdk.platformtools.a3;
import io.flutter.plugin.common.PluginRegistry;
import tw4.e1;
import yc4.v;

/* loaded from: classes12.dex */
public final class j implements PluginRegistry.RequestPermissionsResultListener {

    /* renamed from: d */
    public final /* synthetic */ Activity f339339d;

    /* renamed from: e */
    public final /* synthetic */ t f339340e;

    public j(Activity activity, t tVar) {
        this.f339339d = activity;
        this.f339340e = tVar;
    }

    @Override // io.flutter.plugin.common.PluginRegistry.RequestPermissionsResultListener
    public final boolean onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        int i17 = 0;
        if (i16 != 19) {
            return false;
        }
        Resources resources = a3.f181964e;
        Activity activity = this.f339339d;
        t tVar = this.f339340e;
        int length = permissions.length;
        int i18 = 0;
        while (i17 < length) {
            String str = permissions[i17];
            int i19 = i18 + 1;
            if (grantResults[i18] != 0) {
                e1.B(activity, resources.getString(kotlin.jvm.internal.o.b(str, "android.permission.CAMERA") ? R.string.hh8 : R.string.hhn), resources.getString(kotlin.jvm.internal.o.b(str, "android.permission.CAMERA") ? R.string.aq2 : R.string.gv_), resources.getString(R.string.kct), resources.getString(R.string.vi), false, new h(activity), new i(tVar));
                return true;
            }
            if (v.fa().f166575b != null) {
                d0 d0Var = (d0) v.fa().f166575b;
                d0Var.getClass();
                v.fa().b(d0Var.f166331p, d0Var.f166337s, false, d0Var.f166339u);
            }
            i17++;
            i18 = i19;
        }
        return true;
    }
}
