package jg2;

import android.view.View;
import com.tencent.mm.plugin.finder.nearby.live.square.NearbyLiveSquareUIC;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbyLiveSquareUIC f279822d;

    public d(NearbyLiveSquareUIC nearbyLiveSquareUIC) {
        this.f279822d = nearbyLiveSquareUIC;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/live/square/NearbyLiveSquareUIC$initSearchItem$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        NearbyLiveSquareUIC.B3(this.f279822d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/live/square/NearbyLiveSquareUIC$initSearchItem$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
