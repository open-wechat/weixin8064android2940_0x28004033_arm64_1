package fa2;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import c75.s0;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes3.dex */
public final class i extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final da2.a f227617e;

    public i(da2.a aVar) {
        this.f227617e = aVar;
    }

    @Override // c75.r
    public int e() {
        return R.layout.e4y;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        ga2.b item = (ga2.b) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        StaggeredGridLayoutManager.LayoutParams layoutParams2 = layoutParams instanceof StaggeredGridLayoutManager.LayoutParams ? (StaggeredGridLayoutManager.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.f7623i = true;
        }
        View viewFindViewById = holder.itemView.findViewById(R.id.f41253t11);
        ViewGroup viewGroup = (ViewGroup) holder.itemView.findViewById(R.id.t0z);
        viewFindViewById.setOnClickListener(new g(this));
        viewGroup.setOnClickListener(new h(this));
    }
}
