package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.live.plugin.qo;
import com.tencent.mm.plugin.finder.live.plugin.to;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class kb implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderJumpInfo f110077d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.h0 f110078e;

    public kb(FinderJumpInfo finderJumpInfo, kotlin.jvm.internal.h0 h0Var) {
        this.f110077d = finderJumpInfo;
        this.f110078e = h0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget$getItemView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderJumpInfo finderJumpInfo = this.f110077d;
        if (finderJumpInfo != null) {
            qo qoVar = to.f108437p;
            Context context = ((View) this.f110078e.f292782d).getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            qoVar.a(context, finderJumpInfo);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLivePromoteAddWidget$getItemView$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
