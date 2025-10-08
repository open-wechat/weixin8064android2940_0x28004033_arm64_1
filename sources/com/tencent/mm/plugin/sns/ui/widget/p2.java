package com.tencent.mm.plugin.sns.ui.widget;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.vd;

/* loaded from: classes4.dex */
public class p2 {

    /* renamed from: d, reason: collision with root package name */
    public static final p2 f161374d = new p2();

    /* renamed from: a, reason: collision with root package name */
    public yg0.a f161375a = null;

    /* renamed from: b, reason: collision with root package name */
    public int f161376b = 0;

    /* renamed from: c, reason: collision with root package name */
    public Activity f161377c;

    public static p2 a() {
        SnsMethodCalculate.markStartTimeMs("getInstance", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentPreloadTextViewConfig");
        p2 p2Var = f161374d;
        SnsMethodCalculate.markEndTimeMs("getInstance", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentPreloadTextViewConfig");
        return p2Var;
    }

    public yg0.a b() {
        SnsMethodCalculate.markStartTimeMs("getTextViewConfig", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentPreloadTextViewConfig");
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        int iB = is4.a.b(context, (int) (is4.a.q(context) * 15.0f));
        yg0.a aVar = this.f161375a;
        if (aVar == null || ((int) aVar.f436579l) != iB) {
            yg0.b bVarA = yg0.b.a();
            bVarA.f436583a.f436579l = iB;
            int color = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.FG_0_5);
            yg0.a aVar2 = bVarA.f436583a;
            aVar2.f436580m = color;
            aVar2.f436574g = 16;
            this.f161375a = aVar2;
        }
        yg0.a aVar3 = this.f161375a;
        SnsMethodCalculate.markEndTimeMs("getTextViewConfig", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentPreloadTextViewConfig");
        return aVar3;
    }

    public int c() {
        SnsMethodCalculate.markStartTimeMs("getViewWidth", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentPreloadTextViewConfig");
        if (this.f161376b <= 0) {
            int i16 = l4.hb().x;
            int dimension = (int) (com.tencent.mm.sdk.platformtools.a3.f181964e.getDimension(R.dimen.i_) + com.tencent.mm.sdk.platformtools.a3.f181964e.getDimension(R.dimen.i_));
            int dimension2 = (int) com.tencent.mm.sdk.platformtools.a3.f181964e.getDimension(R.dimen.aau);
            int dimension3 = (int) com.tencent.mm.sdk.platformtools.a3.f181964e.getDimension(R.dimen.i_);
            int i17 = ((i16 - dimension2) - dimension) - dimension3;
            this.f161376b = i17;
            if (i17 <= 0) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                ((WindowManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
                i16 = displayMetrics.widthPixels;
                this.f161376b = ((i16 - dimension2) - dimension) - dimension3;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentPreloadTextViewConfig", "try again, screenWidth " + i16 + " textViewWidth " + this.f161376b + " padding: " + dimension + " marginLeft: " + dimension2 + " thisviewPadding: " + dimension3, null);
            }
            pw3.c1 c1Var = pw3.d1.f331405a;
            if (c1Var.u(this.f161377c)) {
                int iR = c1Var.r(this.f161377c);
                if (iR <= 0) {
                    iR = this.f161376b;
                }
                this.f161376b = iR;
            } else if (oj.s0() && oj.y()) {
                if (eo.h.c(30) && vd.a(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
                    this.f161376b = lk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.aav);
                } else if ((oj.N(this.f161377c.getTaskId()) || (oj.O(this.f161377c.getContentResolver()) && !this.f161377c.isInMultiWindowMode())) && !vd.b(this.f161377c.getTaskId())) {
                    this.f161376b = lk.e(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.aav);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentPreloadTextViewConfig", "screenWidth " + i16 + " textViewWidth " + this.f161376b + " padding: " + dimension + " marginLeft: " + dimension2 + " thisviewPadding: " + dimension3, null);
        }
        int i18 = this.f161376b;
        SnsMethodCalculate.markEndTimeMs("getViewWidth", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentPreloadTextViewConfig");
        return i18;
    }

    public void d() {
        SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentPreloadTextViewConfig");
        this.f161376b = 0;
        SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentPreloadTextViewConfig");
    }

    public void e(Activity activity) {
        SnsMethodCalculate.markStartTimeMs("setActivity", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentPreloadTextViewConfig");
        this.f161377c = activity;
        SnsMethodCalculate.markEndTimeMs("setActivity", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentPreloadTextViewConfig");
    }
}
