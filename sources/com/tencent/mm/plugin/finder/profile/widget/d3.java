package com.tencent.mm.plugin.finder.profile.widget;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import java.util.ArrayList;
import pp2.qa;
import tw4.u7;
import wq4.rv1;

/* loaded from: classes3.dex */
public final class d3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b4 f117678d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n3 f117679e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v2 f117680f;

    public d3(b4 b4Var, n3 n3Var, v2 v2Var) {
        this.f117678d = b4Var;
        this.f117679e = n3Var;
        this.f117680f = v2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        com.tencent.mm.ui.widget.dialog.o3 o3Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/widget/MoreLiveNoticeListWidget$RecyclerAdapter$onBindViewHolder$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b4 b4Var = this.f117678d;
        boolean z16 = b4Var.f117633f;
        n3 n3Var = this.f117679e;
        if (z16) {
            Context context = n3Var.f117776f;
            u7.m(context, context.getString(R.string.dzx));
            ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/widget/MoreLiveNoticeListWidget$RecyclerAdapter$onBindViewHolder$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("KEY_FINDER_LIVE_NOTICE_QR_CONTACT", n3Var.f117774d);
        v2 v2Var = this.f117680f;
        intent.putExtra("KEY_FINDER_LIVE_NOTICE_QR_INFO", v2Var.f117910a.toByteArray());
        rv1 rv1Var = v2Var.f117910a;
        intent.putExtra("KEY_FINDER_LIVE_NOTICE_QR_IS_VIP", rv1Var.getInteger(14) == 1);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Jc(n3Var.f117776f, intent, CdnLogic.kMediaTypeBeatificFile);
        qa qaVar = (qa) bv4.n0.c(qa.class);
        yc2.t2 t2Var = yc2.t2.f434547v;
        lf0.g gVar = new lf0.g();
        gVar.o("type", 2);
        gVar.h("noticeid", rv1Var.getString(4));
        ((yc2.h0) qaVar).mc(t2Var, gVar.toString(), "", b4Var.E);
        if (b4Var.F && (o3Var = b4Var.f117638k) != null) {
            o3Var.z();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/widget/MoreLiveNoticeListWidget$RecyclerAdapter$onBindViewHolder$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
