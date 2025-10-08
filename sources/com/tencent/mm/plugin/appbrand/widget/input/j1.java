package com.tencent.mm.plugin.appbrand.widget.input;

import android.app.Activity;
import android.view.View;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public class j1 implements t5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g1 f86245a;

    public j1(g1 g1Var) {
        this.f86245a = g1Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t5
    public void a(boolean z16) {
        g1 g1Var = this.f86245a;
        he1.a aVar = g1Var.f86201p;
        if (aVar != null) {
            if (!z16) {
                ((k2) aVar).e(g1Var, false, 0);
            } else {
                ((k2) aVar).e(g1Var, true, g1Var.f86197i);
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t5
    public int b() {
        return this.f86245a.f86197i;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t5
    public void d(int i16) {
        g1 g1Var = this.f86245a;
        he1.a aVar = g1Var.f86201p;
        if (aVar != null) {
            ((k2) aVar).e(g1Var, i16 > 0, i16);
        }
        g1Var.f86197i = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t5
    public Activity getActivity() {
        g1 g1Var = this.f86245a;
        WeakReference weakReference = g1Var.f86196h;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return (Activity) g1Var.f86196h.get();
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.t5
    public View getContentView() {
        return this.f86245a;
    }
}
