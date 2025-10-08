package j24;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.v2;
import com.tencent.mm.R;
import com.tencent.mm.plugin.story.ui.view.gallery.GalleryHorizontalControlView;
import com.tencent.mm.plugin.story.ui.view.gallery.GalleryRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public final class k extends androidx.recyclerview.widget.c2 {

    /* renamed from: e, reason: collision with root package name */
    public di5.l f276345e;

    /* renamed from: g, reason: collision with root package name */
    public int f276347g;

    /* renamed from: h, reason: collision with root package name */
    public final v2 f276348h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ GalleryRecyclerView f276349i;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f276344d = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public int f276346f = -1;

    public k(GalleryRecyclerView galleryRecyclerView) {
        this.f276349i = galleryRecyclerView;
        v2 v2Var = new v2();
        this.f276348h = v2Var;
        v2Var.e(0, 2);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f276344d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        k2 holder = (k2) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        ArrayList arrayList = this.f276344d;
        Object obj = arrayList.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        g24.x xVar = holder.f276354e;
        xVar.getClass();
        ArrayList arrayList2 = xVar.f235298f;
        arrayList2.clear();
        arrayList2.addAll((List) obj);
        xVar.f235299g = this.f276349i.isActive;
        xVar.notifyDataSetChanged();
        Object obj2 = arrayList.get(i16);
        kotlin.jvm.internal.o.f(obj2, "get(...)");
        GalleryHorizontalControlView galleryHorizontalControlView = holder.f276355f;
        galleryHorizontalControlView.a((List) obj2);
        di5.l lVar = this.f276345e;
        if (lVar != null) {
            lVar.invoke(Integer.valueOf(i16));
        }
        int i17 = i16 == this.f276346f ? this.f276347g : 0;
        RecyclerView recyclerView = holder.f276353d;
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList3.add(Integer.valueOf(i17));
        Collections.reverse(arrayList3);
        ie0.a.d(recyclerView, arrayList3.toArray(), "com/tencent/mm/plugin/story/ui/view/gallery/GalleryRecyclerView$VerticalAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/story/ui/view/gallery/VerticalViewHolder;I)V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/story/ui/view/gallery/GalleryRecyclerView$VerticalAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/story/ui/view/gallery/VerticalViewHolder;I)V", "Undefined", "scrollToPosition", "(I)V");
        galleryHorizontalControlView.setSelection(i17);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.cwn, parent, false);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        layoutParams.width = parent.getWidth();
        layoutParams.height = parent.getHeight();
        viewInflate.setLayoutParams(layoutParams);
        k2 k2Var = new k2(viewInflate, parent.getWidth(), parent.getHeight());
        k2Var.f276353d.setRecycledViewPool(this.f276348h);
        return k2Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewAttachedToWindow(h3 h3Var) {
        k2 holder = (k2) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewAttachedToWindow(holder);
        RecyclerView recyclerView = holder.f276353d;
        if (recyclerView.getChildCount() > 0) {
            h3 h3VarV0 = recyclerView.v0(recyclerView.getChildAt(0));
            if (h3VarV0 instanceof g24.y) {
                ((g24.y) h3VarV0).h();
            }
        }
    }
}
