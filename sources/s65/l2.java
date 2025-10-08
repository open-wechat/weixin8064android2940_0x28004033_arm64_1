package s65;

import android.view.MotionEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.view.MediaBanner;

/* loaded from: classes9.dex */
public final class l2 implements l3 {

    /* renamed from: a */
    public float f352551a;

    /* renamed from: b */
    public final /* synthetic */ MediaBanner f352552b;

    public l2(MediaBanner mediaBanner) {
        this.f352552b = mediaBanner;
    }

    @Override // s65.l3
    public void a(MotionEvent event) {
        RecyclerView.LayoutManager layoutManager;
        kotlin.jvm.internal.o.g(event, "event");
        int action = event.getAction();
        MediaBanner mediaBanner = this.f352552b;
        if (action == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaBanner", "[pauseLoopPlay] isAutoPlay:" + mediaBanner.isAutoPlay, null);
            if (mediaBanner.isAutoPlay) {
                com.tencent.mm.sdk.platformtools.q3 q3Var = mediaBanner.f200042t;
                q3Var.removeMessages(1);
                q3Var.sendEmptyMessageDelayed(1, 2000L);
            }
        }
        RecyclerView parentRecyclerView = mediaBanner.getParentRecyclerView();
        Object layoutManager2 = parentRecyclerView != null ? parentRecyclerView.getLayoutManager() : null;
        if (!(layoutManager2 instanceof m2) || (layoutManager = mediaBanner.getPagerView().getLayoutManager()) == null) {
            return;
        }
        RecyclerView.LayoutManager layoutManager3 = (layoutManager instanceof LinearLayoutManager) && ((LinearLayoutManager) layoutManager).getItemCount() > 1 ? layoutManager : null;
        if (layoutManager3 != null) {
            if (event.getAction() == 0) {
                this.f352551a = event.getRawX();
            } else if (event.getAction() == 2 && Math.abs(event.getRawX() - this.f352551a) >= 10.0f) {
                ((FinderLinearLayoutManager) ((m2) layoutManager2)).C = false;
            }
            if (event.getAction() == 1 || event.getAction() == 3) {
                ((FinderLinearLayoutManager) ((m2) layoutManager2)).C = true;
            }
        }
    }

    @Override // s65.l3
    public boolean b(int i16, MotionEvent event, boolean z16) {
        kotlin.jvm.internal.o.g(event, "event");
        this.f352552b.getClass();
        return z16;
    }
}
