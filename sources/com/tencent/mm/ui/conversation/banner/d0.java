package com.tencent.mm.ui.conversation.banner;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.PowerManager;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import tw4.e1;

/* loaded from: classes14.dex */
public abstract class d0 {
    /* JADX WARN: Removed duplicated region for block: B:111:0x02e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(android.content.Context r13) {
        /*
            Method dump skipped, instructions count: 761
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.banner.d0.a(android.content.Context):void");
    }

    public static void b(Context context) {
        boolean zIsIgnoringBatteryOptimizations;
        if (context == null) {
            return;
        }
        PowerManager powerManager = (PowerManager) a3.f181960a.getSystemService("power");
        try {
            zIsIgnoringBatteryOptimizations = powerManager.isIgnoringBatteryOptimizations(a3.f181960a.getPackageName());
            m2.j("MicroMsg.MsgDelayTipsBanner", "[oneliang]app is ignore:" + zIsIgnoringBatteryOptimizations, null);
            m2.j("MicroMsg.MsgDelayTipsBanner", "[oneliang]is device idle mode:" + powerManager.isDeviceIdleMode(), null);
        } catch (Exception unused) {
            m2.e("MicroMsg.MsgDelayTipsBanner", "[oneliang]ignoring battery optimizations check failure.use another way.", null);
        }
        char c16 = !zIsIgnoringBatteryOptimizations ? (char) 2 : (char) 3;
        if (c16 != 1) {
            if (c16 == 2) {
                m2.j("MicroMsg.MsgDelayTipsBanner", "[oneliang]need to add ignore", null);
                Intent data = new Intent("android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS").setData(Uri.parse("package:" + a3.f181960a.getPackageName()));
                data.setFlags(268435456);
                ArrayList arrayList = new ArrayList();
                arrayList.add(data);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/conversation/banner/MsgDelayTipsBanner", "showTips", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/ui/conversation/banner/MsgDelayTipsBanner", "showTips", "(Landroid/content/Context;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                return;
            }
            if (c16 != 3) {
                return;
            }
        }
        String str = Build.BRAND;
        int i16 = R.string.gz9;
        if (str != null) {
            if (str.toLowerCase().startsWith("samsung")) {
                i16 = R.string.gz_;
            } else if (str.toLowerCase().equalsIgnoreCase("huawei") && Build.VERSION.SDK_INT == 24) {
                i16 = R.string.gz8;
            }
        }
        if (i16 > 0) {
            e1.s(context, context.getString(i16), "", new b0());
        } else {
            m2.e("MicroMsg.MsgDelayTipsBanner", "[oneliang]impossible......", null);
        }
    }
}
