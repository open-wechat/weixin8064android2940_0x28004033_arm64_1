package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class f60 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i60 f106601d;

    /* renamed from: e */
    public final /* synthetic */ qd2.f0 f106602e;

    public f60(i60 i60Var, qd2.f0 f0Var) {
        this.f106601d = i60Var;
        this.f106602e = f0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveRedPacketBubble$refreshBtnStatus$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i60 i60Var = this.f106601d;
        di5.l lVar = i60Var.f106963g;
        if (lVar != null) {
            lVar.invoke(this.f106602e);
        }
        Context context = i60Var.f106960d;
        tw4.u7.i(context, context.getString(R.string.e9k), R.raw.icons_filled_info);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveRedPacketBubble$refreshBtnStatus$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
