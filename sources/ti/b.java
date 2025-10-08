package ti;

import android.view.View;
import vi.j;

/* loaded from: classes11.dex */
public class b implements View.OnAttachStateChangeListener {

    /* renamed from: d */
    public final /* synthetic */ i f364642d;

    public b(i iVar) {
        this.f364642d = iVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        ki.b bVar;
        j.c("Matrix.FrameDecorator", "onViewAttachedToWindow", new Object[0]);
        if (!pg.d.c() || (bVar = (ki.b) pg.d.d().a(ki.b.class)) == null) {
            return;
        }
        bVar.f289571n.k(this.f364642d);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        ki.b bVar;
        j.c("Matrix.FrameDecorator", "onViewDetachedFromWindow", new Object[0]);
        if (!pg.d.c() || (bVar = (ki.b) pg.d.d().a(ki.b.class)) == null) {
            return;
        }
        bVar.f289571n.l(this.f364642d, false);
    }
}
