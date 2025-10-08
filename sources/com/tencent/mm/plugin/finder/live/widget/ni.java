package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class ni implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ qi f112613d;

    public ni(qi qiVar) {
        this.f112613d = qiVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        qi qiVar = this.f112613d;
        ViewGroup viewGroup = qiVar.f112920d;
        qiVar.f112926m = (ViewGroup) viewGroup.findViewById(R.id.gmn);
        qiVar.f112927n = viewGroup.findViewById(R.id.gmm);
        ViewGroup viewGroup2 = qiVar.f112926m;
        Integer numValueOf = viewGroup2 != null ? Integer.valueOf(viewGroup2.indexOfChild(qiVar)) : null;
        if (numValueOf != null && numValueOf.intValue() == -1) {
            md2.k4.f304092a.Q2(qiVar);
            ViewGroup viewGroup3 = qiVar.f112926m;
            if (viewGroup3 != null) {
                viewGroup3.addView(qiVar);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(qiVar.f112922f, "bubbleAttachToParent, have contain child!", null);
        }
        ViewGroup viewGroup4 = qiVar.f112926m;
        if (viewGroup4 != null) {
            viewGroup4.setVisibility(0);
        }
        View view = qiVar.f112927n;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveGameJoinGuideBubbleWidget$bubbleAttachToParent$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveGameJoinGuideBubbleWidget$bubbleAttachToParent$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ViewGroup viewGroup5 = qiVar.f112926m;
        if (viewGroup5 != null) {
            viewGroup5.setTag(Integer.valueOf(qiVar.getId()));
        }
        qiVar.f112934u = 0;
        qiVar.f112935v = 0;
        qiVar.g();
    }
}
