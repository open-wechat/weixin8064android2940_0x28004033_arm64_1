package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import wq4.v22;

/* loaded from: classes3.dex */
public final class x0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveAfterPluginRecommendLiveView f110370d;

    /* renamed from: e */
    public final /* synthetic */ sf2.s2 f110371e;

    public x0(FinderLiveAfterPluginRecommendLiveView finderLiveAfterPluginRecommendLiveView, sf2.s2 s2Var) {
        this.f110370d = finderLiveAfterPluginRecommendLiveView;
        this.f110371e = s2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        com.tencent.mm.protobuf.g byteString;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveAfterPluginRecommendLiveView$renderMoreBtn$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FinderLiveAfterPluginRecommendLiveView.f109381w;
        FinderLiveAfterPluginRecommendLiveView finderLiveAfterPluginRecommendLiveView = this.f110370d;
        finderLiveAfterPluginRecommendLiveView.getClass();
        Intent intent = new Intent();
        sf2.s2 s2Var = this.f110371e;
        intent.putExtra("nearby_live_enter_from_live_end_liveid_key", ah0.v.t(s2Var.f355588m.getLong(0)));
        dc5.j[] jVarArr = dc5.j.f210113d;
        intent.putExtra("nearby_live_enter_source_params_key", 6);
        intent.putExtra("nearby_live_disable_clean_red_params_key", true);
        intent.putExtra("nearby_live_preload_cache_business_params_key", "liveEndPage");
        intent.putExtra("nearby_live_forbid_enter_preload_params_key", true);
        v22 v22Var = s2Var.f355596u;
        if (v22Var != null && (byteString = v22Var.getByteString(2)) != null) {
            intent.putExtra("nearby_live_target_last_buffer_params_key", byteString.g());
        }
        bc.n nVar = (bc.n) bv4.n0.c(bc.n.class);
        Context context = finderLiveAfterPluginRecommendLiveView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((v00.s) nVar).aa(context, intent);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveAfterPluginRecommendLiveView$renderMoreBtn$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
