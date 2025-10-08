package com.tencent.mm.plugin.sns.model;

import android.graphics.BitmapFactory;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import wq4.s84;

/* loaded from: classes4.dex */
public class t7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w7 f154934d;

    public t7(w7 w7Var) {
        this.f154934d = w7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        int i17;
        int i18;
        int i19;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.TimelineSmallPicStat$1");
        synchronized (this.f154934d) {
            int i26 = 0;
            char c16 = 1;
            try {
                try {
                    w7.a().size();
                    int iG = pw3.x0.G();
                    Iterator it = w7.a().keySet().iterator();
                    while (it.hasNext()) {
                        v7 v7Var = (v7) w7.a().get((String) it.next());
                        if (v7Var != null && v7Var.f154971i) {
                            if (v7Var.f154965c != -1 && v7Var.f154964b != -1 && v7Var.f154963a != -1) {
                                StringBuilder sb6 = new StringBuilder();
                                StringBuilder sb7 = new StringBuilder();
                                StringBuilder sb8 = new StringBuilder();
                                Iterator it5 = v7Var.f154970h.iterator();
                                int i27 = i26;
                                int i28 = i27;
                                while (it5.hasNext()) {
                                    u7 u7Var = (u7) v7Var.f154972j.get((String) it5.next());
                                    if (u7Var != null) {
                                        BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(u7Var.f154950c);
                                        if (optionsJ0 != null) {
                                            i19 = optionsJ0.outWidth;
                                            i18 = optionsJ0.outHeight;
                                        } else {
                                            i18 = i26;
                                            i19 = i18;
                                        }
                                        sb6.append(i19);
                                        sb6.append("|");
                                        sb7.append(i18);
                                        sb7.append("|");
                                        sb8.append(i26);
                                        sb8.append("|");
                                        int i29 = u7Var.f154951d;
                                        s84 s84Var = u7Var.f154949b;
                                        if (s84Var != null) {
                                            i27 = (int) (i27 + s84Var.f409683f);
                                        }
                                        i28 = i29;
                                    }
                                }
                                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                                Object[] objArr = new Object[13];
                                objArr[i26] = Integer.valueOf(v7Var.f154966d);
                                objArr[c16] = Long.valueOf(v7Var.f154964b);
                                objArr[2] = Long.valueOf(v7Var.f154965c);
                                objArr[3] = Integer.valueOf(v7Var.f154967e);
                                objArr[4] = Integer.valueOf(iG);
                                objArr[5] = Long.valueOf(v7Var.f154968f);
                                objArr[6] = Long.valueOf(v7Var.f154963a);
                                objArr[7] = sb6.toString();
                                objArr[8] = sb7.toString();
                                objArr[9] = sb8.toString();
                                objArr[10] = Integer.valueOf(i28);
                                objArr[11] = Integer.valueOf(i27);
                                objArr[12] = Long.valueOf(v7Var.f154969g);
                                g0Var.c(11600, objArr);
                            } else if (v7Var.f154963a != -1) {
                                v7Var.f154965c = System.currentTimeMillis() - v7Var.f154963a;
                                if (v7Var.f154966d == v7Var.f154967e) {
                                    v7Var.f154964b = 1L;
                                } else {
                                    v7Var.f154964b = 2L;
                                }
                                StringBuilder sb9 = new StringBuilder();
                                StringBuilder sb10 = new StringBuilder();
                                StringBuilder sb11 = new StringBuilder();
                                Iterator it6 = v7Var.f154970h.iterator();
                                int i36 = i26;
                                int i37 = i36;
                                while (it6.hasNext()) {
                                    u7 u7Var2 = (u7) v7Var.f154972j.get((String) it6.next());
                                    if (u7Var2 != null) {
                                        BitmapFactory.Options optionsJ02 = com.tencent.mm.sdk.platformtools.x.j0(u7Var2.f154950c);
                                        if (optionsJ02 != null) {
                                            i17 = optionsJ02.outWidth;
                                            i16 = optionsJ02.outHeight;
                                        } else {
                                            i16 = i26;
                                            i17 = i16;
                                        }
                                        sb9.append(i17);
                                        sb9.append("|");
                                        sb10.append(i16);
                                        sb10.append("|");
                                        sb11.append(i26);
                                        sb11.append("|");
                                        i37 = u7Var2.f154951d;
                                        s84 s84Var2 = u7Var2.f154949b;
                                        if (s84Var2 != null) {
                                            i36 = (int) (i36 + s84Var2.f409683f);
                                        }
                                    }
                                }
                                com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                                Object[] objArr2 = new Object[13];
                                objArr2[i26] = Integer.valueOf(v7Var.f154966d);
                                objArr2[1] = Long.valueOf(v7Var.f154964b);
                                objArr2[2] = Long.valueOf(v7Var.f154965c);
                                objArr2[3] = Integer.valueOf(v7Var.f154967e);
                                objArr2[4] = Integer.valueOf(iG);
                                objArr2[5] = Long.valueOf(v7Var.f154968f);
                                objArr2[6] = Long.valueOf(v7Var.f154963a);
                                objArr2[7] = sb9.toString();
                                objArr2[8] = sb10.toString();
                                objArr2[9] = sb11.toString();
                                objArr2[10] = Integer.valueOf(i37);
                                objArr2[11] = Integer.valueOf(i36);
                                objArr2[12] = Long.valueOf(v7Var.f154969g);
                                g0Var2.c(11600, objArr2);
                            }
                        }
                        i26 = 0;
                        c16 = 1;
                    }
                    w7.a().clear();
                    SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.model.TimelineSmallPicStat");
                    ConcurrentHashMap concurrentHashMap = w7.f154993b;
                    SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.model.TimelineSmallPicStat");
                    concurrentHashMap.clear();
                } finally {
                    SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.TimelineSmallPicStat$1");
                }
            } catch (Throwable th6) {
                SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.TimelineSmallPicStat$1");
            }
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.TimelineSmallPicStat$1");
    }
}
