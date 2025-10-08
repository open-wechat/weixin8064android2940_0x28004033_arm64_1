package j24;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.story.ui.layout.GalleryLayoutManager;
import com.tencent.mm.plugin.story.ui.view.gallery.GalleryRecyclerView;

/* loaded from: classes4.dex */
public final class i extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ GalleryRecyclerView f276323d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(GalleryRecyclerView galleryRecyclerView) {
        super(2);
        this.f276323d = galleryRecyclerView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        View child = (View) obj2;
        kotlin.jvm.internal.o.g(child, "child");
        GalleryRecyclerView galleryRecyclerView = this.f276323d;
        galleryRecyclerView.getClass();
        int i16 = galleryRecyclerView.W1;
        galleryRecyclerView.W1 = iIntValue;
        RecyclerView recyclerView = galleryRecyclerView.V1;
        k2 k2Var = (k2) galleryRecyclerView.v0(child);
        galleryRecyclerView.V1 = k2Var != null ? k2Var.f276353d : null;
        di5.q qVar = galleryRecyclerView.onRowSelected;
        if (qVar != null) {
            qVar.invoke(Integer.valueOf(iIntValue), galleryRecyclerView.V1, k2Var != null ? k2Var.f276355f : null);
        }
        GalleryLayoutManager galleryLayoutManager = (GalleryLayoutManager) (recyclerView != null ? recyclerView.getLayoutManager() : null);
        if (galleryRecyclerView.getAdapter() instanceof k) {
            androidx.recyclerview.widget.c2 adapter = galleryRecyclerView.getAdapter();
            kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.plugin.story.ui.view.gallery.GalleryRecyclerView.VerticalAdapter");
            k kVar = (k) adapter;
            int i17 = galleryLayoutManager != null ? galleryLayoutManager.f161989x : 0;
            kVar.f276346f = i16;
            kVar.f276347g = i17;
        }
        return oh5.f0.f319900a;
    }
}
