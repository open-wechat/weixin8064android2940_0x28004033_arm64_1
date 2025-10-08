package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class yd implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vf f109124d;

    public yd(vf vfVar) {
        this.f109124d = vfVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommentPlugin$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        vf.s1(this.f109124d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommentPlugin$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
