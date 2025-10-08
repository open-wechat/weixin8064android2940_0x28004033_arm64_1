package bs2;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r2;
import com.tencent.mm.plugin.forcenotify.ui.view.StackLayoutManager;

/* loaded from: classes14.dex */
public final class d extends r2 {

    /* renamed from: a */
    public final /* synthetic */ StackLayoutManager f17728a;

    /* renamed from: b */
    public final /* synthetic */ RecyclerView f17729b;

    public d(StackLayoutManager stackLayoutManager, RecyclerView recyclerView) {
        this.f17728a = stackLayoutManager;
        this.f17729b = recyclerView;
    }

    @Override // androidx.recyclerview.widget.r2
    public boolean a(int i16, int i17) {
        b bVar = i17 < 0 ? b.f17725e : b.f17724d;
        StackLayoutManager stackLayoutManager = this.f17728a;
        int height = stackLayoutManager.getHeight() * (stackLayoutManager.getItemCount() - 1);
        int i18 = stackLayoutManager.f129164m;
        boolean z16 = false;
        if (1 <= i18 && i18 < height) {
            z16 = true;
        }
        if (z16) {
            stackLayoutManager.f129165n = true;
        }
        StackLayoutManager.m(stackLayoutManager, this.f17729b, bVar);
        return true;
    }
}
