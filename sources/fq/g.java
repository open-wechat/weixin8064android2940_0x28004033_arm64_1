package fq;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.emoji.panel.SmileyPanelView;
import com.tencent.mm.emoji.panel.layout.SmileyLayoutManager;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SmileyPanelView f232688d;

    public g(SmileyPanelView smileyPanelView) {
        this.f232688d = smileyPanelView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SmileyPanelView smileyPanelView = this.f232688d;
        smileyPanelView.f61818z.setEmpty();
        smileyPanelView.f61818z.union(smileyPanelView.f61815w.getLeft(), smileyPanelView.f61815w.getTop(), smileyPanelView.f61815w.getRight(), smileyPanelView.f61815w.getBottom());
        smileyPanelView.f61818z.union(smileyPanelView.f61817y.getLeft(), smileyPanelView.f61817y.getTop(), smileyPanelView.f61817y.getRight(), smileyPanelView.f61817y.getBottom());
        smileyPanelView.f61818z.offset(-smileyPanelView.f61814v.getLeft(), -smileyPanelView.f61814v.getTop());
        RecyclerView.LayoutManager layoutManager = smileyPanelView.f61814v.getLayoutManager();
        SmileyLayoutManager smileyLayoutManager = layoutManager instanceof SmileyLayoutManager ? (SmileyLayoutManager) layoutManager : null;
        if (smileyLayoutManager != null) {
            Rect rect = smileyPanelView.f61818z;
            o.g(rect, "rect");
            smileyLayoutManager.D.set(rect);
            smileyLayoutManager.e0();
        }
    }
}
