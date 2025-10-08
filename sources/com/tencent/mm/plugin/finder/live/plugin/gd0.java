package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class gd0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ld0 f106739d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd0(ld0 ld0Var) {
        super(0);
        this.f106739d = ld0Var;
    }

    @Override // di5.a
    public Object invoke() {
        View view;
        com.tencent.mm.plugin.finder.live.widget.g40 g40Var = this.f106739d.f107312y;
        g40Var.getClass();
        if (md2.k4.f304092a.L0().getBoolean("LINK_RED_DOT_ENABLE_KEY", true) && (view = g40Var.f111873q) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorMicEntranceWidget", "onAcceptLinkMicSelf", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveVisitorMicEntranceWidget", "onAcceptLinkMicSelf", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
