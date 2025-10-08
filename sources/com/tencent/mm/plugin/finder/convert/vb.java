package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes2.dex */
public final class vb implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ od f99074d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f99075e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f99076f;

    public vb(od odVar, TextView textView, BaseFinderFeed baseFinderFeed) {
        this.f99074d = odVar;
        this.f99075e = textView;
        this.f99076f = baseFinderFeed;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MMActivity f115726d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshNativeDramaPromotion$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        od odVar = this.f99074d;
        if (!((d42.g) odVar.f98484f).o0(true) && (f115726d = odVar.f98484f.getF115726d()) != null) {
            f115726d.finish();
        }
        kotlin.jvm.internal.o.d(view);
        fk2.x1 x1Var = fk2.x1.f230685a;
        Context context = this.f99075e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Map mapC = x1Var.c(context);
        BaseFinderFeed baseFinderFeed = this.f99076f;
        mapC.put("feed_id", ah0.v.t(baseFinderFeed.getItemId()));
        mapC.put("session_buffer", baseFinderFeed.c0());
        j42.o0.b(view, "feed_close_btn", "view_clk", 0, mapC, null, 20, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshNativeDramaPromotion$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
