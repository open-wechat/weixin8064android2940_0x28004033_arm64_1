package com.tencent.mm.plugin.finder.profile.widget;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mars.cdn.CdnLogic;
import java.util.ArrayList;
import pp2.qa;

/* loaded from: classes3.dex */
public final class e3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b4 f117686d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n3 f117687e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v2 f117688f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ w2 f117689g;

    public e3(b4 b4Var, n3 n3Var, v2 v2Var, w2 w2Var) {
        this.f117686d = b4Var;
        this.f117687e = n3Var;
        this.f117688f = v2Var;
        this.f117689g = w2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/widget/MoreLiveNoticeListWidget$RecyclerAdapter$onBindViewHolder$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b4 b4Var = this.f117686d;
        boolean z16 = b4Var.f117633f;
        v2 v2Var = this.f117688f;
        n3 n3Var = this.f117687e;
        if (z16) {
            com.tencent.mm.ui.widget.dialog.o3 o3Var = b4Var.f117638k;
            if (o3Var != null) {
                o3Var.z();
            }
            Context context = n3Var.f117776f;
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((com.tencent.mm.plugin.finder.member.preview.b0) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.member.preview.b0.class)).L3(n3Var.f117774d, v2Var.f117910a, this.f117689g.f117925p);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/widget/MoreLiveNoticeListWidget$RecyclerAdapter$onBindViewHolder$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("KEY_FINDER_LIVE_NOTICE_QR_CONTACT", n3Var.f117774d);
        intent.putExtra("KEY_FINDER_LIVE_NOTICE_QR_INFO", v2Var.f117910a.toByteArray());
        intent.putExtra("KEY_FINDER_LIVE_NOTICE_QR_IS_VISITOR", true);
        intent.putExtra("KEY_FINDER_LIVE_NOTICE_QR_IS_VIP", v2Var.f117910a.getInteger(14) == 1);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Jc(n3Var.f117776f, intent, CdnLogic.kMediaTypeBeatificFile);
        qa qaVar = (qa) bv4.n0.c(qa.class);
        yc2.t2 t2Var = yc2.t2.f434547v;
        lf0.g gVar = new lf0.g();
        gVar.o("type", 2);
        gVar.h("noticeid", v2Var.f117910a.getString(4));
        ((yc2.h0) qaVar).mc(t2Var, gVar.toString(), "", b4Var.E);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/widget/MoreLiveNoticeListWidget$RecyclerAdapter$onBindViewHolder$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
