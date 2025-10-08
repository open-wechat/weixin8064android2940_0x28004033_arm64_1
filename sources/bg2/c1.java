package bg2;

import android.view.ViewGroup;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.plugin.finder.nearby.live.NearbyLiveItemConvertFactory;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class c1 extends WxRecyclerAdapter {
    public c1(ArrayList arrayList, NearbyLiveItemConvertFactory nearbyLiveItemConvertFactory) {
        super(nearbyLiveItemConvertFactory, arrayList, false, 4, null);
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, androidx.recyclerview.widget.c2
    /* renamed from: x0 */
    public void onViewAttachedToWindow(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewAttachedToWindow(holder);
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams == null || !(layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            return;
        }
        ((StaggeredGridLayoutManager.LayoutParams) layoutParams).f7623i = holder.getItemViewType() == -1 || holder.getItemViewType() == -9 || holder.getItemViewType() == -10 || holder.getItemViewType() == 6 || holder.getItemViewType() == 4 || holder.getItemViewType() == 2022;
    }
}
