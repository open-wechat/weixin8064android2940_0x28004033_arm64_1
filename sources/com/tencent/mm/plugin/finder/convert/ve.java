package com.tencent.mm.plugin.finder.convert;

import android.animation.Animator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.al2;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class ve implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f99083d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f99084e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xe f99085f;

    public ve(ViewGroup viewGroup, ViewGroup viewGroup2, xe xeVar) {
        this.f99083d = viewGroup;
        this.f99084e = viewGroup2;
        this.f99085f = xeVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f99083d.findViewById(R.id.efr).animate().alpha(1.0f).setDuration(500L).start();
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_FEED_LIKE_ANIM_GUIDE_BOOLEAN_SYNC, Boolean.TRUE);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) throws JSONException {
        v42.b bVar;
        u42.g gVar;
        BaseFinderFeed baseFinderFeed;
        Context context;
        pp2.k9 k9VarWc;
        View viewFindViewById = this.f99084e.findViewById(R.id.efr);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert$showLikeAnim$1$1$invoke$$inlined$addListener$default$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewFindViewById.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/convert/FinderFeedFullLiveConvert$showLikeAnim$1$1$invoke$$inlined$addListener$default$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        xe xeVar = this.f99085f;
        c75.s0 s0Var = xeVar.f98501z;
        if (s0Var == null || (bVar = (v42.b) xeVar.f97427e.a(s0Var, v42.b.class)) == null || (baseFinderFeed = (gVar = ((s72.g1) bVar).f369882d).f369889h) == null) {
            return;
        }
        c75.s0 s0Var2 = gVar.f369890i;
        al2 al2VarJ3 = (s0Var2 == null || (context = s0Var2.f20431e) == null || (k9VarWc = ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).Wc(context)) == null) ? null : ((jz) k9VarWc).J3();
        com.tencent.mm.plugin.finder.assist.u3 u3Var = com.tencent.mm.plugin.finder.assist.u3.f97096a;
        LinkedList linkedList = new LinkedList();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("feedActionType", 87);
        jSONObject.put("feedActionSubType", com.tencent.mm.plugin.appbrand.jsapi.media.a4.CTRL_INDEX);
        linkedList.add(jSONObject.toString());
        u3Var.b(al2VarJ3, baseFinderFeed, linkedList);
        yc2.r1 r1Var = yc2.r1.Z2;
        oh5.l[] lVarArr = new oh5.l[1];
        jp1 liveInfo = baseFinderFeed.getFeedObject().getLiveInfo();
        lVarArr[0] = new oh5.l("liveid", ah0.v.t(liveInfo != null ? liveInfo.getLong(0) : 0L));
        u3Var.c(al2VarJ3, r1Var, ph5.c1.h(lVarArr));
    }
}
