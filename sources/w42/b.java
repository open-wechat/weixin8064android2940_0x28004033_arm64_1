package w42;

import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.feed.flow.FlowLayoutManager;

/* loaded from: classes14.dex */
public class b implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d */
    public final /* synthetic */ RecyclerView f388878d;

    /* renamed from: e */
    public final /* synthetic */ FlowLayoutManager f388879e;

    public b(FlowLayoutManager flowLayoutManager, RecyclerView recyclerView) {
        this.f388879e = flowLayoutManager;
        this.f388878d = recyclerView;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.f388878d.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        FlowLayoutManager flowLayoutManager = this.f388879e;
        flowLayoutManager.f100885q = null;
        x42.a aVar = flowLayoutManager.f100881m;
        aVar.f419976b = flowLayoutManager.f100880i.c();
        aVar.f419978d.clear();
        aVar.e();
    }
}
