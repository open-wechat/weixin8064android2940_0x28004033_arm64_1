package bj4;

import android.view.ViewParent;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.t2;
import com.tencent.mm.feature.emoji.api.y6;
import com.tencent.mm.feature.emoji.api.z6;
import com.tencent.mm.plugin.webview.emojistore.ui.SimilarEmojiLoadMoreRecyclerView;
import com.tencent.mm.plugin.webview.emojistore.ui.SosSimilarUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class c extends t2 {

    /* renamed from: d */
    public final /* synthetic */ SimilarEmojiLoadMoreRecyclerView f16529d;

    public c(SimilarEmojiLoadMoreRecyclerView similarEmojiLoadMoreRecyclerView) {
        this.f16529d = similarEmojiLoadMoreRecyclerView;
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrollStateChanged(RecyclerView recyclerView, int i16) {
        y6 y6Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/emojistore/ui/SimilarEmojiLoadMoreRecyclerView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", this, array);
        if (i16 == 0) {
            SimilarEmojiLoadMoreRecyclerView similarEmojiLoadMoreRecyclerView = this.f16529d;
            if (!similarEmojiLoadMoreRecyclerView.f172013o2 && similarEmojiLoadMoreRecyclerView.getLayoutManager() != null && similarEmojiLoadMoreRecyclerView.getAdapter() != null) {
                if (((GridLayoutManager) similarEmojiLoadMoreRecyclerView.getLayoutManager()).y() + 1 + ((GridLayoutManager) similarEmojiLoadMoreRecyclerView.getLayoutManager()).f7537w >= similarEmojiLoadMoreRecyclerView.getAdapter().getItemCount() && (y6Var = similarEmojiLoadMoreRecyclerView.f172012n2) != null) {
                    similarEmojiLoadMoreRecyclerView.getAdapter();
                    SosSimilarUI sosSimilarUI = (SosSimilarUI) y6Var;
                    d dVar = sosSimilarUI.f172014e;
                    if (dVar.f16536m) {
                        ViewParent viewParent = sosSimilarUI.f172016g;
                        boolean z16 = viewParent instanceof z6;
                        z6 z6Var = z16 ? (z6) viewParent : null;
                        if ((z6Var == null || ((SimilarEmojiLoadMoreRecyclerView) z6Var).f172013o2) ? false : true) {
                            z6 z6Var2 = z16 ? (z6) viewParent : null;
                            if (z6Var2 != null) {
                                SimilarEmojiLoadMoreRecyclerView similarEmojiLoadMoreRecyclerView2 = (SimilarEmojiLoadMoreRecyclerView) z6Var2;
                                if (!similarEmojiLoadMoreRecyclerView2.f172013o2) {
                                    similarEmojiLoadMoreRecyclerView2.f172013o2 = true;
                                }
                            }
                            sosSimilarUI.N6();
                            dVar.b(sosSimilarUI);
                        }
                    }
                }
                ie0.a.h(this, "com/tencent/mm/plugin/webview/emojistore/ui/SimilarEmojiLoadMoreRecyclerView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
                return;
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/emojistore/ui/SimilarEmojiLoadMoreRecyclerView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V");
    }

    @Override // androidx.recyclerview.widget.t2
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(recyclerView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/emojistore/ui/SimilarEmojiLoadMoreRecyclerView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/webview/emojistore/ui/SimilarEmojiLoadMoreRecyclerView$1", "androidx/recyclerview/widget/RecyclerView$OnScrollListener", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V");
    }
}
