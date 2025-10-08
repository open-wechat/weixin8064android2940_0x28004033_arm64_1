package com.tencent.mm.plugin.finder.profile.uic;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class d4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f116678d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g4 f116679e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Long f116680f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(View view, g4 g4Var, Long l16) {
        super(0);
        this.f116678d = view;
        this.f116679e = g4Var;
        this.f116680f = l16;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        this.f116678d.setClickable(false);
        g4 g4Var = this.f116679e;
        g4Var.D = true;
        oh5.g gVar = g4Var.f116798p;
        View view = (View) ((oh5.n) gVar).getValue();
        if (view != null && view.getVisibility() == 0) {
            View view2 = (View) ((oh5.n) gVar).getValue();
            if (view2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC", "beginLoad", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC", "beginLoad", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view3 = (View) ((oh5.n) g4Var.f116797o).getValue();
            if (view3 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC", "beginLoad", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileEduUIC", "beginLoad", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        di5.a aVar = g4Var.B;
        if (aVar != null) {
            aVar.invoke();
        }
        if (this.f116680f == null) {
            g4Var.Q3("channel_profile_recentviewed", 1, 1);
        } else {
            g4Var.R3("view_clk");
        }
        return oh5.f0.f319900a;
    }
}
