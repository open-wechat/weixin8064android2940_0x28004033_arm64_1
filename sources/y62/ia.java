package y62;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveTaskBannerViewNew;
import com.tencent.mm.plugin.finder.live.widget.qy;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ia implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ta f430898d;

    public ia(ta taVar) {
        this.f430898d = taVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/LiveAnchorTaskBannerController$getBannerViewOnLiving$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ta taVar = this.f430898d;
        FinderLiveTaskBannerViewNew finderLiveTaskBannerViewNew = taVar.f431772o;
        if (finderLiveTaskBannerViewNew != null) {
            ah0.v.V(new com.tencent.mm.plugin.finder.live.widget.sx(false, finderLiveTaskBannerViewNew));
        }
        qy qyVar = taVar.f431771n;
        if (qyVar != null) {
            com.tencent.mm.plugin.finder.live.widget.d0.J(qyVar, null, false, 0, 7, null);
        }
        ta.f431769x.a(taVar.getStore().getLiveRoomData(), 2, 1, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/LiveAnchorTaskBannerController$getBannerViewOnLiving$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
