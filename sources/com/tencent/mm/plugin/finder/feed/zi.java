package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.cf2;
import wq4.q04;

/* loaded from: classes2.dex */
public final class zi implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ dj f105432d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f105433e;

    public zi(dj djVar, c75.s0 s0Var) {
        this.f105432d = djVar;
        this.f105433e = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        xm2.o9 videoView;
        FinderItem feedObject;
        LinkedList<q04> mediaList;
        q04 q04Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderLongVideoRelViewCallback$updateEndHintLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f105432d.f100716i = false;
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) this.f105433e.n(R.id.e_k);
        if (finderVideoLayout != null && (videoView = finderVideoLayout.getVideoView()) != null) {
            c75.s0 s0Var = this.f105433e;
            dj djVar = this.f105432d;
            ((rd5.t0) rd5.t0.f344539d).A("MicroMsg.FinderLongVideoRelViewCallback");
            Object obj = s0Var.f20435i;
            BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
            if (baseFinderFeed != null && (feedObject = baseFinderFeed.getFeedObject()) != null && (mediaList = feedObject.getMediaList()) != null && (q04Var = (q04) ph5.n0.X(mediaList)) != null) {
                cf2 cf2Var = (cf2) q04Var.getCustom(45);
                if (cf2Var != null && cf2Var.getBoolean(1)) {
                    FinderThumbPlayerProxy finderThumbPlayerProxy = videoView instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) videoView : null;
                    if (finderThumbPlayerProxy != null) {
                        finderThumbPlayerProxy.setScalingInfo(new xm2.m4((cf2) q04Var.getCustom(45), com.tencent.mm.pluginsdk.ui.k1.CROP));
                    }
                }
            }
            videoView.setVideoViewFocused(true);
            pp2.k4.o(videoView, null, 1, null);
            e32.b0 b0Var = e32.b0.f218143a;
            View itemView = s0Var.itemView;
            kotlin.jvm.internal.o.f(itemView, "itemView");
            e32.c0 c0VarA = b0Var.a(itemView);
            if (c0VarA != null) {
                c0VarA.c();
            }
            MMActivity activity = djVar.f100708a;
            kotlin.jvm.internal.o.g(activity, "activity");
            e32.c0 c0VarA2 = b0Var.a(((com.tencent.mm.plugin.finder.viewmodel.component.di) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.di.class)).F3());
            if (c0VarA2 != null) {
                c0VarA2.c();
            }
            if (videoView instanceof FinderThumbPlayerProxy) {
                FinderThumbPlayerProxy finderThumbPlayerProxy2 = (FinderThumbPlayerProxy) videoView;
                finderThumbPlayerProxy2.setPlaySpeed(finderThumbPlayerProxy2.getPlaySpeedRatio());
            }
        }
        View viewE = this.f105432d.e();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewE, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/FinderLongVideoRelViewCallback$updateEndHintLayout$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewE.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewE, "com/tencent/mm/plugin/finder/feed/FinderLongVideoRelViewCallback$updateEndHintLayout$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        MMActivity activity2 = this.f105432d.f100708a;
        kotlin.jvm.internal.o.g(activity2, "activity");
        View entHintLayout = ((com.tencent.mm.plugin.finder.viewmodel.component.di) d05.z.f207384a.a(activity2).a(com.tencent.mm.plugin.finder.viewmodel.component.di.class)).F3().getEntHintLayout();
        if (entHintLayout != null) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(entHintLayout, arrayList3.toArray(), "com/tencent/mm/plugin/finder/feed/FinderLongVideoRelViewCallback$updateEndHintLayout$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            entHintLayout.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(entHintLayout, "com/tencent/mm/plugin/finder/feed/FinderLongVideoRelViewCallback$updateEndHintLayout$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        fk2.p5 p5Var = fk2.p5.f230556a;
        MMActivity context = this.f105432d.f100708a;
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class);
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        JSONObject jSONObject = new JSONObject();
        dj djVar2 = this.f105432d;
        c75.s0 s0Var2 = this.f105433e;
        jSONObject.put("first_feedid", ah0.v.t(djVar2.f100709b.f105450v));
        jSONObject.put("feedid", ah0.v.t(((sf2.j5) s0Var2.f20435i).getItemId()));
        fk2.p5.e(p5Var, al2VarJ3, "feed_replay", 1, jSONObject, false, 16, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderLongVideoRelViewCallback$updateEndHintLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
