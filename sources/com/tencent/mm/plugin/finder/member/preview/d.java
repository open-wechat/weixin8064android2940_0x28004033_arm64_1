package com.tencent.mm.plugin.finder.member.preview;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j f114283d;

    /* renamed from: e */
    public final /* synthetic */ View f114284e;

    /* renamed from: f */
    public final /* synthetic */ int f114285f;

    public d(j jVar, View view, int i16) {
        this.f114283d = jVar;
        this.f114284e = view;
        this.f114285f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/preview/FinderMemberPreviewFeedItemUIC$createView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        j jVar = this.f114283d;
        Activity context = jVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        hf2.y0 y0Var = (hf2.y0) zVar.a((AppCompatActivity) context).e(hf2.y0.class);
        if (y0Var != null) {
            y0Var.E3(Integer.valueOf(jVar.f114319i), Integer.valueOf(jVar.f114320m), Integer.valueOf(jVar.f114321n), jVar.f114318h, this.f114284e, this.f114285f, jVar.f114326s, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/member/preview/FinderMemberPreviewFeedItemUIC$createView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
