package br;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import bv4.n0;
import com.tencent.mm.accessibility.core.area.ExpandTouchDelegate;
import com.tencent.mm.player.ui.MMLivePhotoDefaultPlayerPlayTagView;
import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerViewContainer;
import com.tencent.mm.pluginsdk.ui.k1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.base.MultiTouchImageView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import vj.w7;

@cv4.b
/* loaded from: classes10.dex */
public final class u extends bv4.w implements w7 {
    public void aa(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        int iB = is4.a.b(a3.f181960a, 8);
        int iB2 = is4.a.b(a3.f181960a, 6);
        ExpandTouchDelegate.Companion.expand$default(ExpandTouchDelegate.INSTANCE, view, iB2, iB, iB2, iB, false, 32, null);
    }

    public zy0.c da(bz0.a config, Context context) {
        kotlin.jvm.internal.o.g(config, "config");
        kotlin.jvm.internal.o.g(context, "context");
        config.f18680b.getClass();
        zy0.b bVar = new zy0.b(context);
        HashMap map = bVar.f448190d;
        String canonicalName = az0.r.class.getCanonicalName();
        kotlin.jvm.internal.o.d(canonicalName);
        map.put(canonicalName, new az0.r(bVar));
        String canonicalName2 = az0.p.class.getCanonicalName();
        kotlin.jvm.internal.o.d(canonicalName2);
        map.put(canonicalName2, new az0.p(bVar));
        String canonicalName3 = az0.w.class.getCanonicalName();
        kotlin.jvm.internal.o.d(canonicalName3);
        map.put(canonicalName3, new az0.w(bVar));
        String canonicalName4 = az0.c.class.getCanonicalName();
        kotlin.jvm.internal.o.d(canonicalName4);
        map.put(canonicalName4, new az0.c(bVar));
        String canonicalName5 = az0.h.class.getCanonicalName();
        kotlin.jvm.internal.o.d(canonicalName5);
        map.put(canonicalName5, new az0.h(bVar));
        String canonicalName6 = az0.g.class.getCanonicalName();
        kotlin.jvm.internal.o.d(canonicalName6);
        map.put(canonicalName6, new az0.g(bVar));
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            ((az0.x) ((Map.Entry) it.next()).getValue()).d(config);
        }
        RelativeLayout relativeLayout = bVar.f448191e;
        az0.w wVar = (az0.w) bVar.a(az0.w.class);
        Context context2 = bVar.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        View view = null;
        MultiTouchImageView multiTouchImageView = new MultiTouchImageView(context2, null);
        wVar.f10441f = multiTouchImageView;
        multiTouchImageView.setCustomScaleType(ImageView.ScaleType.FIT_CENTER);
        MultiTouchImageView multiTouchImageView2 = wVar.f10441f;
        if (multiTouchImageView2 == null) {
            kotlin.jvm.internal.o.o("thumbView");
            throw null;
        }
        multiTouchImageView2.setVisibility(wVar.f10445j ? 0 : 4);
        wVar.f10442g = kotlinx.coroutines.l.d(wVar.f10449c, null, null, new az0.t(wVar, null), 3, null);
        if (wVar.f10444i) {
            MultiTouchImageView multiTouchImageView3 = wVar.f10441f;
            if (multiTouchImageView3 == null) {
                kotlin.jvm.internal.o.o("thumbView");
                throw null;
            }
            multiTouchImageView3.setOnLongClickListener(new az0.u(wVar));
            MultiTouchImageView multiTouchImageView4 = wVar.f10441f;
            if (multiTouchImageView4 == null) {
                kotlin.jvm.internal.o.o("thumbView");
                throw null;
            }
            multiTouchImageView4.setOnTouchListener(new az0.v(wVar));
        }
        MultiTouchImageView multiTouchImageView5 = wVar.f10441f;
        if (multiTouchImageView5 == null) {
            kotlin.jvm.internal.o.o("thumbView");
            throw null;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13, -1);
        relativeLayout.addView(multiTouchImageView5, layoutParams);
        az0.p pVar = (az0.p) bVar.a(az0.p.class);
        Context context3 = bVar.getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        pVar.f10413f = new FrameLayout(context3);
        ThumbPlayerViewContainer thumbPlayerViewContainer = new ThumbPlayerViewContainer(context3, null, 0, 6, null);
        pVar.f10414g = thumbPlayerViewContainer;
        thumbPlayerViewContainer.setVisibility(8);
        ThumbPlayerViewContainer thumbPlayerViewContainer2 = pVar.f10414g;
        if (thumbPlayerViewContainer2 == null) {
            kotlin.jvm.internal.o.o("tpPlayerView");
            throw null;
        }
        bz0.d dVar = pVar.f10419l;
        if (dVar == null) {
            kotlin.jvm.internal.o.o("uiConfig");
            throw null;
        }
        thumbPlayerViewContainer2.setMute(dVar.f18692g);
        ThumbPlayerViewContainer thumbPlayerViewContainer3 = pVar.f10414g;
        if (thumbPlayerViewContainer3 == null) {
            kotlin.jvm.internal.o.o("tpPlayerView");
            throw null;
        }
        if (pVar.f10419l == null) {
            kotlin.jvm.internal.o.o("uiConfig");
            throw null;
        }
        thumbPlayerViewContainer3.setScaleType(k1.DEFAULT);
        FrameLayout frameLayout = pVar.f10413f;
        if (frameLayout == null) {
            kotlin.jvm.internal.o.o("videoViewContainer");
            throw null;
        }
        ThumbPlayerViewContainer thumbPlayerViewContainer4 = pVar.f10414g;
        if (thumbPlayerViewContainer4 == null) {
            kotlin.jvm.internal.o.o("tpPlayerView");
            throw null;
        }
        frameLayout.addView(thumbPlayerViewContainer4, new FrameLayout.LayoutParams(-1, -1));
        ThumbPlayerViewContainer thumbPlayerViewContainer5 = pVar.f10414g;
        if (thumbPlayerViewContainer5 == null) {
            kotlin.jvm.internal.o.o("tpPlayerView");
            throw null;
        }
        thumbPlayerViewContainer5.setOnSurfaceCallback(new az0.i(pVar));
        ThumbPlayerViewContainer thumbPlayerViewContainer6 = pVar.f10414g;
        if (thumbPlayerViewContainer6 == null) {
            kotlin.jvm.internal.o.o("tpPlayerView");
            throw null;
        }
        thumbPlayerViewContainer6.setOnInfoCallback(new az0.j(pVar));
        ThumbPlayerViewContainer thumbPlayerViewContainer7 = pVar.f10414g;
        if (thumbPlayerViewContainer7 == null) {
            kotlin.jvm.internal.o.o("tpPlayerView");
            throw null;
        }
        thumbPlayerViewContainer7.setVideoCallback(new az0.k(pVar));
        FrameLayout frameLayout2 = pVar.f10413f;
        if (frameLayout2 == null) {
            kotlin.jvm.internal.o.o("videoViewContainer");
            throw null;
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams2.addRule(13, -1);
        relativeLayout.addView(frameLayout2, layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams3.addRule(13, -1);
        bVar.addView(relativeLayout, layoutParams3);
        az0.r rVar = (az0.r) bVar.a(az0.r.class);
        Context context4 = bVar.getContext();
        kotlin.jvm.internal.o.f(context4, "getContext(...)");
        if (rVar.f10424f) {
            View view2 = rVar.f10425g;
            if (view2 != null) {
                rVar.f10427i = view2;
            } else {
                MMLivePhotoDefaultPlayerPlayTagView mMLivePhotoDefaultPlayerPlayTagView = new MMLivePhotoDefaultPlayerPlayTagView(context4);
                rVar.f10427i = mMLivePhotoDefaultPlayerPlayTagView;
                mMLivePhotoDefaultPlayerPlayTagView.setOnClickListener(new az0.q(rVar));
                w7 w7Var = (w7) n0.c(w7.class);
                View view3 = rVar.f10427i;
                kotlin.jvm.internal.o.d(view3);
                ((u) w7Var).aa(view3);
            }
            view = rVar.f10427i;
        }
        if (view != null) {
            bVar.addView(view, ((az0.r) bVar.a(az0.r.class)).l());
        }
        return bVar;
    }
}
