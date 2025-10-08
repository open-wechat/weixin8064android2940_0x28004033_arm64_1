package com.tencent.mm.plugin.finder.live.widget;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.ArrayList;
import java.util.Collections;
import wq4.hu1;

/* loaded from: classes3.dex */
public final class fw extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final String f111833m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f111834n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f111835o;

    /* renamed from: p, reason: collision with root package name */
    public dk f111836p;

    /* renamed from: q, reason: collision with root package name */
    public final int f111837q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f111838r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f111833m = "Micro.FinderLiveSimplePostController";
        this.f111837q = 86400;
        this.f111838r = oh5.h.a(new tv(this));
    }

    public final void N3(View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.addListener(new rv(view));
        objectAnimatorOfFloat.start();
    }

    public final void O3(View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(500L);
        objectAnimatorOfFloat.addListener(new sv(view));
        objectAnimatorOfFloat.start();
    }

    public final View P3() {
        View viewF3 = F3(R.id.f42025te0);
        if (viewF3 == null) {
            return null;
        }
        viewF3.setOnClickListener(new ew(this));
        return viewF3;
    }

    public final View Q3() {
        return F3(R.id.t2m);
    }

    public final void R3() {
        View viewP3 = P3();
        if (viewP3 == null) {
            return;
        }
        int i16 = (!md2.k4.f304092a.n2((hu1) ((kotlinx.coroutines.flow.g3) ((zd2.z0) business(zd2.z0.class)).f444362f).getValue()) || ((zd2.v0) business(zd2.v0.class)).Y3()) ? 8 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewP3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveSimplePostController", "refreshSimpleCameraConfigView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewP3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewP3, "com/tencent/mm/plugin/finder/live/widget/FinderLiveSimplePostController", "refreshSimpleCameraConfigView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        ld2.u.p(this, null, null, new aw(this, null), 3, null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f111834n = false;
    }
}
