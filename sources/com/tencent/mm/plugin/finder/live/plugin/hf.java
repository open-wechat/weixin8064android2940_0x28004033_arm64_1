package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class hf implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vf f106869d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qb2.fd f106870e;

    public hf(vf vfVar, qb2.fd fdVar) {
        this.f106869d = vfVar;
        this.f106870e = fdVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommentPlugin$showStickTopTitleMsg$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveCommentPlugin", "#showStickTopTitleMsg itemView click", null);
        vf.u1(this.f106869d, this.f106870e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommentPlugin$showStickTopTitleMsg$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
