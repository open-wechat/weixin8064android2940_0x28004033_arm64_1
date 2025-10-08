package com.tencent.mm.plugin.finder.member.convert;

import android.content.Context;
import android.view.View;
import c75.s0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class m implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ n f114223d;

    /* renamed from: e */
    public final /* synthetic */ s0 f114224e;

    /* renamed from: f */
    public final /* synthetic */ BaseFinderFeed f114225f;

    public m(n nVar, s0 s0Var, BaseFinderFeed baseFinderFeed) {
        this.f114223d = nVar;
        this.f114224e = s0Var;
        this.f114225f = baseFinderFeed;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/member/convert/MemberTextConvert$refreshPosterMedia$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        s0 s0Var = this.f114224e;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f114223d.u(context, this.f114225f, s0Var);
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/member/convert/MemberTextConvert$refreshPosterMedia$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
