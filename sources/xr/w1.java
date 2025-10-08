package xr;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.app.h9;
import h21.q3;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.atomic.AtomicBoolean;
import yr.x3;

@cv4.b
/* loaded from: classes8.dex */
public class w1 extends bv4.w implements x3 {

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f427180d = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentSkipListSet f427181e = new ConcurrentSkipListSet(new w1$$a());

    /* JADX WARN: Removed duplicated region for block: B:16:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.appbrand.appusage.AppBrandRecentTaskInfo aa(java.lang.String r12) {
        /*
            r11 = this;
            com.tencent.mm.plugin.appbrand.appusage.f3 r0 = com.tencent.mm.plugin.appbrand.app.h9.Na()
            r1 = 0
            if (r0 != 0) goto L9
            goto L77
        L9:
            com.tencent.mm.plugin.appbrand.appusage.f3 r0 = com.tencent.mm.plugin.appbrand.app.h9.Na()
            r0.getClass()
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r12)
            if (r2 == 0) goto L17
            goto L3e
        L17:
            ht4.i0 r3 = r0.f72026e
            java.lang.String r4 = "AppBrandLauncherLayoutItem"
            r5 = 0
            java.util.Locale r0 = java.util.Locale.US
            java.lang.String r2 = "scene"
            java.lang.String r6 = "recordId"
            java.lang.Object[] r2 = new java.lang.Object[]{r2, r6}
            java.lang.String r6 = "%s=? and %s=?"
            java.lang.String r6 = java.lang.String.format(r0, r6, r2)
            r0 = 2
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String[] r7 = new java.lang.String[]{r0, r12}
            r8 = 0
            r9 = 0
            r10 = 0
            android.database.Cursor r12 = r3.l(r4, r5, r6, r7, r8, r9, r10)
            if (r12 != 0) goto L40
        L3e:
            r2 = r1
            goto L73
        L40:
            boolean r0 = r12.moveToFirst()
            if (r0 == 0) goto L6f
            com.tencent.mm.plugin.appbrand.appusage.c3 r0 = new com.tencent.mm.plugin.appbrand.appusage.c3
            r0.<init>()
            r0.convertFrom(r12)
            java.lang.String r2 = r0.field_brandId
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r2 != 0) goto L6f
            int r2 = r0.field_recordId
            java.lang.String r3 = java.lang.String.valueOf(r2)
            java.lang.String r4 = r0.field_brandId
            int r5 = r0.field_versionType
            long r6 = r0.field_updateTime
            boolean r8 = r0.field_usedInThirdPartyAppRecently
            java.lang.String r9 = r0.field_thirdPartyAppUsingDesc
            com.tencent.mm.plugin.appbrand.appusage.AppBrandRecentTaskInfo r2 = h21.q3.b(r3, r4, r5, r6, r8, r9)
            java.lang.String r0 = r0.field_appPath
            r2.f71959i = r0
            goto L70
        L6f:
            r2 = r1
        L70:
            r12.close()
        L73:
            if (r2 != 0) goto L76
            goto L77
        L76:
            r1 = r2
        L77:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: xr.w1.aa(java.lang.String):com.tencent.mm.plugin.appbrand.appusage.AppBrandRecentTaskInfo");
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        this.f427180d.set(true);
        q3.f().add(a31.p.f903d);
        while (true) {
            ConcurrentSkipListSet concurrentSkipListSet = this.f427181e;
            if (concurrentSkipListSet.isEmpty()) {
                return;
            }
            ht4.o0 o0Var = (ht4.o0) concurrentSkipListSet.pollFirst();
            if (o0Var != null && h9.Na() != null) {
                h9.Na().add(o0Var);
            }
        }
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        Object obj;
        super.onAccountReleased(context);
        this.f427180d.set(false);
        try {
            v55.x0 x0Var = q3.f258340e;
            synchronized (x0Var) {
                obj = x0Var.f379001c;
            }
            q3 q3Var = (q3) obj;
            if (q3Var != null) {
                q3Var.remove(a31.p.f903d);
            }
        } catch (Throwable unused) {
        }
    }
}
