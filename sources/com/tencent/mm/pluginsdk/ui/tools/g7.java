package com.tencent.mm.pluginsdk.ui.tools;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.hardcoder.WXHardCoderJNI;
import com.tencent.mm.plugin.mmsight.SightParams;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public abstract class g7 {

    /* renamed from: a */
    public static String f181202a;

    public static void a(String str, Context context) {
        ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).aa(context, str, new f7(context));
    }

    public static String b(Context context, Intent intent, String str) {
        if (f181202a == null) {
            f181202a = context.getSharedPreferences("system_config_prefs", 0).getString("camera_file_path", null);
        }
        if (!com.tencent.mm.vfs.w6.k(f181202a)) {
            f181202a = com.tencent.mm.ui.tools.p0.b(context, intent, str);
        }
        mt4.c.f(f181202a, context);
        return f181202a;
    }

    public static void c(Activity activity, int i16, int i17, int i18, int i19, boolean z16, Intent intent) {
        Bundle extras;
        Intent intent2 = new Intent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            intent2.putExtras(extras);
        }
        intent2.putExtra("max_select_count", i17);
        intent2.putExtra("query_source_type", i18);
        intent2.putExtra("query_media_type", i19);
        intent2.putExtra("show_header_view", z16);
        intent2.addFlags(67108864);
        oq4.l.n(activity, "gallery", ".ui.GalleryEntryUI", intent2, i16);
    }

    public static void d(Activity activity, int i16, int i17, int i18, Intent intent) {
        e(activity, i16, i17, i18, intent, true);
    }

    public static void e(Activity activity, int i16, int i17, int i18, Intent intent, boolean z16) {
        Bundle extras;
        Intent intent2 = new Intent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            intent2.putExtras(extras);
        }
        intent2.putExtra("max_select_count", i17);
        intent2.putExtra("query_source_type", i18);
        intent2.putExtra("need_to_clear_top", z16);
        if (z16) {
            intent2.addFlags(67108864);
        }
        oq4.l.n(activity, "gallery", ".ui.GalleryEntryUI", intent2, i16);
    }

    public static void f(Fragment fragment, int i16, int i17, int i18, int i19, String str, String str2, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TakePhotoUtil", "summerhardcoder startPerformance[%s]", Integer.valueOf(WXHardCoderJNI.getInstance().startPerformance(true, 0, 1, 1, 0, 2000, 706, 4L, "MicroMsg.TakePhotoUtil")));
        Intent intent2 = intent == null ? new Intent() : intent;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            intent2.putExtra("GalleryUI_FromUser", str);
            intent2.putExtra("GalleryUI_ToUser", str2);
        }
        intent2.putExtra("max_select_count", i17);
        intent2.putExtra("query_source_type", i18);
        intent2.putExtra("query_media_type", i19);
        boolean z16 = yy0.o1.f440449a;
        intent2.putExtra("show_header_view", false);
        intent2.addFlags(67108864);
        intent2.putExtra("animation_push_up_in", true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TakePhotoUtil", "selectPicFromMMGallery: requestCode:%s", Integer.valueOf(i16));
        if (i16 == -1) {
            oq4.l.j(fragment.getContext(), "gallery", ".ui.AlbumPreviewUI", intent2, null);
        } else {
            oq4.l.p(fragment, "gallery", ".ui.AlbumPreviewUI", intent2, i16);
        }
    }

    public static boolean g(Activity activity, int i16, Intent intent) {
        d(activity, i16, 1, 0, intent);
        return true;
    }

    public static void h(Activity activity, String str, int i16, int i17, int i18, int i19, boolean z16) {
        com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(str));
        if (r6Var.m()) {
            r6Var.l();
        }
        Intent intent = new Intent();
        intent.putExtra("output", com.tencent.mm.sdk.platformtools.i1.b(activity, r6Var));
        intent.putExtra("android.intent.extra.videoQuality", i19);
        intent.putExtra("android.intent.extras.CAMERA_FACING", z16 ? 1 : 0);
        if (i17 > 0) {
            intent.putExtra("android.intent.extra.durationLimit", i17);
        }
        if (i18 > 0) {
            intent.putExtra("android.intent.extra.sizeLimit", i18);
        }
        intent.setAction("android.media.action.VIDEO_CAPTURE");
        intent.addCategory("android.intent.category.DEFAULT");
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/tools/TakePhotoUtil", "selectVideoFromSys", "(Landroid/app/Activity;Ljava/lang/String;IIIIZ)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public static boolean i(Context context, int i16, Intent intent, int i17, int i18) {
        j(context, i16, intent, i17, "", i18, "");
        return true;
    }

    public static boolean j(Context context, int i16, Intent intent, int i17, String str, int i18, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TakePhotoUtil", "summerhardcoder startPerformance[%s]", Integer.valueOf(WXHardCoderJNI.getInstance().startPerformance(true, 0, 1, 1, 0, 2000, 707, 4L, "MicroMsg.TakePhotoUtil")));
        SightParams sightParams = intent != null ? (SightParams) intent.getParcelableExtra("KEY_SIGHT_PARAMS") : null;
        if (sightParams == null) {
            sightParams = new SightParams(i17, i18);
        }
        sightParams.f140024q = str2;
        intent.putExtra("KEY_SIGHT_PARAMS", sightParams);
        if (i17 == 1) {
            String strA = aw0.a3.a(str);
            sightParams.a(strA, ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(null, v55.w.f378991s, strA, true), ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(null, strA, true), mt4.c.d() + String.format("%s%d.%s", "capture", Long.valueOf(System.currentTimeMillis()), "jpg"));
        }
        intent.putExtra("KEY_SIGHT_PARAMS", sightParams);
        oq4.l.n(context, "mmsight", ".ui.SightCaptureUI", intent, i16);
        if (context instanceof Activity) {
            ((Activity) context).overridePendingTransition(R.anim.e0, -1);
        }
        return true;
    }

    public static boolean k(Activity activity, String str, String str2, int i16) {
        boolean z16 = false;
        if (!gp.b.g(activity) && !gp.b.v(activity) && !gp.b.e(activity)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TakePhotoUtil", "summerhardcoder startPerformance[%s]", Integer.valueOf(WXHardCoderJNI.getInstance().startPerformance(true, 0, 1, 1, 0, 2000, 707, 4L, "MicroMsg.TakePhotoUtil")));
            f181202a = com.tencent.mm.vfs.w6.i(str + str2, true);
            StringBuilder sb6 = new StringBuilder("takePhotoFromSys(), filePath = ");
            sb6.append(f181202a);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TakePhotoUtil", sb6.toString(), null);
            String str3 = f181202a;
            SharedPreferences.Editor editorEdit = activity.getSharedPreferences("system_config_prefs", 0).edit();
            editorEdit.putString("camera_file_path", str3);
            editorEdit.commit();
            Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
            com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a(str));
            if (!r6Var.m()) {
                try {
                    r6Var.H();
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TakePhotoUtil", e16, "", new Object[0]);
                }
            }
            if (r6Var.m()) {
                Uri uriB = com.tencent.mm.sdk.platformtools.i1.b(activity, new com.tencent.mm.vfs.r6(f181202a));
                intent.addFlags(2);
                intent.putExtra("output", uriB);
                try {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(i16));
                    arrayList.add(intent);
                    Collections.reverse(arrayList);
                    ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/tools/TakePhotoUtil", "takePhotoFromSys", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;I)Z", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TakePhotoUtil", "takePhotoFromSys()", null);
                    z16 = true;
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TakePhotoUtil", "takePhotoFromSys(), " + e17.getMessage(), null);
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TakePhotoUtil", "takePhotoFromSys(), dir not exist. ".concat(str), null);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TakePhotoUtil", "takePhoto(), dir = [%s], filename = [%s], cmd = [%s], result = [%s]", str, str2, Integer.valueOf(i16), Boolean.valueOf(z16));
        return z16;
    }
}
