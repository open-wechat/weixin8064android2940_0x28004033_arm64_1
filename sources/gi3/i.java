package gi3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import wq4.vt2;

/* loaded from: classes6.dex */
public class i {

    /* renamed from: a */
    public static final i f247264a = new i();

    /* JADX WARN: Removed duplicated region for block: B:46:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.content.Intent a(android.app.Activity r5, java.lang.String r6, int r7) {
        /*
            r4 = this;
            java.lang.String r0 = "MicroMsg.VideoCaptureJumper"
            r1 = 0
            if (r7 != 0) goto L65
            boolean r7 = gp.b.g(r5)
            if (r7 != 0) goto L51
            boolean r7 = gp.b.C(r5)
            if (r7 != 0) goto L51
            boolean r7 = gp.b.v(r5)
            if (r7 == 0) goto L18
            goto L51
        L18:
            boolean r7 = r5 instanceof android.app.Activity
            if (r7 == 0) goto L3d
            java.lang.Class<h70.j> r7 = h70.j.class
            bv4.m r7 = bv4.n0.c(r7)
            h70.j r7 = (h70.j) r7
            g70.f r7 = (g70.f) r7
            r7.getClass()
            r7 = 16
            java.lang.String r2 = ""
            java.lang.String r3 = "android.permission.CAMERA"
            boolean r7 = pp4.u.a(r5, r3, r7, r2, r2)
            if (r7 != 0) goto L3d
            java.lang.String r7 = "not get enough permission checkCamera"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r7, r1)
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
            goto L59
        L3d:
            boolean r7 = com.tencent.mm.sdk.platformtools.x8.f182599a
            r7 = 1
            java.lang.String r7 = com.tencent.mm.sdk.platformtools.c4.b(r7)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r2 = "startStoryCapture %s"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r2, r7)
            java.lang.Boolean r7 = java.lang.Boolean.TRUE
            goto L59
        L51:
            java.lang.String r7 = "startStoryCapture, voip or multitalk running"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r7, r1)
            java.lang.Boolean r7 = java.lang.Boolean.FALSE
        L59:
            boolean r7 = r7.booleanValue()
            if (r7 != 0) goto L65
            java.lang.String r5 = "not get enough permission"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r5, r1)
            return r1
        L65:
            android.content.Intent r7 = new android.content.Intent     // Catch: java.lang.ClassNotFoundException -> L70
            java.lang.Class r6 = java.lang.Class.forName(r6)     // Catch: java.lang.ClassNotFoundException -> L70
            r7.<init>(r5, r6)     // Catch: java.lang.ClassNotFoundException -> L70
            r1 = r7
            goto L79
        L70:
            r5 = move-exception
            r6 = 0
            java.lang.Object[] r6 = new java.lang.Object[r6]
            java.lang.String r7 = "buildIntent failed!"
            com.tencent.mm.sdk.platformtools.m2.n(r0, r5, r7, r6)
        L79:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: gi3.i.a(android.app.Activity, java.lang.String, int):android.content.Intent");
    }

    public final void b(Context context, int i16, int i17) {
        if (i16 == -1 || i17 == -1) {
            return;
        }
        ((Activity) context).overridePendingTransition(i16, -1);
    }

    public boolean c(Context context, int i16, int i17, int i18, RecordConfigProvider recordConfigProvider) {
        Activity activity = (Activity) context;
        Intent intentA = a(activity, "com.tencent.mm.plugin.recordvideo.activity.MMRecordUI", 0);
        if (intentA == null) {
            return false;
        }
        intentA.putExtra("KEY_PARAMS_CONFIG", recordConfigProvider);
        intentA.putExtra("KEY_PARAMS_TO_WHERE", 0);
        intentA.putExtra("KEY_PARAMS_EXIT_ANIM", i18);
        m2.j("MicroMsg.VideoCaptureJumper", "configProvider: %s", recordConfigProvider);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intentA);
        Collections.reverse(arrayList);
        ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/jumper/VideoCaptureJumper", "jumpToCaptureViewForResult", "(Landroid/content/Context;IIILcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;)Z", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        b(context, i17, i18);
        return true;
    }

    public boolean d(Context context, int i16, int i17, int i18, RecordConfigProvider recordConfigProvider, int i19) {
        Activity activity = (Activity) context;
        Intent intentA = a(activity, "com.tencent.mm.plugin.recordvideo.activity.MMRecordUI", 0);
        if (intentA == null) {
            return false;
        }
        intentA.putExtra("KEY_PARAMS_CONFIG", recordConfigProvider);
        intentA.putExtra("KEY_PARAMS_TO_WHERE", 0);
        intentA.putExtra("KEY_PARAMS_EXIT_ANIM", i18);
        intentA.putExtra("KEY_PARAMS_SELECTED_BIZ_INT", i19);
        m2.j("MicroMsg.VideoCaptureJumper", "configProvider: %s", recordConfigProvider);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intentA);
        Collections.reverse(arrayList);
        ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/jumper/VideoCaptureJumper", "jumpToCaptureViewForResult", "(Landroid/content/Context;IIILcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;I)Z", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        b(context, i17, i18);
        return true;
    }

    public boolean e(Context context, int i16, int i17, int i18, RecordConfigProvider recordConfigProvider, int i19, int i26) {
        Activity activity = (Activity) context;
        Intent intentA = a(activity, "com.tencent.mm.plugin.recordvideo.activity.MMRecordUI", i26);
        if (intentA == null) {
            return false;
        }
        intentA.putExtra("KEY_PARAMS_CONFIG", recordConfigProvider);
        intentA.putExtra("KEY_PARAMS_EXIT_ANIM", i18);
        intentA.putExtra("KEY_PARAMS_SELECTED_BIZ_INT", i19);
        intentA.putExtra("KEY_PARAMS_TO_WHERE", i26);
        m2.j("MicroMsg.VideoCaptureJumper", "configProvider: %s", recordConfigProvider);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intentA);
        Collections.reverse(arrayList);
        ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/jumper/VideoCaptureJumper", "jumpToCaptureViewForResult", "(Landroid/content/Context;IIILcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;II)Z", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        b(context, i17, i18);
        return true;
    }

    public boolean f(Context context, int i16, int i17, int i18, RecordConfigProvider recordConfigProvider, int i19, int i26) {
        Activity activity = (Activity) context;
        Intent intentA = a(activity, "com.tencent.mm.plugin.recordvideo.activity.MMRecordUI", i19);
        if (intentA == null) {
            return false;
        }
        intentA.putExtra("KEY_PARAMS_CONFIG", recordConfigProvider);
        intentA.putExtra("KEY_PARAMS_TO_WHERE", i19);
        intentA.putExtra("KEY_PARAMS_SELECTED_BIZ_INT", i26);
        intentA.putExtra("KEY_PARAMS_EXIT_ANIM", i18);
        m2.j("MicroMsg.VideoCaptureJumper", "configProvider: %s", recordConfigProvider);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intentA);
        Collections.reverse(arrayList);
        ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/jumper/VideoCaptureJumper", "jumpToEditViewForResult", "(Landroid/content/Context;IIILcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;II)Z", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        b(context, i17, i18);
        return true;
    }

    public boolean g(Context context, int i16, int i17, int i18, RecordConfigProvider recordConfigProvider, int i19, int i26, boolean z16, vt2 vt2Var, boolean z17, boolean z18) {
        Activity activity = (Activity) context;
        Intent intentA = a(activity, "com.tencent.mm.mj_publisher.finder.movie_composing.MovieComposingUI", i19);
        if (intentA == null) {
            return false;
        }
        intentA.putExtra("KEY_PARAMS_CONFIG", recordConfigProvider);
        intentA.putExtra("KEY_PARAMS_TO_WHERE", i19);
        intentA.putExtra("KEY_PARAMS_SELECTED_BIZ_INT", i26);
        intentA.putExtra("KEY_PARAMS_EXIT_ANIM", i18);
        intentA.putExtra("KEY_FROM_SHOOT_COMPOSING", z16);
        intentA.putExtra("KEY_VIDEO_SOURCE_FROM_ALBUM", z17);
        intentA.putExtra("KEY_SHOOT_COMPOSING_ONLY_PREVIEW", z18);
        if (vt2Var != null) {
            try {
                intentA.putExtra("KEY_SHOOT_COMPOSING_TEMPLATE_INFO", vt2Var.toByteArray());
            } catch (IOException unused) {
                m2.e("MicroMsg.VideoCaptureJumper", "jumpToMJMovieComposingForResult, templateInfo.toByteArray() failed", null);
            }
        }
        m2.j("MicroMsg.VideoCaptureJumper", "configProvider: %s", recordConfigProvider);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(intentA);
        Collections.reverse(arrayList);
        ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/jumper/VideoCaptureJumper", "jumpToMJMovieComposingForResult", "(Landroid/content/Context;IIILcom/tencent/mm/plugin/recordvideo/jumper/RecordConfigProvider;IIZLcom/tencent/mm/protocal/protobuf/FinderVideoTemplateInfo;ZZ)Z", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        b(context, i17, i18);
        return true;
    }
}
