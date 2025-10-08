package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.view.FinderPopupBubbleView;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderHomeUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class gf implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pf f97865d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.extension.reddot.ra f97866e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderPopupBubbleView f97867f;

    public gf(pf pfVar, com.tencent.mm.plugin.finder.extension.reddot.ra raVar, FinderPopupBubbleView finderPopupBubbleView) {
        this.f97865d = pfVar;
        this.f97866e = raVar;
        this.f97867f = finderPopupBubbleView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullMergedHeaderConvert$handleFinderPopupBubble$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        pf pfVar = this.f97865d;
        FinderPopupBubbleView finderPopupBubbleView = pfVar.f98568t;
        com.tencent.mm.plugin.finder.extension.reddot.ra raVar = this.f97866e;
        if (finderPopupBubbleView != null) {
            MMActivity context = pfVar.f98556e.f105314g;
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = (jz) d05.z.f207384a.a(context).a(jz.class);
            finderPopupBubbleView.t(jzVar != null ? jzVar.K3(pfVar.f98556e.f105321p) : null, raVar, pfVar.f98556e.G0());
        }
        FinderPopupBubbleView finderPopupBubbleView2 = this.f97867f;
        Context context2 = finderPopupBubbleView2.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((com.tencent.mm.plugin.finder.viewmodel.component.kv) zVar.a((AppCompatActivity) context2).a(com.tencent.mm.plugin.finder.viewmodel.component.kv.class)).I3(com.tencent.mm.plugin.finder.view.oe.f124735f, raVar);
        Context context3 = finderPopupBubbleView2.getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context3 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar2.a((AppCompatActivity) context3).a(com.tencent.mm.plugin.finder.viewmodel.component.kv.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        com.tencent.mm.plugin.finder.viewmodel.component.kv kvVar = (com.tencent.mm.plugin.finder.viewmodel.component.kv) c1VarA;
        AppCompatActivity activity = kvVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        kvVar.F3("click_popup", ((FinderHomeUIC) d05.z.f207384a.a(activity).a(FinderHomeUIC.class)).C3(), true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullMergedHeaderConvert$handleFinderPopupBubble$1$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
