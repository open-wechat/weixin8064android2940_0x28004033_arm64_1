package ue;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.utils.j0;
import com.tencent.mm.plugin.appbrand.utils.o0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ib1.e1;
import ib1.m0;
import ib1.n0;
import java.util.Arrays;
import java.util.List;
import ph5.c0;

/* loaded from: classes8.dex */
public abstract class u {

    /* renamed from: a */
    public static final List f372545a = Arrays.asList("android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT", "android.permission.BLUETOOTH_ADVERTISE");

    /* renamed from: b */
    public static n0 f372546b = null;

    /* renamed from: c */
    public static w f372547c;

    public static boolean a(Activity activity, final com.tencent.mm.plugin.appbrand.jsapi.l lVar, final String str, final int i16, String str2, String str3) {
        String str4;
        n0 n0Var;
        int i17 = Build.VERSION.SDK_INT;
        if (!f372545a.contains(str) && (n0Var = f372546b) != null && lVar != null) {
            if (((j0) n0Var).b(activity, lVar, str)) {
                return true;
            }
            ((j0) f372546b).c(activity, lVar, str, new m0() { // from class: ue.u$$a
                @Override // ib1.m0
                public final void a(int i18) {
                    e1.d(lVar.getAppId(), i16, new String[]{str}, new int[]{i18}, false);
                }
            });
            return false;
        }
        if (f372547c == null) {
            try {
                if (u3.j.a(activity, str) == 0) {
                    return true;
                }
                if (x8.K0(str3)) {
                    s3.h.d(activity, new String[]{str}, i16);
                } else {
                    v vVar = new v(activity, str, i16);
                    String string = activity.getString(R.string.hhh);
                    String string2 = activity.getString(R.string.hhg);
                    AlertDialog.Builder builder = new AlertDialog.Builder(activity);
                    builder.setMessage(str3).setTitle(str2).setCancelable(false).setPositiveButton(string, vVar).setNegativeButton(string2, (DialogInterface.OnClickListener) null);
                    builder.show();
                }
                return false;
            } catch (Exception e16) {
                m2.e("Luggage.PermissionUtil", "check mpermission exception:%s.", e16);
                return true;
            }
        }
        if (i17 >= 31 && c0.i("android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT", "android.permission.BLUETOOTH_ADVERTISE").contains(str) && (lVar instanceof t8)) {
            oh5.g gVar = o0.f85272a;
            String str5 = je.b.a((com.tencent.mm.plugin.appbrand.jsapi.c0) lVar).f72849e;
            String str6 = str5 != null ? str5 : "";
            String string3 = a3.f181964e.getString(R.string.m6w);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            String str7 = String.format(string3, Arrays.copyOf(new Object[]{str6}, 1));
            kotlin.jvm.internal.o.f(str7, "format(...)");
            str4 = str7;
        } else {
            str4 = "";
        }
        g70.f fVar = (g70.f) ((h70.j) bv4.n0.c(h70.j.class));
        fVar.getClass();
        boolean zD = pp4.u.d(activity, str, true);
        if (!zD) {
            pp4.u.k(activity, i16, new g70.e(fVar, activity), new String[]{str}, str2, str3, str4, null);
        }
        return zD;
    }

    public static boolean b(Context context, com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str) {
        n0 n0Var;
        int i16;
        if (str.equals("android.permission.WRITE_EXTERNAL_STORAGE") && Build.VERSION.SDK_INT > 30) {
            str = "android.permission.READ_EXTERNAL_STORAGE";
        }
        if ("android.permission.READ_EXTERNAL_STORAGE".equals(str) && (i16 = Build.VERSION.SDK_INT) >= 33) {
            if (i16 < 33 || !(u3.j.a(context, "android.permission.READ_MEDIA_IMAGES") == 0 || u3.j.a(context, "android.permission.READ_MEDIA_VIDEO") == 0)) {
                return (i16 >= 34 && u3.j.a(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0) || u3.j.a(context, "android.permission.READ_EXTERNAL_STORAGE") == 0;
            }
            return true;
        }
        if (!f372545a.contains(str) && (n0Var = f372546b) != null && lVar != null) {
            n0Var.getClass();
            return ((j0) f372546b).b(context, lVar, str);
        }
        try {
            return u3.j.a(context, str) == 0;
        } catch (Exception e16) {
            m2.e("Luggage.PermissionUtil", "check mpermission exception:%s.", e16);
            return false;
        }
    }
}
