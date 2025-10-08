package c71;

import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.video.AppBrandVideoView;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandVideoView f19946d;

    public j(AppBrandVideoView appBrandVideoView) {
        this.f19946d = appBrandVideoView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/video/AppBrandVideoView$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f19946d.setMute(!r7.U);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/video/AppBrandVideoView$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
