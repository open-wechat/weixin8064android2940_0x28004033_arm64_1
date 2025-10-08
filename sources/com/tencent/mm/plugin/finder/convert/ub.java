package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes2.dex */
public final class ub implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98995d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f98996e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageView f98997f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ TextView f98998g;

    public ub(c75.s0 s0Var, BaseFinderFeed baseFinderFeed, ImageView imageView, TextView textView) {
        this.f98995d = s0Var;
        this.f98996e = baseFinderFeed;
        this.f98997f = imageView;
        this.f98998g = textView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshNativeDramaPromotion$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        xm2.o9 videoView = ((FinderVideoLayout) this.f98995d.n(R.id.e_k)).getVideoView();
        FinderThumbPlayerProxy finderThumbPlayerProxy = videoView instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView : null;
        if (finderThumbPlayerProxy == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshNativeDramaPromotion$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        BaseFinderFeed baseFinderFeed = this.f98996e;
        baseFinderFeed.w1(!baseFinderFeed.getPromotionMute());
        finderThumbPlayerProxy.setForceMute(baseFinderFeed.getPromotionMute());
        finderThumbPlayerProxy.setMute(baseFinderFeed.getPromotionMute());
        ImageView imageView = this.f98997f;
        if (imageView != null) {
            imageView.setImageResource(baseFinderFeed.getPromotionMute() ? R.raw.video_mute_btn_off : R.raw.volume_on_filled);
        }
        if (view != null) {
            fk2.x1 x1Var = fk2.x1.f230685a;
            Context context = this.f98998g.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            Map mapC = x1Var.c(context);
            mapC.put("feed_id", ah0.v.t(baseFinderFeed.getItemId()));
            mapC.put("feed_voice_switch_result", Integer.valueOf(baseFinderFeed.getPromotionMute() ? 2 : 1));
            mapC.put("session_buffer", baseFinderFeed.c0());
            j42.o0.b(view, "feed_voice_switch", "view_clk", 0, mapC, null, 20, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshNativeDramaPromotion$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
