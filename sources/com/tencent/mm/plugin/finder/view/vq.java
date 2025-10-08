package com.tencent.mm.plugin.finder.view;

import android.view.MotionEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public final class vq extends q0 {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f125208d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SimpleTouchableLayout f125209e;

    public vq(SimpleTouchableLayout simpleTouchableLayout) {
        this.f125209e = simpleTouchableLayout;
        this.f125208d = new WeakReference(simpleTouchableLayout);
    }

    @Override // com.tencent.mm.plugin.finder.view.p0
    public void onLongPress(MotionEvent e16) {
        kotlin.jvm.internal.o.g(e16, "e");
        Object obj = this.f125208d.get();
        qq onSimultaneouslyLongPressListener = this.f125209e.getOnSimultaneouslyLongPressListener();
        if (obj == null || onSimultaneouslyLongPressListener == null) {
            return;
        }
        SimpleTouchableLayout simpleTouchableLayout = (SimpleTouchableLayout) obj;
        simpleTouchableLayout.f123752h = true;
        com.tencent.mm.plugin.finder.convert.l9 l9Var = (com.tencent.mm.plugin.finder.convert.l9) onSimultaneouslyLongPressListener;
        c75.s0 s0Var = l9Var.f98251a;
        Object obj2 = s0Var.f20435i;
        kotlin.jvm.internal.o.f(obj2, "getAssociatedObject(...)");
        l9Var.f98254d.n0(s0Var, simpleTouchableLayout, (BaseFinderFeed) obj2, e16);
    }
}
