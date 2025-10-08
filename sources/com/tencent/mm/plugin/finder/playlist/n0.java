package com.tencent.mm.plugin.finder.playlist;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class n0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ di5.a f115470d;

    /* renamed from: e */
    public final /* synthetic */ p0 f115471e;

    public n0(di5.a aVar, p0 p0Var) {
        this.f115470d = aVar;
        this.f115471e = p0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerLittleTongue$setClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f115470d.invoke();
        p0.a(this.f115471e);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/playlist/FinderPlayListDrawerLittleTongue$setClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
