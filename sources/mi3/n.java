package mi3;

import android.view.View;
import android.view.ViewTreeObserver;
import com.tencent.mm.plugin.recordvideo.plugin.cropvideo.EditVideoSeekBarView;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;
import rd5.u0;

/* loaded from: classes13.dex */
public final class n implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f305551d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EditVideoSeekBarView f305552e;

    public n(View view, EditVideoSeekBarView editVideoSeekBarView) {
        this.f305551d = view;
        this.f305552e = editVideoSeekBarView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        this.f305551d.getViewTreeObserver().removeOnPreDrawListener(this);
        if (this.f305552e.getRecyclerThumbSeekBar().b() > 0.001f) {
            EditVideoSeekBarView editVideoSeekBarView = this.f305552e;
            editVideoSeekBarView.c(editVideoSeekBarView.recyclerThumbSeekBar.c(), editVideoSeekBarView.recyclerThumbSeekBar.b());
            return true;
        }
        m2.j("MicroMsg.VideoSeekBarEditorView", "run delay branch", null);
        u0 u0Var = t0.f344539d;
        m mVar = new m(this.f305552e);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(mVar, 100L, false);
        return true;
    }
}
