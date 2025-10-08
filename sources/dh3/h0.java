package dh3;

import android.view.View;
import com.tencent.mm.plugin.radar.ui.RadarTipsView;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class h0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RadarTipsView f211533d;

    public h0(RadarTipsView radarTipsView) {
        this.f211533d = radarTipsView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/radar/ui/RadarTipsView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = RadarTipsView.f145802v;
        this.f211533d.a();
        ie0.a.h(this, "com/tencent/mm/plugin/radar/ui/RadarTipsView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
