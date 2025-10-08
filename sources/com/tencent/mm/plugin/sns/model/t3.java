package com.tencent.mm.plugin.sns.model;

import android.os.Looper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;

/* loaded from: classes4.dex */
public class t3 {

    /* renamed from: e */
    public static boolean f154925e;

    /* renamed from: f */
    public static final char[] f154926f = new char[36];

    /* renamed from: a */
    public boolean f154927a = false;

    /* renamed from: b */
    public long f154928b = 0;

    /* renamed from: c */
    public int f154929c = 0;

    /* renamed from: d */
    public final com.tencent.mm.sdk.platformtools.q3 f154930d = new r3(this, Looper.getMainLooper());

    static {
        int i16 = 0;
        int i17 = 48;
        while (i17 <= 57) {
            f154926f[i16] = (char) i17;
            i17++;
            i16++;
        }
        int i18 = 97;
        while (i18 <= 122) {
            f154926f[i16] = (char) i18;
            i18++;
            i16++;
        }
    }

    public static boolean a(String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
        SnsMethodCalculate.markStartTimeMs("delFileByTime", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
        boolean z16 = false;
        Iterator it = com.tencent.mm.vfs.w6.t(str, false).iterator();
        while (true) {
            if (!it.hasNext()) {
                SnsMethodCalculate.markEndTimeMs("delFileByTime", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
                z16 = true;
                break;
            }
            com.tencent.mm.vfs.x1 x1Var = (com.tencent.mm.vfs.x1) it.next();
            if (!f154925e) {
                SnsMethodCalculate.markEndTimeMs("delFileByTime", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
                break;
            }
            if (x1Var.f199918b != null && !x8.K0(str2) && str3 != null) {
                String str4 = x1Var.f199918b;
                if (str4.contains(str2) || str4.contains(str3)) {
                }
            }
            if (!x1Var.f199922f) {
                boolean z17 = x8.f182599a;
                if (System.currentTimeMillis() - x1Var.f199921e > 604800000) {
                    x1Var.a();
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.model.RemoveSnsTask");
        return z16;
    }
}
