package com.tencent.mm.plugin.fts.ui.widget;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f129936d;

    public i(n nVar) {
        this.f129936d = nVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        oh5.f0 f0Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/widget/FTSActionBarAISearchView$initAISearchAndYuanbaoAd$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        n nVar = this.f129936d;
        s sVar = nVar.f129962y;
        StringBuilder sb6 = new StringBuilder("[fts] handleYuanbaoAdClick ");
        ej.m mVarA = sVar.a();
        sb6.append(mVarA != null ? mVarA.f221725a : null);
        m2.j("MicroMsg.FTS.FTSActionBarAISearchViewModel", sb6.toString(), null);
        ej.m mVarA2 = sVar.a();
        if (mVarA2 != null) {
            bv4.m mVarC = bv4.n0.c(ej.i.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            ((dj.w) ((ej.i) mVarC)).fa(mVarA2.f221725a, null, new o(sVar));
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.e("MicroMsg.FTS.FTSActionBarAISearchViewModel", "[handleYuanbaoAdClick] adInfo is null, jump failed.", null);
        }
        nVar.f129962y.f129978b.W3(ph4.a.f327339f, ph4.b.f327369u);
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/widget/FTSActionBarAISearchView$initAISearchAndYuanbaoAd$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
