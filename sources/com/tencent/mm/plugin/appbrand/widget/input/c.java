package com.tencent.mm.plugin.appbrand.widget.input;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes12.dex */
public class c implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f86112d;

    public c(f fVar) {
        this.f86112d = fVar;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        f fVar = this.f86112d;
        if (fVar.p(z16) && z16) {
            WeakReference weakReference = fVar.f86180h;
            com.tencent.mm.plugin.appbrand.page.p5 p5Var = (com.tencent.mm.plugin.appbrand.page.p5) weakReference.get();
            s4 s4Var = (s4) fVar.n();
            Map map = q1.f86370d;
            if (p5Var != null) {
                zc1.k0.b(new n1(p5Var, s4Var));
            }
            ((s4) fVar.n()).setInputId(fVar.f86178f);
            m.f86280a.d((com.tencent.mm.plugin.appbrand.page.p5) weakReference.get(), fVar);
        }
    }
}
