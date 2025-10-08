package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class ec0 implements View.OnScrollChangeListener {

    /* renamed from: a */
    public final /* synthetic */ uc0 f106499a;

    public ec0(uc0 uc0Var) {
        this.f106499a = uc0Var;
    }

    @Override // android.view.View.OnScrollChangeListener
    public final void onScrollChange(View view, int i16, int i17, int i18, int i19) throws JSONException {
        je0.b bVar = new je0.b();
        bVar.c(view);
        bVar.b(i16);
        bVar.b(i17);
        bVar.b(i18);
        bVar.b(i19);
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorAfterPlugin$mount$1", "android/view/View$OnScrollChangeListener", "onScrollChange", "(Landroid/view/View;IIII)V", this, bVar.a());
        y00.i0 i0Var = this.f106499a.E.f109395t;
        if (i0Var != null) {
            ((fg2.i0) i0Var).g();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveVisitorAfterPlugin$mount$1", "android/view/View$OnScrollChangeListener", "onScrollChange", "(Landroid/view/View;IIII)V");
    }
}
