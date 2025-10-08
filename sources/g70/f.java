package g70;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import bv4.w;
import com.tencent.mm.pluginsdk.permission.RequestFloatWindowPermissionDialog;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import h70.i;
import h70.j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import pp4.b0;
import pp4.f0;
import pp4.l;
import pp4.m;
import pp4.u;

@cv4.b
/* loaded from: classes8.dex */
public class f extends w implements j, i {
    public void Ba(pp4.a aVar) {
        f0 f0Var = RequestFloatWindowPermissionDialog.f179226h;
        if (f0Var == null || f0Var.f329715a != aVar) {
            return;
        }
        m2.j("MicroMsg.RequestFloatWindowPermissionDialog", "removeCallback", null);
        RequestFloatWindowPermissionDialog.f179226h.d();
    }

    public void Ca(int i16, b0 b0Var, String str) {
        u.j(a3.f181960a, i16, b0Var, new String[]{str}, null, null);
    }

    public void Fa(Context context, int i16, String str, pp4.a aVar, String str2) {
        RequestFloatWindowPermissionDialog.I6(context, i16, str, aVar, true, false, str2);
    }

    public boolean aa(Context context) {
        if (context == null) {
            context = a3.f181960a;
        }
        return Build.VERSION.SDK_INT >= 34 && context.getApplicationInfo().targetSdkVersion >= 34 && u3.j.a(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0 && u3.j.a(context, "android.permission.READ_MEDIA_IMAGES") != 0 && u3.j.a(context, "android.permission.READ_MEDIA_VIDEO") != 0;
    }

    public boolean da(Activity activity, String str, int i16, String str2, String str3) {
        return u.a(activity, str, i16, str2, str3);
    }

    public boolean fa(Context context, String str, int i16, String str2, String str3, b0 b0Var) {
        HashMap map = u.f329728a;
        try {
            if (u3.j.a(context, str) == 0) {
                return true;
            }
            u.j(context, i16, b0Var, new String[]{str}, str2, str3);
            return false;
        } catch (Exception e16) {
            m2.e("MicroMsg.MPermissionUtil", "check mpermission exception:%s.", e16);
            return true;
        }
    }

    public boolean ga(Activity activity, String[] strArr, int i16, String str, String str2) {
        return ma(activity, strArr, i16, str, str2, null);
    }

    public boolean ma(Activity activity, String[] strArr, int i16, String str, String str2, String str3) {
        int i17;
        boolean zB;
        HashMap map = u.f329728a;
        m2.j("MicroMsg.MPermissionUtil", "[checkPermissions]", null);
        if (strArr == null) {
            return true;
        }
        try {
            ArrayList arrayList = new ArrayList(Arrays.asList(strArr));
            if ((arrayList.contains("android.permission.READ_EXTERNAL_STORAGE") || arrayList.contains("android.permission.WRITE_EXTERNAL_STORAGE")) && (i17 = Build.VERSION.SDK_INT) >= 33 && activity.getApplicationInfo().targetSdkVersion >= 33) {
                arrayList.removeAll(Arrays.asList("android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"));
                if (i17 >= 34 && activity.getApplicationInfo().targetSdkVersion >= 34) {
                    arrayList.add("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
                }
                arrayList.add("android.permission.READ_MEDIA_IMAGES");
                arrayList.add("android.permission.READ_MEDIA_VIDEO");
                zB = yn.e.b(activity);
            } else {
                zB = false;
            }
            char c16 = 0;
            for (int i18 = 0; i18 < arrayList.size(); i18++) {
                if (((String) arrayList.get(i18)).equals("android.permission.WRITE_EXTERNAL_STORAGE") && Build.VERSION.SDK_INT > 30) {
                    arrayList.set(i18, "android.permission.READ_EXTERNAL_STORAGE");
                }
                c16 = !u.e(activity, (String) arrayList.get(i18)) ? '\uffff' : (char) 0;
                if (c16 != 0) {
                    break;
                }
            }
            if (c16 != 0) {
                u.k(activity, i16, new m(activity), strArr, str, str2, null, str3);
                return false;
            }
            if (!zB) {
                return true;
            }
            m2.j("MicroMsg.MPermissionUtil", "isParticleMediaAccess", null);
            u.k(activity, i16, new l(activity), strArr, str, str2, null, str3);
            return true;
        } catch (Exception e16) {
            m2.e("MicroMsg.MPermissionUtil", "check mpermission exception:%s.", e16);
            return true;
        }
    }

    public void sa(Activity activity, int i16) {
        HashMap map = u.f329728a;
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse("package:" + activity.getPackageName()));
        intent.addFlags(268435456);
        if (x8.I0(activity, intent, true, false)) {
            try {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i16));
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/pluginsdk/permission/MPermissionUtil", "gotoSystemAppMgrUI", "(Landroid/app/Activity;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
            } catch (Exception e16) {
                m2.n("MicroMsg.MPermissionUtil", e16, "", new Object[0]);
            }
        }
    }

    public boolean ya(Context context) {
        HashMap map = u.f329728a;
        return yn.e.f(context);
    }
}
