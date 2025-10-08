package rj2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.webkit.ValueCallback;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.finder.service.l3;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.ui.FinderCropAvatarUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import fk2.k2;
import iw1.d0;
import iw1.e0;
import j11.w0;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import pp2.b8;
import rg0.j1;

/* loaded from: classes2.dex */
public final class t {

    /* renamed from: a */
    public static final t f346601a = new t();

    public static void f(t tVar, Context context, String str, String str2, int i16, ValueCallback valueCallback, int i17, Object obj) {
        if ((i17 & 8) != 0) {
            i16 = s51.a.CTRL_INDEX;
        }
        if ((i17 & 16) != 0) {
            valueCallback = null;
        }
        tVar.getClass();
        if (str.length() == 0) {
            return;
        }
        w0 w0Var = new w0();
        w0Var.f275952b = str;
        w0Var.f275960f = str2;
        w0Var.f275954c = 0;
        w0Var.f275967k = i16;
        w0Var.f275971o = valueCallback;
        w0Var.L = true;
        m2.j("Finder.PublishRouterApi", "appId: " + str + ", enterPath: " + w0Var.f275960f, null);
        ((oc) ((b5) n0.c(b5.class))).Ia(context, w0Var);
    }

    public void a(Activity context, Intent intent, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        intent.setClass(context, FinderCropAvatarUI.class);
        intent.putExtra("key_result_file_name", "finder_avatar.tmp");
        intent.putExtra("key_crop_source", 1);
        np2.c.c(context, intent);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/publish/PublishRouterApi", "enterCropAvatarUI", "(Landroid/app/Activity;Landroid/content/Intent;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    public void b(Context context, Intent intent, int i16, int i17, Boolean bool, Integer num, int i18) {
        boolean z16;
        kotlin.jvm.internal.o.g(context, "context");
        Intent intent2 = intent == null ? new Intent() : intent;
        boolean z17 = context instanceof Activity;
        Intent intent3 = !z17 ? intent2 : null;
        if (intent3 != null) {
            intent3.addFlags(268435456);
        }
        intent2.setClassName(context, "com.tencent.mm.plugin.finder.ui.FinderAlbumUI");
        a20 a20Var = a20.f118939a;
        if (((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_finder_is_user_vlog_mode, 1) != 1) {
            String str = z.f182616a;
            z16 = false;
        } else {
            z16 = true;
        }
        if (!z16) {
            intent2.putExtra("key_can_select_video_and_pic", true);
        }
        intent2.putExtra("is_hide_album_footer", true);
        intent2.putExtra("show_header_view", false);
        intent2.putExtra("max_select_count", i17);
        intent2.putExtra("query_source_type", i18);
        intent2.putExtra("query_media_type", i16);
        intent2.putExtra("album_video_max_duration", a20Var.e1());
        intent2.putExtra("album_video_min_duration", a20Var.f1().f66758i);
        intent2.putExtra("key_max_video_duration", ((p) ((w00.e) n0.c(w00.e.class))).Ca() - 1);
        if (!kotlin.jvm.internal.o.b(bool, Boolean.TRUE) || !z17) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent2);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/publish/PublishRouterApi", "enterFinderPostAlbumUI", "(Landroid/content/Context;Landroid/content/Intent;IILjava/lang/Boolean;Ljava/lang/Integer;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/finder/publish/PublishRouterApi", "enterFinderPostAlbumUI", "(Landroid/content/Context;Landroid/content/Intent;IILjava/lang/Boolean;Ljava/lang/Integer;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        Activity activity = (Activity) context;
        int iIntValue = num != null ? num.intValue() : -1;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(iIntValue));
        arrayList2.add(intent2);
        Collections.reverse(arrayList2);
        ie0.a.k(activity, arrayList2.toArray(), "com/tencent/mm/plugin/finder/publish/PublishRouterApi", "enterFinderPostAlbumUI", "(Landroid/content/Context;Landroid/content/Intent;IILjava/lang/Boolean;Ljava/lang/Integer;I)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0082 A[Catch: f -> 0x0095, TryCatch #0 {f -> 0x0095, blocks: (B:66:0x001a, B:68:0x0024, B:70:0x002f, B:72:0x003e, B:74:0x0044, B:83:0x0074, B:85:0x007a, B:90:0x0089, B:88:0x0082, B:89:0x0086, B:81:0x0052, B:82:0x0056, B:69:0x002a), top: B:122:0x001a }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0086 A[Catch: f -> 0x0095, TryCatch #0 {f -> 0x0095, blocks: (B:66:0x001a, B:68:0x0024, B:70:0x002f, B:72:0x003e, B:74:0x0044, B:83:0x0074, B:85:0x007a, B:90:0x0089, B:88:0x0082, B:89:0x0086, B:81:0x0052, B:82:0x0056, B:69:0x002a), top: B:122:0x001a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(android.content.Context r14, android.content.Intent r15) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rj2.t.c(android.content.Context, android.content.Intent):void");
    }

    public final void d(Intent intent, Context context, int i16) {
        Activity activityYa;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j1.b().j());
        sb6.append('_');
        boolean z16 = x8.f182599a;
        sb6.append(System.currentTimeMillis());
        intent.putExtra("post_id", sb6.toString());
        k2 k2Var = k2.f230402a;
        k2Var.V(k2Var.i(context, i16, false));
        if (!(context instanceof Activity) && (activityYa = ((l3) ((b8) n0.c(b8.class))).ya()) != null) {
            context = activityYa;
        }
        if (context == null) {
            context = a3.f181960a;
        }
        kotlin.jvm.internal.o.d(context);
        c(context, intent);
    }

    public void e(Activity context, Intent intent, int i16, boolean z16, int i17) throws JSONException {
        boolean z17;
        kotlin.jvm.internal.o.g(context, "context");
        if (intent == null) {
            intent = new Intent();
        }
        intent.setClassName(context, "com.tencent.mm.plugin.finder.ui.FinderAlbumUI");
        a20 a20Var = a20.f118939a;
        if (((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_finder_is_user_vlog_mode, 1) != 1) {
            String str = z.f182616a;
            z17 = false;
        } else {
            z17 = true;
        }
        if (!z17) {
            intent.putExtra("key_can_select_video_and_pic", true);
        }
        intent.putExtra("show_header_view", z16);
        intent.putExtra("query_source_type", 32);
        intent.putExtra("query_media_type", i16);
        intent.putExtra("album_video_max_duration", a20Var.e1());
        intent.putExtra("album_video_min_duration", a20Var.f1().f66758i);
        intent.putExtra("key_max_video_duration", 300);
        jz.f126821y1.c(context, intent);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.k(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/publish/PublishRouterApi", "enterFinderTemplateAlbumUI", "(Landroid/app/Activity;Landroid/content/Intent;IZI)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
    }
}
