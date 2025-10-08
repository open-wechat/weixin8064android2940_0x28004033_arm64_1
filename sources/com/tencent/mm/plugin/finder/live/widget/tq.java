package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class tq implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cr f113229d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f113230e;

    public tq(cr crVar, Context context) {
        this.f113229d = crVar;
        this.f113230e = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLivePostStrengthenPanel$onConfirmClickListener$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        cr crVar = this.f113229d;
        crVar.getClass();
        d0.h(crVar, false, 1, null);
        ((kotlinx.coroutines.flow.g3) ((zd2.z0) crVar.H.a(zd2.z0.class)).f444367n).i(crVar.f111477q1);
        ((kotlinx.coroutines.flow.g3) ((zd2.z0) crVar.H.a(zd2.z0.class)).f444370q).i(crVar.f111481x0);
        Context context = this.f113230e;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((com.tencent.mm.plugin.finder.live.viewmodel.w7) zVar.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.live.viewmodel.w7.class)).Q3();
        crVar.T(2);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLivePostStrengthenPanel$onConfirmClickListener$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
