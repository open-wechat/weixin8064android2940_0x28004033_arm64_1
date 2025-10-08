package com.tencent.mm.plugin.appbrand.launching;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import java.util.Calendar;

/* loaded from: classes8.dex */
public class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandInitConfigWC f79717d;

    public f0(AppBrandInitConfigWC appBrandInitConfigWC) {
        this.f79717d = appBrandInitConfigWC;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        AppBrandInitConfigWC appBrandInitConfigWC = this.f79717d;
        if (appBrandInitConfigWC.k()) {
            ((gj1.d) ((hj1.l) bv4.n0.c(hj1.l.class))).fa(hj1.b.f262050e);
            String strJ = rg0.j1.b().j();
            if (!TextUtils.isEmpty(strJ)) {
                String string = com.tencent.mm.sdk.platformtools.r4.G().getString("heavy_user_game_" + strJ, "");
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (TextUtils.isEmpty(string)) {
                    str = "0:" + jCurrentTimeMillis;
                } else {
                    String[] strArrSplit = string.split(":");
                    int iIntValue = Integer.valueOf(strArrSplit[0]).intValue();
                    long jLongValue = Long.valueOf(strArrSplit[1]).longValue();
                    Calendar calendar = Calendar.getInstance();
                    Calendar calendar2 = Calendar.getInstance();
                    calendar.setTimeInMillis(jLongValue);
                    calendar2.setTimeInMillis(jCurrentTimeMillis);
                    int actualMaximum = calendar2.get(6) - calendar.get(6);
                    if (actualMaximum < 0) {
                        actualMaximum += calendar.getActualMaximum(6);
                    }
                    str = (actualMaximum == 1 ? iIntValue + 1 : 0) + ":" + jCurrentTimeMillis;
                }
                com.tencent.mm.sdk.platformtools.r4 r4VarG = com.tencent.mm.sdk.platformtools.r4.G();
                r4VarG.getClass();
                r4VarG.putString("heavy_user_game_" + strJ, str);
            }
        }
        if (!appBrandInitConfigWC.U1) {
            ((gj1.d) ((hj1.l) bv4.n0.c(hj1.l.class))).fa(hj1.b.f262051f);
            if (!appBrandInitConfigWC.k()) {
                ((gj1.d) ((hj1.l) bv4.n0.c(hj1.l.class))).fa(hj1.b.f262052g);
            }
        }
        c71.b2.a(appBrandInitConfigWC.f72848d);
        if (appBrandInitConfigWC.d()) {
            ((gj1.d) ((hj1.l) bv4.n0.c(hj1.l.class))).fa(hj1.b.f262053h);
        }
    }
}
