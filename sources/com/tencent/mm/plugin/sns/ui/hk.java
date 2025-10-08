package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class hk implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.sns.storage.q1 f158703d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f158704e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WeImageView f158705f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WeImageView f158706g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f158707h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.sns.storage.q1 f158708i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ bk f158709m;

    public hk(bk bkVar, com.tencent.mm.plugin.sns.storage.q1 q1Var, ViewGroup viewGroup, WeImageView weImageView, WeImageView weImageView2, ViewGroup viewGroup2, com.tencent.mm.plugin.sns.storage.q1 q1Var2) {
        this.f158709m = bkVar;
        this.f158703d = q1Var;
        this.f158704e = viewGroup;
        this.f158705f = weImageView;
        this.f158706g = weImageView2;
        this.f158707h = viewGroup2;
        this.f158708i = q1Var2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter$4");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsMsgUI$SnsMsgAdapter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "bless sns id:%s cmt id:%d", pw3.x0.t0(this.f158703d.field_snsID), Integer.valueOf(this.f158703d.S));
        this.f158703d.field_springWishFlag = 1;
        this.f158704e.performHapticFeedback(0, 3);
        this.f158705f.setVisibility(4);
        this.f158706g.setVisibility(0);
        kx3.g.f294502d.F(this.f158706g, null, new fk(this), 150L);
        ((rd5.t0) rd5.t0.f344539d).a(new gk(this));
        kx3.b.f294493a.e("view_clk", SnsMsgUI.Q6(this.f158709m.f158165x, this.f158708i), this.f158708i, false);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsMsgUI$SnsMsgAdapter$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$SnsMsgAdapter$4");
    }
}
