package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.video.FinderFullSeekBarLayout;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;

/* loaded from: classes2.dex */
public final class y9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f99301d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderFullSeekBarLayout f99302e;

    public y9(c75.s0 s0Var, FinderFullSeekBarLayout finderFullSeekBarLayout) {
        this.f99301d = s0Var;
        this.f99302e = finderFullSeekBarLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$onBindViewHolder$7$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ArrayList arrayList2 = new ArrayList();
        c75.s0 s0Var = this.f99301d;
        View viewN = s0Var.n(R.id.f41053ee3);
        if (viewN != null) {
            arrayList2.add(viewN);
        }
        FinderFullSeekBarLayout finderFullSeekBarLayout = this.f99302e;
        arrayList2.add(finderFullSeekBarLayout.getSeekLayout());
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) s0Var.n(R.id.e_k);
        xm2.o9 videoView = finderVideoLayout != null ? finderVideoLayout.getVideoView() : null;
        FinderThumbPlayerProxy finderThumbPlayerProxy = videoView instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView : null;
        if (finderThumbPlayerProxy != null) {
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a((AppCompatActivity) context).a(FinderSpeedControlUIC.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            FinderSpeedControlUIC.P3((FinderSpeedControlUIC) c1VarA, s0Var, arrayList2, finderThumbPlayerProxy, 0, false, new x9(finderFullSeekBarLayout), 24, null);
            fk2.p5 p5Var = fk2.p5.f230556a;
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            jz jzVar = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context2).a(jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            JSONObject jSONObject = new JSONObject();
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) s0Var.f20435i;
            if (baseFinderFeed != null) {
                jSONObject.put("feedid", ah0.v.t(baseFinderFeed.getItemId()));
            }
            fk2.p5.e(p5Var, al2VarJ3, "accelerate_play", 1, jSONObject, false, 16, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$onBindViewHolder$7$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
