package cc4;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.vlog.ui.thumb.FrameListView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class q extends n {

    /* renamed from: d */
    public final FrameListView f22888d;

    /* renamed from: e */
    public final /* synthetic */ r f22889e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar, View itemView) {
        super(rVar, itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f22889e = rVar;
        View viewFindViewById = itemView.findViewById(R.id.gdt);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f22888d = (FrameListView) viewFindViewById;
    }

    @Override // cc4.n
    public void h(a trackInfo) {
        kotlin.jvm.internal.o.g(trackInfo, "trackInfo");
        r rVar = this.f22889e;
        boolean z16 = rVar.f22897m;
        FrameListView frameListView = this.f22888d;
        if (z16) {
            boolean z17 = getAdapterPosition() != rVar.f22892e;
            boolean z18 = getAdapterPosition() != rVar.f22893f;
            frameListView.f165954p = true;
            frameListView.f165955q = true;
            frameListView.f165956r = z17;
            frameListView.f165957s = z18;
        } else {
            boolean z19 = getAdapterPosition() == rVar.f22892e;
            boolean z26 = getAdapterPosition() == rVar.f22893f;
            frameListView.f165954p = z19;
            frameListView.f165955q = z26;
            frameListView.f165956r = false;
            frameListView.f165957s = false;
        }
        s0 s0Var = rVar.f22896i;
        if (s0Var != null) {
            frameListView.setThumbFetcherFactory(s0Var);
        }
        frameListView.setTrackInfo(trackInfo);
        this.itemView.setBackground(null);
        View view = this.itemView;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/thumb/FrameListAdapter$FrameViewHolder", "onBind", "(Lcom/tencent/mm/plugin/vlog/ui/thumb/BaseTrackThumbInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/vlog/ui/thumb/FrameListAdapter$FrameViewHolder", "onBind", "(Lcom/tencent/mm/plugin/vlog/ui/thumb/BaseTrackThumbInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        int i16 = rVar.f22894g;
        if (i16 >= 0) {
            if (trackInfo.f22835i == i16) {
                View view2 = this.itemView;
                view2.setBackground(is4.a.i(view2.getContext(), R.drawable.b96));
            } else {
                View view3 = this.itemView;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(4);
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/vlog/ui/thumb/FrameListAdapter$FrameViewHolder", "onBind", "(Lcom/tencent/mm/plugin/vlog/ui/thumb/BaseTrackThumbInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/vlog/ui/thumb/FrameListAdapter$FrameViewHolder", "onBind", "(Lcom/tencent/mm/plugin/vlog/ui/thumb/BaseTrackThumbInfo;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        this.itemView.setOnClickListener(new p(rVar, this));
    }

    @Override // cc4.n
    public void i() {
        FrameListView frameListView = this.f22888d;
        l65.k kVar = frameListView.f165962x;
        if (kVar != null) {
            kVar.destroy();
        }
        frameListView.f165962x = null;
        frameListView.f165947f = null;
        m2.j(frameListView.f165945d, "clearThumb", null);
        frameListView.f165948g.clear();
        frameListView.f165949h = null;
        frameListView.postInvalidate();
    }
}
