package j24;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.l3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.story.ui.layout.GalleryLayoutManager;
import com.tencent.mm.plugin.story.ui.view.gallery.GalleryHorizontalControlView;

/* loaded from: classes4.dex */
public final class k2 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final RecyclerView f276353d;

    /* renamed from: e, reason: collision with root package name */
    public final g24.x f276354e;

    /* renamed from: f, reason: collision with root package name */
    public final GalleryHorizontalControlView f276355f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(View itemView, int i16, int i17) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.f43354no2);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.f276353d = recyclerView;
        g24.x xVar = new g24.x(i16, i17);
        this.f276354e = xVar;
        Context context = itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        GalleryLayoutManager galleryLayoutManager = new GalleryLayoutManager(context, 0);
        View viewFindViewById2 = itemView.findViewById(R.id.no6);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f276355f = (GalleryHorizontalControlView) viewFindViewById2;
        recyclerView.setAdapter(xVar);
        recyclerView.setLayoutManager(galleryLayoutManager);
        recyclerView.setFocusable(false);
        recyclerView.N(new e(0));
        androidx.recyclerview.widget.k2 itemAnimator = recyclerView.getItemAnimator();
        l3 l3Var = itemAnimator instanceof l3 ? (l3) itemAnimator : null;
        if (l3Var != null) {
            l3Var.f7827g = false;
        }
        recyclerView.setItemViewCacheSize(0);
    }
}
