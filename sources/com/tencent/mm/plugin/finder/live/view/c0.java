package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import com.tencent.mm.plugin.finder.live.widget.jw;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f109813d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jw f109814e;

    public c0(k0 k0Var, jw jwVar) {
        this.f109813d = k0Var;
        this.f109814e = jwVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderBaseLivePluginLayout$showStatistics$1$callback$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((zd2.c2) this.f109813d.business(zd2.c2.class)).getClass();
        zd2.c2.f443634h = false;
        jw jwVar = this.f109814e;
        jwVar.f112235a.setVisibility(8);
        jwVar.f112236b.setVisibility(8);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderBaseLivePluginLayout$showStatistics$1$callback$1$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
