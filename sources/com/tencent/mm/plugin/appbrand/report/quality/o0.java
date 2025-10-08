package com.tencent.mm.plugin.appbrand.report.quality;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes8.dex */
public class o0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f83167d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f83168e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f83169f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f83170g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f83171h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f83172i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f83173m;

    public o0(String str, int i16, int i17, String str2, int i18, int i19, int i26) {
        this.f83167d = str;
        this.f83168e = i16;
        this.f83169f = i17;
        this.f83170g = str2;
        this.f83171h = i18;
        this.f83172i = i19;
        this.f83173m = i26;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        r0 r0Var = (r0) ((HashMap) r0.f83218m).get(this.f83167d);
        if (r0Var == null) {
            return;
        }
        Map map = r0Var.f83226g;
        int i17 = this.f83168e;
        Integer numValueOf = Integer.valueOf(i17);
        Integer num = (Integer) ((HashMap) map).get(Integer.valueOf(i17));
        int i18 = 0;
        int i19 = 1;
        ((HashMap) map).put(numValueOf, Integer.valueOf((num == null ? 0 : num.intValue()) + 1));
        boolean zB = ne.j0.f310591a.b();
        int i26 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) r0Var.f83225f;
            if (i26 >= arrayList.size()) {
                return;
            }
            q0 q0Var = (q0) arrayList.get(i26);
            int i27 = q0Var.f83182a;
            switch (i27) {
                case 1:
                    i16 = i19;
                    break;
                case 2:
                    i16 = 2;
                    break;
                case 3:
                    i16 = 3;
                    break;
                case 4:
                    i16 = 4;
                    break;
                case 5:
                    i16 = 5;
                    break;
                case 6:
                    i16 = 6;
                    break;
                case 7:
                    i16 = 7;
                    break;
                default:
                    i16 = i18;
                    break;
            }
            Locale locale = Locale.US;
            Object[] objArr = new Object[28];
            objArr[i18] = r0Var.f83220a;
            objArr[i19] = r0Var.f83221b;
            objArr[2] = r0Var.f83222c;
            objArr[3] = r0Var.f83224e;
            objArr[4] = Integer.valueOf(i17);
            Integer num2 = (Integer) ((HashMap) map).get(Integer.valueOf(i17));
            objArr[5] = Integer.valueOf(num2 == null ? i18 : num2.intValue());
            objArr[6] = Integer.valueOf(i27);
            objArr[7] = Integer.valueOf(q0Var.f83183b);
            l1 l1Var = i1.f83120a;
            l1Var.getClass();
            boolean z16 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - l1Var.f83152d > 1000) {
                l1Var.a();
                l1Var.f83152d = jCurrentTimeMillis;
            }
            int i28 = i16;
            objArr[8] = Integer.valueOf(l1Var.b(i28).f83148d);
            k1 k1VarB = l1Var.b(i28);
            objArr[9] = Integer.valueOf(k1VarB.f83145a / k1VarB.f83147c);
            objArr[10] = Integer.valueOf(l1Var.b(i28).f83146b);
            objArr[11] = Integer.valueOf(l1Var.b(i28).f83147c);
            objArr[12] = Integer.valueOf(this.f83169f);
            objArr[13] = Integer.valueOf(r0Var.f83227h);
            objArr[14] = r0Var.f83228i;
            objArr[15] = this.f83170g;
            objArr[16] = Integer.valueOf(zB ? 1 : 0);
            objArr[17] = Integer.valueOf(this.f83171h);
            objArr[18] = Integer.valueOf(this.f83172i);
            objArr[19] = Integer.valueOf(r0.f83217l.f83275d);
            g0.f83110f.getClass();
            int i29 = 0;
            for (g0 g0Var : g0.values()) {
                if (g0Var.f83113e.isEnable()) {
                    i29 |= g0Var.f83112d;
                }
            }
            objArr[20] = Integer.valueOf(i29);
            objArr[21] = Integer.valueOf(this.f83173m);
            objArr[22] = Integer.valueOf(af5.c.c(com.tencent.mm.app.z.f51270a) ? 1 : 0);
            objArr[23] = r0Var.f83223d;
            objArr[24] = 2;
            objArr[25] = 0;
            objArr[26] = r0Var.f83229j;
            objArr[27] = r0Var.f83230k;
            com.tencent.mm.plugin.appbrand.report.d.f82743a.b(19941, String.format(locale, "%s,%s,%s,%s,%d,%d,%d,%d,%d,%d,%d,%d,%d,%d,%s,%s,%d,%d,%d,%d,%d,%d,%d,%s,%d,%d,%s,%s", objArr));
            i26++;
            i18 = 0;
            i19 = 1;
        }
    }
}
