package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes6.dex */
public class v2 implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b3 f82059d;

    public v2(b3 b3Var) {
        this.f82059d = b3Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        Iterator it = ((HashSet) this.f82059d.f81379i).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        Iterator it = ((HashSet) this.f82059d.f81380m).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }
}
