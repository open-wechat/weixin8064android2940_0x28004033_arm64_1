package com.tencent.mm.plugin.sns.ui.widget;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.vd;

/* loaded from: classes4.dex */
public class c3 {

    /* renamed from: e */
    public static final c3 f161246e = new c3();

    /* renamed from: f */
    public static final int f161247f = is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.r);

    /* renamed from: a */
    public int f161248a = 0;

    /* renamed from: b */
    public yg0.a f161249b = null;

    /* renamed from: c */
    public yg0.a f161250c = null;

    /* renamed from: d */
    public Activity f161251d;

    public static c3 a() {
        SnsMethodCalculate.markStartTimeMs("getInstance", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextViewConfig");
        c3 c3Var = f161246e;
        SnsMethodCalculate.markEndTimeMs("getInstance", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextViewConfig");
        return c3Var;
    }

    public static void g() {
        SnsMethodCalculate.markStartTimeMs("resetConfig", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextViewConfig");
        a();
        c3 c3Var = f161246e;
        SnsMethodCalculate.markStartTimeMs("resetImp", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextViewConfig");
        c3Var.f161249b = null;
        c3Var.f161250c = null;
        SnsMethodCalculate.markEndTimeMs("resetImp", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextViewConfig");
        SnsMethodCalculate.markEndTimeMs("resetConfig", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextViewConfig");
    }

    public float b() {
        SnsMethodCalculate.markStartTimeMs("getTextSize", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextViewConfig");
        float fQ = (int) (f161247f * is4.a.q(com.tencent.mm.sdk.platformtools.a3.f181960a));
        SnsMethodCalculate.markEndTimeMs("getTextSize", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextViewConfig");
        return fQ;
    }

    public yg0.a c() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("getTextViewConfig", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextViewConfig");
        int iQ = (int) (f161247f * is4.a.q(com.tencent.mm.sdk.platformtools.a3.f181960a));
        yg0.a aVar = this.f161249b;
        if (aVar == null || ((int) aVar.f436579l) != iQ) {
            if (Build.VERSION.SDK_INT == 28) {
                yg0.b bVarA = yg0.b.a();
                bVarA.f436583a.f436574g = 8388627;
                int color = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.a0c);
                yg0.a aVar2 = bVarA.f436583a;
                aVar2.f436580m = color;
                aVar2.f436579l = iQ;
                aVar2.f436582o = 1;
                this.f161249b = aVar2;
            } else {
                yg0.b bVarA2 = yg0.b.a();
                bVarA2.f436583a.f436574g = 8388627;
                int color2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.a0c);
                yg0.a aVar3 = bVarA2.f436583a;
                aVar3.f436580m = color2;
                aVar3.f436579l = iQ;
                this.f161249b = aVar3;
            }
        }
        yg0.a aVar4 = this.f161249b;
        SnsMethodCalculate.markEndTimeMs("getTextViewConfig", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextViewConfig");
        return aVar4;
    }

    public yg0.a d() throws Resources.NotFoundException {
        SnsMethodCalculate.markStartTimeMs("getTextViewShortConfig", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextViewConfig");
        int iQ = (int) (f161247f * is4.a.q(com.tencent.mm.sdk.platformtools.a3.f181960a));
        if (Build.VERSION.SDK_INT == 28) {
            yg0.b bVarA = yg0.b.a();
            bVarA.f436583a.f436574g = 8388627;
            int color = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.a0c);
            yg0.a aVar = bVarA.f436583a;
            aVar.f436580m = color;
            aVar.f436579l = iQ;
            aVar.f436568a = 6;
            aVar.f436582o = 1;
            this.f161250c = aVar;
        } else {
            yg0.b bVarA2 = yg0.b.a();
            bVarA2.f436583a.f436574g = 8388627;
            int color2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.a0c);
            yg0.a aVar2 = bVarA2.f436583a;
            aVar2.f436580m = color2;
            aVar2.f436579l = iQ;
            aVar2.f436568a = 6;
            this.f161250c = aVar2;
        }
        yg0.a aVar3 = this.f161250c;
        SnsMethodCalculate.markEndTimeMs("getTextViewShortConfig", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextViewConfig");
        return aVar3;
    }

    public int e() {
        SnsMethodCalculate.markStartTimeMs("getViewWidth", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextViewConfig");
        if (this.f161248a <= 0) {
            int i16 = l4.hb().x;
            int dimension = (int) (com.tencent.mm.sdk.platformtools.a3.f181964e.getDimension(R.dimen.i_) + com.tencent.mm.sdk.platformtools.a3.f181964e.getDimension(R.dimen.i_));
            int dimension2 = (int) com.tencent.mm.sdk.platformtools.a3.f181964e.getDimension(R.dimen.aau);
            int dimension3 = (int) com.tencent.mm.sdk.platformtools.a3.f181964e.getDimension(R.dimen.i_);
            int i17 = (i16 - dimension2) - dimension;
            this.f161248a = i17;
            if (i17 <= 0) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                ((WindowManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
                i16 = displayMetrics.widthPixels;
                this.f161248a = (i16 - dimension2) - dimension;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsPostDescPreloadTextViewConfig", "try again, screenWidth " + i16 + " textViewWidth " + this.f161248a + " padding: " + dimension + " marginLeft: " + dimension2 + " thisviewPadding: " + dimension3, null);
            }
            pw3.c1 c1Var = pw3.d1.f331405a;
            if (c1Var.u(this.f161251d)) {
                int iR = c1Var.r(this.f161251d);
                if (iR <= 0) {
                    iR = this.f161248a;
                }
                this.f161248a = iR;
            } else if (oj.s0()) {
                if (eo.h.c(30) && vd.a(com.tencent.mm.sdk.platformtools.a3.f181960a) && !oj.X()) {
                    this.f161248a = lk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.aav);
                } else {
                    Activity activity = this.f161251d;
                    if (activity != null && ((oj.N(activity.getTaskId()) || (oj.O(this.f161251d.getContentResolver()) && !this.f161251d.isInMultiWindowMode())) && !vd.b(this.f161251d.getTaskId()))) {
                        this.f161248a = lk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.aav);
                    }
                }
            }
            StringBuilder sb6 = new StringBuilder("finally, screenWidth ");
            sb6.append(i16);
            sb6.append(" textViewWidth ");
            sb6.append(this.f161248a);
            sb6.append(" padding: ");
            sb6.append(dimension);
            sb6.append(" marginLeft: ");
            sb6.append(dimension2);
            sb6.append(" thisviewPadding: ");
            sb6.append(dimension3);
            sb6.append("activity: ");
            sb6.append(this.f161251d == null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsPostDescPreloadTextViewConfig", sb6.toString(), null);
        }
        int i18 = this.f161248a;
        SnsMethodCalculate.markEndTimeMs("getViewWidth", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextViewConfig");
        return i18;
    }

    public void f() {
        SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextViewConfig");
        this.f161248a = 0;
        SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextViewConfig");
    }

    public void h(Activity activity) {
        SnsMethodCalculate.markStartTimeMs("setActivity", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextViewConfig");
        this.f161251d = activity;
        SnsMethodCalculate.markEndTimeMs("setActivity", "com.tencent.mm.plugin.sns.ui.widget.SnsPostDescPreloadTextViewConfig");
    }
}
