package com.tencent.mm.plugin.appbrand.widget.input;

import android.view.View;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class g3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t3 f86208d;

    public g3(t3 t3Var) {
        this.f86208d = t3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        t3 t3Var = this.f86208d;
        View view = t3Var.f86413q;
        if (view != null) {
            WeakHashMap weakHashMap = g4.o1.f235921a;
            if (g4.a1.b(view)) {
                if (t3Var.f86412p.t()) {
                    t3Var.post(this);
                } else {
                    t3Var.f86413q.requestLayout();
                }
            }
        }
    }
}
