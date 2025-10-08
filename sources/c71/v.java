package c71;

import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.video.AppBrandVideoView;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class v implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandVideoView f19976d;

    public v(AppBrandVideoView appBrandVideoView) {
        this.f19976d = appBrandVideoView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/video/AppBrandVideoView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AppBrandVideoView appBrandVideoView = this.f19976d;
        appBrandVideoView.s(!appBrandVideoView.m(), appBrandVideoView.f78610d);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/video/AppBrandVideoView$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
