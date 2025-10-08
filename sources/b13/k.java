package b13;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.location.ui.PoiHeaderView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PoiHeaderView f11016d;

    public k(PoiHeaderView poiHeaderView) {
        this.f11016d = poiHeaderView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/location/ui/PoiHeaderView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        PoiHeaderView poiHeaderView = this.f11016d;
        intent.putExtra("rawUrl", x8.K0(poiHeaderView.f135957g) ? poiHeaderView.f135956f : poiHeaderView.f135957g);
        intent.putExtra("showShare", false);
        oq4.l.u(poiHeaderView.getContext(), "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/location/ui/PoiHeaderView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
