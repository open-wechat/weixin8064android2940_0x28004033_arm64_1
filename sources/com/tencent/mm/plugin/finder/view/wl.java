package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class wl implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f125277d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f125278e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f125279f;

    public wl(String str, Context context, String str2) {
        this.f125277d = str;
        this.f125278e = context;
        this.f125279f = str2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderWxProfileApi$updateWxProfileFinderEntry$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str = this.f125277d;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            ((dz0.w6) bv4.n0.c(dz0.w6.class)).getClass();
            v52.p3.f378610a.a(this.f125278e, str, this.f125279f, 98);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderWxProfileApi$updateWxProfileFinderEntry$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
