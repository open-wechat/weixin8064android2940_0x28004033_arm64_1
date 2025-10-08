package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class uo implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f108586d;

    public uo(nr nrVar) {
        this.f108586d = nrVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).Jd(2, 6, ph5.b1.d(new oh5.l(oa.b.SOURCE, "0")));
        nr nrVar = this.f108586d;
        if (nrVar.W != nrVar.f107619s) {
            nrVar.U1();
        } else {
            nrVar.P1();
            nrVar.V1(100L, "onEmojiBtnClick");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
