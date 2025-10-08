package ji4;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes9.dex */
public final class f implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ RecyclerView f280264d;

    /* renamed from: e */
    public final /* synthetic */ i f280265e;

    /* renamed from: f */
    public final /* synthetic */ ViewGroup f280266f;

    public f(RecyclerView recyclerView, i iVar, ViewGroup viewGroup) {
        this.f280264d = recyclerView;
        this.f280265e = iVar;
        this.f280266f = viewGroup;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        RecyclerView recyclerView = this.f280264d;
        boolean z16 = recyclerView.computeVerticalScrollRange() > recyclerView.getHeight();
        i iVar = this.f280265e;
        boolean z17 = iVar.f().d().f290476c;
        ViewGroup viewGroup = this.f280266f;
        if (viewGroup != null) {
            viewGroup.setVisibility(z16 ? 8 : 0);
        }
        iVar.f().d().f290476c = z16;
        if (z17 != z16) {
            iVar.f().g();
        }
    }
}
