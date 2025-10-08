package com.tencent.mm.plugin.finder.activity.uic;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.view.w2;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class v implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f96468d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w2 f96469e;

    public v(Activity activity, w2 w2Var) {
        this.f96468d = activity;
        this.f96469e = w2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/uic/FinderActivityParticipateUIC$showAccountBottomSheet$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Activity activityA = mt4.a.a(this.f96468d);
        if (activityA != null) {
            Intent intent = new Intent();
            fz.e(jz.f126821y1, activityA, intent, 0L, null, 0, 0, false, 0, 128, null);
            intent.putExtra("key_create_scene", 11);
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).sb(activityA, intent, 20000);
        }
        this.f96469e.h();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/uic/FinderActivityParticipateUIC$showAccountBottomSheet$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
