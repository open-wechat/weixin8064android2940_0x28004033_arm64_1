package com.tencent.mm.plugin.finder.member.convert;

import android.content.Context;
import android.view.View;
import c75.s0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class h implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ i f114217d;

    /* renamed from: e */
    public final /* synthetic */ s0 f114218e;

    /* renamed from: f */
    public final /* synthetic */ BaseFinderFeed f114219f;

    public h(i iVar, s0 s0Var, BaseFinderFeed baseFinderFeed) {
        this.f114217d = iVar;
        this.f114218e = s0Var;
        this.f114219f = baseFinderFeed;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/convert/MemberImageConvert$refreshPosterMedia$longClickListener$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        s0 s0Var = this.f114218e;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f114217d.u(context, this.f114219f, s0Var);
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/member/convert/MemberImageConvert$refreshPosterMedia$longClickListener$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
