package d80;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import java.util.ArrayList;
import java.util.HashSet;

@cv4.b
/* loaded from: classes10.dex */
public final class d2 extends bv4.w implements e80.w0 {

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f208850d = new HashSet();

    /* JADX WARN: Removed duplicated region for block: B:18:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object aa(androidx.activity.ComponentActivity r12, com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider r13, kotlin.coroutines.Continuation r14) {
        /*
            r11 = this;
            kotlinx.coroutines.r r6 = new kotlinx.coroutines.r
            kotlin.coroutines.Continuation r14 = uh5.f.b(r14)
            r0 = 1
            r6.<init>(r14, r0)
            r6.j()
            d80.b2 r14 = new d80.b2
            r14.<init>(r6)
            boolean r1 = gp.b.h(r12, r0, r14)
            r2 = 0
            java.lang.String r7 = "MicroMsg.MediaOptService"
            r8 = 0
            if (r1 != 0) goto L5b
            boolean r1 = gp.b.D(r12, r14)
            if (r1 != 0) goto L5b
            boolean r1 = gp.b.w(r12, r14)
            if (r1 == 0) goto L29
            goto L5b
        L29:
            java.lang.Class<h70.j> r1 = h70.j.class
            bv4.m r1 = bv4.n0.c(r1)
            h70.j r1 = (h70.j) r1
            g70.f r1 = (g70.f) r1
            r1.getClass()
            java.lang.String r1 = "android.permission.CAMERA"
            r3 = 16
            java.lang.String r4 = ""
            boolean r1 = pp4.u.a(r12, r1, r3, r4, r4)
            if (r1 != 0) goto L4b
            java.lang.String r0 = "not get enough permission checkCamera"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r0, r2)
            r14.onClick(r2, r8)
            goto L60
        L4b:
            boolean r14 = com.tencent.mm.sdk.platformtools.x8.f182599a
            java.lang.String r14 = com.tencent.mm.sdk.platformtools.c4.b(r0)
            java.lang.Object[] r14 = new java.lang.Object[]{r14}
            java.lang.String r1 = "checkPermission %s"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r1, r14)
            goto L61
        L5b:
            java.lang.String r14 = "checkPermission, voip or multitalk running"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r14, r2)
        L60:
            r0 = r8
        L61:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r1 = "optRecord start ui:"
            r14.<init>(r1)
            r14.append(r12)
            java.lang.String r1 = " checkPermission:"
            r14.append(r1)
            r14.append(r0)
            java.lang.String r14 = r14.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r7, r14, r2)
            if (r0 != 0) goto L7d
            goto Le7
        L7d:
            kotlin.jvm.internal.h0 r14 = new kotlin.jvm.internal.h0
            r14.<init>()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "media_opt_"
            r0.<init>(r1)
            long r1 = java.lang.System.currentTimeMillis()
            r0.append(r1)
            java.lang.String r9 = r0.toString()
            d80.a2 r10 = new d80.a2
            r0 = r10
            r1 = r12
            r2 = r9
            r3 = r14
            r4 = r11
            r5 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "optLaunch key:"
            r0.<init>(r1)
            r0.append(r9)
            java.lang.String r0 = r0.toString()
            java.lang.Object[] r1 = new java.lang.Object[r8]
            com.tencent.mm.sdk.platformtools.m2.o(r7, r0, r1)
            boolean r0 = com.tencent.mm.ui.oj.Q()
            if (r0 != 0) goto Lbe
            boolean r0 = com.tencent.mm.ui.oj.A()
            if (r0 == 0) goto Lc3
        Lbe:
            java.util.HashSet r0 = r11.f208850d
            r0.add(r9)
        Lc3:
            androidx.activity.result.h r0 = r12.getActivityResultRegistry()
            d80.z1 r1 = new d80.z1
            r1.<init>(r8)
            androidx.activity.result.c r0 = r0.e(r9, r1, r10)
            r14.f292782d = r0
            s3.i r14 = new s3.i
            android.app.ActivityOptions r1 = s3.l.a()
            r14.<init>(r1)
            r0.a(r13, r14)
            r13 = 2130772174(0x7f0100ce, float:1.7147459E38)
            r14 = 2130772175(0x7f0100cf, float:1.714746E38)
            r12.overridePendingTransition(r13, r14)
        Le7:
            java.lang.Object r12 = r6.i()
            uh5.a r13 = uh5.a.f373049d
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: d80.d2.aa(androidx.activity.ComponentActivity, com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public boolean da(ComponentActivity ui6, Bundle bundle, androidx.activity.result.b callback) {
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (bundle == null) {
            return false;
        }
        Bundle bundle2 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle("android:support:activity-result") : null;
        if (bundle3 != null) {
            ui6.getActivityResultRegistry().c(bundle3);
            ArrayList<String> stringArrayList = bundle3.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList != null) {
                for (String str : stringArrayList) {
                    kotlin.jvm.internal.o.d(str);
                    if (wk5.i0.w(str, "media_opt_", false) && this.f208850d.contains(str)) {
                        ui6.getActivityResultRegistry().e(str, new z1(-1), new c2(str, this, callback));
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaOptService", "restoreCallback success key:".concat(str), null);
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
