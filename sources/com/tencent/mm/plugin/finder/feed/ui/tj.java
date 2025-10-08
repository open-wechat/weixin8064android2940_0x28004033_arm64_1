package com.tencent.mm.plugin.finder.feed.ui;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class tj implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTeenModeLimitUI f104760d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f104761e;

    public tj(FinderTeenModeLimitUI finderTeenModeLimitUI, View view) {
        this.f104760d = finderTeenModeLimitUI;
        this.f104761e = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        String str;
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderTeenModeLimitUI$initGuardianView$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderTeenModeLimitUI finderTeenModeLimitUI = this.f104760d;
        boolean z16 = finderTeenModeLimitUI.f103813r;
        xo2.g gVar = xo2.g.f425724a;
        int i16 = 11;
        View view2 = this.f104761e;
        if (z16) {
            String str2 = gVar.b() + ":00";
            String str3 = "0" + gVar.a() + ":00";
            if (finderTeenModeLimitUI.f103814s != 7) {
                i16 = finderTeenModeLimitUI.f103813r ? 6 : 5;
            } else if (!finderTeenModeLimitUI.f103813r) {
                i16 = 10;
            }
            str = "finder_limit_curfew_" + nt0.kc.e();
            string = view2.getResources().getString(finderTeenModeLimitUI.f103814s == 7 ? R.string.i36 : R.string.f6w, str2, str3);
        } else {
            int iC = gVar.c() / 60;
            if (finderTeenModeLimitUI.f103814s != 7) {
                i16 = finderTeenModeLimitUI.f103813r ? 6 : 5;
            } else if (!finderTeenModeLimitUI.f103813r) {
                i16 = 10;
            }
            str = "finder_limit_time_lock_" + nt0.kc.e();
            string = view2.getResources().getString(R.string.f47956f72, Integer.valueOf(iC));
        }
        String str4 = string;
        int i17 = i16;
        String str5 = str;
        kotlin.jvm.internal.o.d(str4);
        com.tencent.mm.sdk.platformtools.m2.j("FinderHotWordTimelineUI", "key: " + str5, null);
        ((l44.a0) bv4.n0.c(l44.a0.class)).O5(view2.getContext(), i17, str5, view2.getResources().getString(finderTeenModeLimitUI.f103814s == 7 ? R.string.i3b : R.string.f7d), str4, "", null, new sj(finderTeenModeLimitUI));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderTeenModeLimitUI$initGuardianView$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
