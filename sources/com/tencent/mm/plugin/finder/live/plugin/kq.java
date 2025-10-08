package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class kq extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nr f107215d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f107216e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kq(nr nrVar, float f16) {
        super(1);
        this.f107215d = nrVar;
        this.f107216e = f16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (!(it instanceof ViewGroup) && it.getId() != this.f107215d.f107632y.getId() && it.getId() != R.id.tdi) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(this.f107216e));
            Collections.reverse(arrayList);
            ie0.a.d(it, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPlugin$initVoicePanel$2$onVoiceStart$1", "invoke", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            it.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(it, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveInputPlugin$initVoicePanel$2$onVoiceStart$1", "invoke", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        return oh5.f0.f319900a;
    }
}
