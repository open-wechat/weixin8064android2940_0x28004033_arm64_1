package y62;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveTaskBannerViewNew;
import com.tencent.mm.plugin.finder.live.widget.qy;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ha implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ta f430812d;

    public ha(ta taVar) {
        this.f430812d = taVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveAnchorTaskBannerController$checkAndShowBannerOnLiveBefore$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        da daVar = ta.f431769x;
        ta taVar = this.f430812d;
        daVar.a(taVar.getStore().getLiveRoomData(), 2, taVar.f431774q ? 2 : 1, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null);
        FinderLiveTaskBannerViewNew finderLiveTaskBannerViewNewP3 = taVar.P3();
        if (finderLiveTaskBannerViewNewP3 != null) {
            ah0.v.V(new com.tencent.mm.plugin.finder.live.widget.sx(false, finderLiveTaskBannerViewNewP3));
        }
        qy qyVar = taVar.f431771n;
        if (qyVar != null) {
            com.tencent.mm.plugin.finder.live.widget.d0.J(qyVar, null, false, 0, 7, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveAnchorTaskBannerController$checkAndShowBannerOnLiveBefore$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
