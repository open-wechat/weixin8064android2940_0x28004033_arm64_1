package kb3;

import android.graphics.Canvas;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import androidx.recyclerview.widget.z0;
import com.tencent.mm.plugin.mv.ui.widget.MvTracksEditView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class x extends z0 {

    /* renamed from: c, reason: collision with root package name */
    public int f288255c;

    /* renamed from: d, reason: collision with root package name */
    public int f288256d = -1;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MvTracksEditView f288257e;

    public x(MvTracksEditView mvTracksEditView) {
        this.f288257e = mvTracksEditView;
    }

    @Override // androidx.recyclerview.widget.z0
    public int c(RecyclerView recyclerView, h3 viewHolder) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        if (!(this.f288257e.getSelectedIndex() != -1) && recyclerView.getScrollState() == 0 && (viewHolder instanceof n)) {
            return z0.g(15, 0);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.z0
    public void h(Canvas c16, RecyclerView recyclerView, h3 viewHolder, float f16, float f17, int i16, boolean z16) {
        kotlin.jvm.internal.o.g(c16, "c");
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        if (i16 != 2) {
            super.h(c16, recyclerView, viewHolder, f16, f17, i16, z16);
            return;
        }
        MvTracksEditView mvTracksEditView = this.f288257e;
        u callback = mvTracksEditView.getCallback();
        if (callback != null) {
            ((eb3.h) callback).a(mvTracksEditView.f143201r + f17, v.f288251d, mvTracksEditView.getDraggingIndex());
        }
        super.h(c16, recyclerView, viewHolder, f16 - this.f288255c, f17, i16, z16);
    }

    @Override // androidx.recyclerview.widget.z0
    public boolean i(RecyclerView recyclerView, h3 viewHolder, h3 target) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        kotlin.jvm.internal.o.g(target, "target");
        if (!(viewHolder instanceof n) || !(target instanceof n)) {
            return false;
        }
        n nVar = (n) viewHolder;
        int iH = nVar.h();
        n nVar2 = (n) target;
        int iH2 = nVar2.h();
        this.f288256d = nVar2.h();
        m2.j("MicroMsg.MvTracksEditView", "move " + iH + " => " + iH2, null);
        c2 adapter = recyclerView.getAdapter();
        if (adapter == null) {
            return true;
        }
        adapter.notifyItemMoved(nVar.getAdapterPosition(), nVar2.getAdapterPosition());
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0129  */
    @Override // androidx.recyclerview.widget.z0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void k(androidx.recyclerview.widget.h3 r22, int r23) {
        /*
            Method dump skipped, instructions count: 807
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kb3.x.k(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.z0
    public void l(h3 viewHolder, int i16) {
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
    }
}
