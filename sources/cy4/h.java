package cy4;

import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes3.dex */
public final class h implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f206866d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f206867e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f206868f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m f206869g;

    public h(RecyclerView recyclerView, int i16, int i17, m mVar) {
        this.f206866d = recyclerView;
        this.f206867e = i16;
        this.f206868f = i17;
        this.f206869g = mVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        int i16 = -(this.f206867e - this.f206868f);
        RecyclerView recyclerView = this.f206866d;
        recyclerView.scrollBy(0, i16);
        if (recyclerView.getScrollState() == 2) {
            return false;
        }
        this.f206869g.getViewTreeObserver().removeOnPreDrawListener(this);
        return true;
    }
}
