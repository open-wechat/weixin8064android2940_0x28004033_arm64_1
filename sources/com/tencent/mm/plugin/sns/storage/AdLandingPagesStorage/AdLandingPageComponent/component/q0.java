package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.sa;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class q0 extends a2 {
    public int A;
    public final int B;
    public int C;
    public final Handler D;

    /* renamed from: s, reason: collision with root package name */
    public final Context f155681s;

    /* renamed from: t, reason: collision with root package name */
    public final nx3.q0 f155682t;

    /* renamed from: u, reason: collision with root package name */
    public View f155683u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f155684v;

    /* renamed from: w, reason: collision with root package name */
    public FrameLayout f155685w;

    /* renamed from: x, reason: collision with root package name */
    public final ViewGroup f155686x;

    /* renamed from: y, reason: collision with root package name */
    public o2 f155687y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f155688z;

    public q0(Context context, nx3.q0 q0Var, ViewGroup viewGroup, int i16) {
        super(context, q0Var, viewGroup);
        this.f155688z = false;
        this.A = 0;
        this.B = 0;
        this.C = 0;
        this.D = new n0(this, Looper.getMainLooper());
        this.f155681s = context;
        this.f155686x = viewGroup;
        this.f155682t = q0Var;
        this.B = i16;
        g();
        j();
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingFullScreenFloatBarComp", "refreshView, cid=" + q0Var.f315124d + ", hash=" + hashCode(), null);
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void H() {
        SnsMethodCalculate.markStartTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
        super.H();
        o2 o2Var = this.f155687y;
        if (o2Var != null) {
            o2Var.H();
        }
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingFullScreenFloatBarComp", "viewWillAppear", null);
        SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void I() {
        SnsMethodCalculate.markStartTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
        super.I();
        o2 o2Var = this.f155687y;
        if (o2Var != null) {
            o2Var.I();
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingFullScreenFloatBarComp", "viewWillDestroy, mBtnComponent exposureCount = " + this.f155687y.p() + ", mBtnComponent stayTime = " + this.f155687y.u() + ", mBtnComponent cid = " + this.f155687y.x(), null);
        }
        this.D.removeCallbacksAndMessages(null);
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingFullScreenFloatBarComp", "viewWillDestroy", null);
        SnsMethodCalculate.markEndTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void K() {
        SnsMethodCalculate.markStartTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
        super.K();
        o2 o2Var = this.f155687y;
        if (o2Var != null) {
            o2Var.K();
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingFullScreenFloatBarComp", "viewWillDisappear, mBtnComponent exposureCount = " + this.f155687y.p() + ", mBtnComponent stayTime = " + this.f155687y.u() + ", mBtnComponent cid = " + this.f155687y.x(), null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingFullScreenFloatBarComp", "viewWillDisappear, exposureCount = " + p() + ", stayTime = " + u(), null);
        SnsMethodCalculate.markEndTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
    }

    public final void L() {
        SnsMethodCalculate.markStartTimeMs("adJustBtnClickCount", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
        o2 o2Var = this.f155687y;
        if (o2Var != null) {
            o2Var.P(o2Var.O() - this.A);
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingFullScreenFloatBarComp", "btn kv, clickCount=" + this.f155687y.O() + ", stayTime=" + this.f155687y.u(), null);
        }
        SnsMethodCalculate.markEndTimeMs("adJustBtnClickCount", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
    }

    public String N() {
        SnsMethodCalculate.markStartTimeMs("getReportInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
        try {
            SnsMethodCalculate.markStartTimeMs("getBtnComponent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
            o2 o2Var = this.f155687y;
            SnsMethodCalculate.markEndTimeMs("getBtnComponent", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
            if (o2Var != null) {
                L();
                p0 p0Var = new p0(p(), u(), this.A, o2Var.x(), o2Var.p(), o2Var.u(), o2Var.O());
                SnsMethodCalculate.markStartTimeMs("build", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp$FullScreenFloatBarContentBuilder");
                String string = p0Var.f155664a.toString();
                SnsMethodCalculate.markEndTimeMs("build", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp$FullScreenFloatBarContentBuilder");
                SnsMethodCalculate.markEndTimeMs("getReportInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
                return string;
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingFullScreenFloatBarComp", th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("getReportInfo", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
        return "";
    }

    public void O(boolean z16, long j16) {
        SnsMethodCalculate.markStartTimeMs("hide", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
        Handler handler = this.D;
        handler.removeCallbacksAndMessages(null);
        handler.sendMessageDelayed(handler.obtainMessage(2, Boolean.valueOf(z16)), j16);
        SnsMethodCalculate.markEndTimeMs("hide", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
    }

    public void P() {
        SnsMethodCalculate.markStartTimeMs("initLandScapeParams", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
        Context context = this.f155681s;
        int iB = is4.a.b(context, 44);
        if (this.f155683u.getLayoutParams() instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f155683u.getLayoutParams();
            layoutParams.leftMargin = iB;
            layoutParams.rightMargin = iB;
        }
        if (this.f155685w.getLayoutParams() instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) this.f155685w.getLayoutParams()).leftMargin = is4.a.b(context, 24);
        }
        SnsMethodCalculate.markEndTimeMs("initLandScapeParams", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
    }

    public void Q() {
        SnsMethodCalculate.markStartTimeMs("initPortraitParams", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
        if (this.f155683u.getLayoutParams() instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f155683u.getLayoutParams();
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
        }
        SnsMethodCalculate.markEndTimeMs("initPortraitParams", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
    }

    public void S(boolean z16, long j16) {
        SnsMethodCalculate.markStartTimeMs("show", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
        Handler handler = this.D;
        handler.removeCallbacksAndMessages(null);
        handler.sendMessageDelayed(handler.obtainMessage(1, Boolean.valueOf(z16)), j16);
        SnsMethodCalculate.markEndTimeMs("show", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void g() {
        SnsMethodCalculate.markStartTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f155681s);
        ViewGroup viewGroup = this.f155686x;
        View viewInflate = layoutInflaterFrom.inflate(R.layout.cpj, viewGroup, false);
        this.f155683u = viewInflate;
        this.f155684v = (TextView) viewInflate.findViewById(R.id.f41520g93);
        this.f155685w = (FrameLayout) viewInflate.findViewById(R.id.g8v);
        ((RoundedCornerFrameLayout) viewInflate.findViewById(R.id.g8q)).setRadius(0.0f);
        viewGroup.addView(this.f155683u);
        View view = this.f155683u;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFullScreenFloatBarComp", "createView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/storage/AdLandingPagesStorage/AdLandingPageComponent/component/AdLandingFullScreenFloatBarComp", "createView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SnsMethodCalculate.markEndTimeMs("createView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
        nx3.q0 q0Var = this.f155682t;
        if (TextUtils.isEmpty(q0Var.F)) {
            this.f155684v.setVisibility(8);
        } else {
            this.f155684v.setText(q0Var.F);
            this.f155684v.setVisibility(0);
        }
        if (!TextUtils.isEmpty(q0Var.G)) {
            try {
                this.f155684v.setTextColor(Color.parseColor(q0Var.G));
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingFullScreenFloatBarComp", "refreshView descColor, exp=" + e16.toString() + ", color=" + q0Var.G, null);
            }
        }
        this.f155685w.removeAllViews();
        a2 a2VarA = sa.a(this.f155681s, q0Var.I, this.f155685w, 0);
        if (a2VarA instanceof o2) {
            o2 o2Var = (o2) a2VarA;
            this.f155687y = o2Var;
            if (this.B == 0) {
                nx3.d0 d0Var = q0Var.I;
                SnsMethodCalculate.markStartTimeMs("getAdLandingPageData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
                nx3.n0 n0Var = com.tencent.mm.plugin.sns.model.a4.f154263a;
                if (n0Var != null) {
                    SnsMethodCalculate.markEndTimeMs("getAdLandingPageData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
                } else {
                    n0Var = new nx3.n0();
                    SnsMethodCalculate.markEndTimeMs("getAdLandingPageData", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
                }
                o2Var.Q(d0Var, n0Var);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("AdLandingFullScreenFloatBarComp", "btnComp=" + a2VarA, null);
        }
        o2 o2Var2 = this.f155687y;
        if (o2Var2 != null) {
            this.f155685w.addView(o2Var2.v());
        }
        this.f155688z = q0Var.H;
        this.f155683u.setOnClickListener(new m0(this));
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public View o() {
        SnsMethodCalculate.markStartTimeMs("getContentView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
        View view = this.f155683u;
        SnsMethodCalculate.markEndTimeMs("getContentView", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingFullScreenFloatBarComp");
        return view;
    }
}
