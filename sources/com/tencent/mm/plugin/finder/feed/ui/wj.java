package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class wj implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTeenModeLimitUI f104862d;

    public wj(FinderTeenModeLimitUI finderTeenModeLimitUI) {
        this.f104862d = finderTeenModeLimitUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderTeenModeLimitUI$initView$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FinderTeenModeLimitUI.f103811t;
        FinderTeenModeLimitUI finderTeenModeLimitUI = this.f104862d;
        finderTeenModeLimitUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("FinderHotWordTimelineUI", "doVerifyPassword", null);
        ((l44.a0) bv4.n0.c(l44.a0.class)).zb(finderTeenModeLimitUI, 12222);
        finderTeenModeLimitUI.T6("teenagemode_timelock_pwdvalidation", 0, false);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderTeenModeLimitUI$initView$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
