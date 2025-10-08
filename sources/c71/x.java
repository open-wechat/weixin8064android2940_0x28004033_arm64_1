package c71;

import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.video.AppBrandVideoView;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandVideoView f19984d;

    public x(AppBrandVideoView appBrandVideoView) {
        this.f19984d = appBrandVideoView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/video/AppBrandVideoView$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppBrandVideoView appBrandVideoView = this.f19984d;
        if (appBrandVideoView.f78612f.isPlaying()) {
            appBrandVideoView.t();
        } else {
            appBrandVideoView.x();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/video/AppBrandVideoView$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
