package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.View;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class ce implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final SoftReference f106224d;

    public ce(SoftReference softReference) {
        this.f106224d = softReference;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Exception {
        vf vfVar;
        String content = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(content, "content");
        SoftReference softReference = this.f106224d;
        if (softReference != null && (vfVar = (vf) softReference.get()) != null) {
            sb2.y0 y0Var = new sb2.y0(((r62.l) vfVar.S0().a(r62.l.class)).f342840g.d());
            Context context = vfVar.f3734d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            od2.b2 b2Var = new od2.b2(vfVar.f108692t);
            Object obj3 = vfVar.F.f318257m.get(iIntValue);
            kotlin.jvm.internal.o.f(obj3, "get(...)");
            y0Var.t(context, b2Var, (qb2.fd) obj3, iIntValue, true);
            View view = vfVar.f108692t;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommentPlugin", "doDescSticky", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveCommentPlugin", "doDescSticky", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            vfVar.B1().post(new df(iIntValue, vfVar));
        }
        return oh5.f0.f319900a;
    }
}
