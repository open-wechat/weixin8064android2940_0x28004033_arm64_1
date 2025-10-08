package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class t6 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q7 f108383d;

    public t6(q7 q7Var) {
        this.f108383d = q7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkListPlugin$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q7 q7Var = this.f108383d;
        if (q7Var.f107942z.b()) {
            q7Var.f107942z.a();
        } else {
            com.tencent.mm.plugin.finder.live.view.i2 i2Var = q7Var.B;
            boolean z16 = false;
            if (i2Var != null) {
                View view2 = i2Var.f110007h.i().f326145d;
                if (view2 != null && view2.getVisibility() == 0) {
                    z16 = true;
                }
            }
            if (z16) {
                com.tencent.mm.plugin.finder.live.view.i2 i2Var2 = q7Var.B;
                if (i2Var2 != null) {
                    i2Var2.f110007h.i().b();
                }
            } else {
                q7Var.C1();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkListPlugin$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
