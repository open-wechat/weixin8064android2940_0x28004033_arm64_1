package u32;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.finder.convert.comment.FinderCommentImageGalleryView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class g1 implements AdapterView.OnItemSelectedListener {

    /* renamed from: d */
    public final /* synthetic */ FinderCommentImageGalleryView f369339d;

    public g1(FinderCommentImageGalleryView finderCommentImageGalleryView) {
        this.f369339d = finderCommentImageGalleryView;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/comment/FinderCommentImageGalleryView$init$2", "android/widget/AdapterView$OnItemSelectedListener", "onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        FinderCommentImageGalleryView finderCommentImageGalleryView = this.f369339d;
        if (!finderCommentImageGalleryView.f97557y0) {
            h52.n menuData = finderCommentImageGalleryView.getMenuData();
            boolean z16 = false;
            if (menuData != null && menuData.a(finderCommentImageGalleryView.getLocalImagePath())) {
                z16 = true;
            }
            finderCommentImageGalleryView.f97557y0 = z16;
        }
        AdapterView.OnItemSelectedListener onItemSelectedListener = finderCommentImageGalleryView.f97550r1;
        if (onItemSelectedListener != null) {
            onItemSelectedListener.onItemSelected(adapterView, view, i16, j16);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/comment/FinderCommentImageGalleryView$init$2", "android/widget/AdapterView$OnItemSelectedListener", "onItemSelected", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView) {
        AdapterView.OnItemSelectedListener onItemSelectedListener = this.f369339d.f97550r1;
        if (onItemSelectedListener != null) {
            onItemSelectedListener.onNothingSelected(adapterView);
        }
    }
}
