package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.base.CustomScrollView;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class x4 extends com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a {

    /* renamed from: s, reason: collision with root package name */
    public nx3.b0 f156075s;

    /* renamed from: t, reason: collision with root package name */
    public List f156076t;

    /* renamed from: u, reason: collision with root package name */
    public mx3.m1 f156077u;

    /* renamed from: v, reason: collision with root package name */
    public CustomScrollView f156078v;

    public x4(Context context, nx3.b0 b0Var, ViewGroup viewGroup) {
        super(context, b0Var, viewGroup);
        this.f156075s = b0Var;
        this.f156076t = new ArrayList();
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void E(nx3.d0 d0Var) {
        SnsMethodCalculate.markStartTimeMs("updateDataSet", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLayout");
        if (d0Var instanceof nx3.b0) {
            this.f156075s = (nx3.b0) d0Var;
        }
        super.E(d0Var);
        SnsMethodCalculate.markEndTimeMs("updateDataSet", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLayout");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void G() {
        SnsMethodCalculate.markStartTimeMs("viewAppeared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLayout");
        Iterator it = ((ArrayList) this.f156076t).iterator();
        while (it.hasNext()) {
            a2 a2Var = (a2) it.next();
            if (a2Var.y()) {
                a2Var.G();
            }
        }
        super.G();
        SnsMethodCalculate.markEndTimeMs("viewAppeared", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLayout");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void H() {
        SnsMethodCalculate.markStartTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLayout");
        Iterator it = ((ArrayList) this.f156076t).iterator();
        while (it.hasNext()) {
            a2 a2Var = (a2) it.next();
            if (a2Var.y()) {
                a2Var.H();
            }
        }
        super.H();
        SnsMethodCalculate.markEndTimeMs("viewWillAppear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLayout");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void I() {
        SnsMethodCalculate.markStartTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLayout");
        super.I();
        Iterator it = ((ArrayList) this.f156076t).iterator();
        while (it.hasNext()) {
            ((a2) it.next()).I();
        }
        SnsMethodCalculate.markEndTimeMs("viewWillDestroy", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLayout");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void K() {
        SnsMethodCalculate.markStartTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLayout");
        Iterator it = ((ArrayList) this.f156076t).iterator();
        while (it.hasNext()) {
            ((a2) it.next()).K();
        }
        super.K();
        SnsMethodCalculate.markEndTimeMs("viewWillDisappear", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLayout");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a
    public List L() {
        SnsMethodCalculate.markStartTimeMs("getChildrenComp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLayout");
        ArrayList arrayList = new ArrayList(this.f156077u.a());
        SnsMethodCalculate.markEndTimeMs("getChildrenComp", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLayout");
        return arrayList;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.widget.a
    public void N() {
        SnsMethodCalculate.markStartTimeMs("updateChildExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLayout");
        Iterator it = ((ArrayList) this.f156076t).iterator();
        while (it.hasNext()) {
            a2 a2Var = (a2) it.next();
            if (a2Var.y()) {
                a2Var.H();
                a2Var.G();
            } else {
                a2Var.K();
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateChildExposure", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLayout");
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public View i() {
        SnsMethodCalculate.markStartTimeMs("customLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLayout");
        Context context = this.f155306d;
        RoundedCornerFrameLayout roundedCornerFrameLayout = new RoundedCornerFrameLayout(context);
        CustomScrollView customScrollView = new CustomScrollView(context);
        this.f156078v = customScrollView;
        customScrollView.setOverScrollMode(2);
        this.f156078v.setHorizontalScrollBarEnabled(false);
        this.f156078v.setVerticalScrollBarEnabled(false);
        this.f156078v.setOnScrollChangeListener(new w4(this));
        roundedCornerFrameLayout.setBackgroundColor(this.f155308f);
        roundedCornerFrameLayout.addView(this.f156078v);
        roundedCornerFrameLayout.setRadius(this.f156075s.G);
        SnsMethodCalculate.markEndTimeMs("customLayout", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLayout");
        return roundedCornerFrameLayout;
    }

    @Override // com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.a2
    public void j() {
        SnsMethodCalculate.markStartTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLayout");
        mx3.m1 m1Var = this.f156077u;
        if (m1Var == null) {
            mx3.m1 m1Var2 = new mx3.m1(this.f156075s.F, this.f155306d, 0, this.f156078v);
            this.f156077u = m1Var2;
            m1Var2.b();
            this.f156076t = L();
        } else {
            m1Var.c(this.f156075s.F);
        }
        if (q() == 0) {
            ViewGroup.LayoutParams layoutParams = this.f155313n.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                nx3.d0 d0Var = this.f155307e;
                ((ViewGroup.MarginLayoutParams) layoutParams).setMargins((int) d0Var.f315128h, (int) d0Var.f315126f, (int) d0Var.f315129i, (int) d0Var.f315127g);
            }
            this.f155313n.setLayoutParams(layoutParams);
        }
        SnsMethodCalculate.markEndTimeMs("fillItem", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageFloatLayout");
    }
}
