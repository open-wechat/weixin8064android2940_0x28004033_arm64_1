package r55;

import android.view.View;
import com.tencent.mm.ui.kk;

/* loaded from: classes7.dex */
public class f implements View.OnAttachStateChangeListener {

    /* renamed from: d */
    public final /* synthetic */ t f342620d;

    public f(t tVar) {
        this.f342620d = tVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        kk.a("SelectableTextHelper", "onViewAttachedToWindow", new Object[0]);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        kk.a("SelectableTextHelper", "onViewDetachedFromWindow", new Object[0]);
        this.f342620d.b();
    }
}
