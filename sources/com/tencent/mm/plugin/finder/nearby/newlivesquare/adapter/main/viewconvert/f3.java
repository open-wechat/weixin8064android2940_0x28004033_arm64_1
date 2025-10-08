package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import dz0.w6;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class f3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i3 f114734d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f114735e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f114736f;

    public f3(i3 i3Var, c75.s0 s0Var, String str) {
        this.f114734d = i3Var;
        this.f114735e = s0Var;
        this.f114736f = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/NoticeSmallConvert$onBindViewHolder$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f114735e.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String name = this.f114736f;
        kotlin.jvm.internal.o.f(name, "$name");
        this.f114734d.getClass();
        Intent intent = new Intent();
        ((vf2.k) ((dc5.g) bv4.n0.c(dc5.g.class))).getClass();
        intent.putExtra("key_click_tab_context_id", qh2.x.f337131f);
        intent.putExtra("finder_username", name);
        intent.putExtra("key_from_comment_scene", 0);
        pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
        ((vf2.k) ((dc5.g) bv4.n0.c(dc5.g.class))).getClass();
        ((w6) f5Var).Zb(qh2.x.f337127b, intent);
        ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).pe(context, intent);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSquareTabLifeCycleReport", "enterProfile", null);
        hg2.a.f261458d = "page_profile";
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/NoticeSmallConvert$onBindViewHolder$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
