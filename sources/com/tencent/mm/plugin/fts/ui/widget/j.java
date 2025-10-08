package com.tencent.mm.plugin.fts.ui.widget;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f129937d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ts2.c f129938e;

    public j(n nVar, ts2.c cVar) {
        this.f129937d = nVar;
        this.f129938e = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/widget/FTSActionBarAISearchView$initAISearchAndYuanbaoAd$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n nVar = this.f129937d;
        nVar.f129962y.f129978b.W3(ph4.a.f327340g, ph4.b.f327370v);
        s sVar = nVar.f129962y;
        sVar.getClass();
        ts2.c innerInputConfig = this.f129938e;
        kotlin.jvm.internal.o.g(innerInputConfig, "innerInputConfig");
        ns2.g gVar = sVar.f129978b;
        String str = innerInputConfig.f366784a;
        kotlin.jvm.internal.o.f(str, "getHotword(...)");
        int i16 = innerInputConfig.f366785b;
        int i17 = innerInputConfig.f366786c;
        String str2 = innerInputConfig.f366788e;
        kotlin.jvm.internal.o.f(str2, "getNavBarParms(...)");
        String str3 = innerInputConfig.f366787d;
        kotlin.jvm.internal.o.f(str3, "getExtParams(...)");
        gVar.S3(str, i16, i17, str2, str3);
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/widget/FTSActionBarAISearchView$initAISearchAndYuanbaoAd$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
