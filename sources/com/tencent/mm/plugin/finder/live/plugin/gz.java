package com.tencent.mm.plugin.finder.live.plugin;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class gz implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oz f106796d;

    public gz(oz ozVar) {
        this.f106796d = ozVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveNewVisitorPostPlugin$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        oz ozVar = this.f106796d;
        if (!((zd2.e0) ozVar.P0(zd2.e0.class)).D3()) {
            Bundle bundle = new Bundle();
            int i16 = ozVar.x1() ? 2 : 1;
            bundle.putBoolean("PARAM_IS_ENTERING_COMMENT", true);
            bundle.putBoolean("PARAM_IS_ENTERING_EMOJI", true);
            bundle.putInt("PARAM_FINDER_LIVE_INPUT_SOURCE", i16);
            ozVar.f107760p.statusChange(aj0.b.X, bundle);
            com.tencent.mm.sdk.platformtools.m2.j(ozVar.f107761q, "[click-emoji-icon] inputSource:" + i16, null);
        } else if (oz.s1(ozVar)) {
            Bundle bundle2 = new Bundle();
            int i17 = ozVar.x1() ? 2 : 1;
            bundle2.putBoolean("PARAM_IS_ENTERING_COMMENT", true);
            bundle2.putBoolean("PARAM_IS_ENTERING_EMOJI", true);
            bundle2.putInt("PARAM_FINDER_LIVE_INPUT_SOURCE", i17);
            ozVar.f107760p.statusChange(aj0.b.X, bundle2);
            com.tencent.mm.sdk.platformtools.m2.j(ozVar.f107761q, "[click-emoji-icon-box] inputSource:" + i17, null);
        }
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).Jd(2, 6, ph5.b1.d(new oh5.l(oa.b.SOURCE, "1")));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveNewVisitorPostPlugin$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
