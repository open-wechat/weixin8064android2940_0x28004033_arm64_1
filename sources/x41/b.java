package x41;

import android.view.View;
import com.tencent.mm.plugin.appbrand.jsapi.container.AppBrandNativeContainerView;
import com.tencent.mm.plugin.appbrand.jsapi.container.WrapperNativeContainerView;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import org.json.JSONObject;
import zc1.z;

/* loaded from: classes8.dex */
public class b extends c41.d {
    public static final int CTRL_INDEX = 509;
    public static final String NAME = "insertPositioningContainer";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.getInt("containerId");
    }

    @Override // c41.d
    public View K(t tVar, JSONObject jSONObject) {
        AppBrandNativeContainerView appBrandNativeContainerView = new AppBrandNativeContainerView(tVar.getContext());
        appBrandNativeContainerView.setBackgroundColor(0);
        boolean zOptBoolean = jSONObject.optBoolean("visible", true);
        boolean zOptBoolean2 = jSONObject.optBoolean("canFullScreenByChild", false);
        int iJ = z.j(jSONObject, "contentOffsetLeft", 0);
        int iJ2 = z.j(jSONObject, "contentOffsetTop", 0);
        appBrandNativeContainerView.setX(-iJ);
        appBrandNativeContainerView.setY(-iJ2);
        WrapperNativeContainerView wrapperNativeContainerView = new WrapperNativeContainerView(tVar.getContext(), appBrandNativeContainerView);
        wrapperNativeContainerView.setVisibility(zOptBoolean ? 0 : 4);
        wrapperNativeContainerView.setDuplicateParentStateEnabled(true);
        appBrandNativeContainerView.setDuplicateParentStateEnabled(true);
        appBrandNativeContainerView.setFullscreenWithChild(zOptBoolean2);
        return wrapperNativeContainerView;
    }

    @Override // c41.d
    public void N(t tVar, int i16, View view, JSONObject jSONObject) {
        view.setOnTouchListener(new a(this));
    }
}
