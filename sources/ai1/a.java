package ai1;

import android.view.View;
import com.tencent.mm.plugin.ball.appbrand.FloatBallVideoPanelView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FloatBallVideoPanelView f3645d;

    public a(FloatBallVideoPanelView floatBallVideoPanelView) {
        this.f3645d = floatBallVideoPanelView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ball/appbrand/FloatBallVideoPanelView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View.OnClickListener onClickListener = this.f3645d.f87567h;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ball/appbrand/FloatBallVideoPanelView$init$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
