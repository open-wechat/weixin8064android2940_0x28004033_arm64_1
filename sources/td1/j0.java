package td1;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.appbrand.widget.desktop.DragFeatureView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Collections;
import java.util.List;

/* loaded from: classes9.dex */
public class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final h3 f363659d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DragFeatureView f363660e;

    public j0(DragFeatureView dragFeatureView, h3 h3Var) {
        this.f363660e = dragFeatureView;
        this.f363659d = h3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        h3 h3Var = this.f363659d;
        if (h3Var == null) {
            return;
        }
        DragFeatureView dragFeatureView = this.f363660e;
        int i16 = dragFeatureView.f85858m;
        int adapterPosition = h3Var.getAdapterPosition();
        if (adapterPosition >= 0 || i16 >= 0) {
            Object[] objArr = new Object[4];
            boolean z16 = false;
            objArr[0] = Boolean.valueOf(dragFeatureView.f85857i != h3Var);
            objArr[1] = Boolean.valueOf(((ud1.f) dragFeatureView.f85854f).c(dragFeatureView.getRecyclerView(), dragFeatureView.f85857i, this.f363659d, i16, adapterPosition));
            objArr[2] = Integer.valueOf(i16);
            objArr[3] = Integer.valueOf(adapterPosition);
            m2.j("MicroMsg.DragFeatureView", "move run %b, onMove: %b, from: %d, to: %d", objArr);
            if (dragFeatureView.f85857i != h3Var) {
                if (((ud1.f) dragFeatureView.f85854f).c(dragFeatureView.getRecyclerView(), dragFeatureView.f85857i, this.f363659d, i16, adapterPosition)) {
                    ud1.c cVar = dragFeatureView.f85854f;
                    RecyclerView recyclerView = dragFeatureView.getRecyclerView();
                    h3 h3Var2 = dragFeatureView.f85857i;
                    ud1.f fVar = (ud1.f) cVar;
                    fVar.getClass();
                    m2.j("MicroMsg.ItemMoveHelper", "[onMoved] position:" + h3Var2.getAdapterPosition() + " target:" + h3Var.getAdapterPosition(), null);
                    List list = fVar.f372173c;
                    m2.j("MicroMsg.ItemMoveHelper", "onMoved mList: %d", Integer.valueOf(list.hashCode()));
                    if (i16 >= 0 && i16 < list.size() && adapterPosition >= 0 && adapterPosition < list.size()) {
                        if (i16 < adapterPosition) {
                            int i17 = i16;
                            while (i17 < adapterPosition) {
                                int i18 = i17 + 1;
                                Collections.swap(list, i17, i18);
                                i17 = i18;
                            }
                        } else {
                            int i19 = i16;
                            while (i19 > adapterPosition) {
                                int i26 = i19 - 1;
                                Collections.swap(list, i19, i26);
                                i19 = i26;
                            }
                        }
                        m2.j("MicroMsg.ItemMoveHelper", "onMoved end mList: %d", Integer.valueOf(list.hashCode()));
                        recyclerView.getAdapter().notifyItemMoved(i16, adapterPosition);
                        if (fVar.f372176f != null) {
                            fVar.f372178h = adapterPosition;
                        }
                        recyclerView.getAdapter().notifyItemRangeChanged(0, recyclerView.getAdapter().getItemCount(), Boolean.TRUE);
                        z16 = true;
                    }
                    if (z16) {
                        dragFeatureView.f85858m = adapterPosition;
                    }
                }
            }
        }
    }
}
