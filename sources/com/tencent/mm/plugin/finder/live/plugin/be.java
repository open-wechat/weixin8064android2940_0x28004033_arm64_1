package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.view.animation.AlphaAnimation;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class be implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final SoftReference f106083d;

    public be(SoftReference softReference) {
        this.f106083d = softReference;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        vf vfVar;
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        SoftReference softReference = this.f106083d;
        if (softReference != null && (vfVar = (vf) softReference.get()) != null) {
            boolean z16 = !zBooleanValue;
            vfVar.B1().post(new df(iIntValue, vfVar));
            if (z16) {
                AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
                alphaAnimation.setDuration(500L);
                alphaAnimation.setAnimationListener(new mf(vfVar));
                vfVar.f108692t.startAnimation(alphaAnimation);
            } else {
                View view = vfVar.f108692t;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommentPlugin", "unDoDescSticky", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommentPlugin", "unDoDescSticky", "(IZ)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        return oh5.f0.f319900a;
    }
}
