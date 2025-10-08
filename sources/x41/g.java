package x41;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import c41.h;
import com.tencent.mm.plugin.appbrand.jsapi.container.AppBrandNativeContainerView;
import com.tencent.mm.plugin.appbrand.jsapi.container.WrapperNativeContainerView;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import zc1.z;

/* loaded from: classes8.dex */
public class g extends h {
    public static final int CTRL_INDEX = 510;
    public static final String NAME = "updatePositioningContainer";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.getInt("containerId");
    }

    @Override // c41.h
    public boolean K(t tVar, int i16, View view, JSONObject jSONObject) {
        if (!(view instanceof WrapperNativeContainerView)) {
            return false;
        }
        int iJ = z.j(jSONObject, "contentOffsetLeft", 0);
        int iJ2 = z.j(jSONObject, "contentOffsetTop", 0);
        int iOptInt = jSONObject.optInt("animate", 0);
        WrapperNativeContainerView wrapperNativeContainerView = (WrapperNativeContainerView) view;
        try {
            wrapperNativeContainerView.setVisibility(jSONObject.getBoolean("visible") ? 0 : 4);
        } catch (JSONException unused) {
        }
        AppBrandNativeContainerView appBrandNativeContainerView = (AppBrandNativeContainerView) wrapperNativeContainerView.d(AppBrandNativeContainerView.class);
        m2.j("MicroMsg.JsApiUpdatePositioningContainer", "scrollLeft:%d, scrollTop:%d, animation:%d", Integer.valueOf(iJ), Integer.valueOf(iJ2), Integer.valueOf(iOptInt));
        if (iOptInt == 1) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(appBrandNativeContainerView, "x", appBrandNativeContainerView.getX(), -iJ);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(appBrandNativeContainerView, "y", appBrandNativeContainerView.getY(), -iJ2);
            objectAnimatorOfFloat.addUpdateListener(new d(this, appBrandNativeContainerView));
            objectAnimatorOfFloat2.addUpdateListener(new e(this, appBrandNativeContainerView));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(1000L);
            animatorSet.setInterpolator(new f(this, 0.0f, 0.0f, 0.58f, 1.0f));
            animatorSet.setTarget(appBrandNativeContainerView);
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.start();
        } else {
            appBrandNativeContainerView.setX(-iJ);
            appBrandNativeContainerView.setY(-iJ2);
        }
        int iJ3 = z.j(jSONObject, "innerHeight", appBrandNativeContainerView.getHeight());
        int iJ4 = z.j(jSONObject, "innerWidth", appBrandNativeContainerView.getWidth());
        m2.j("MicroMsg.JsApiUpdatePositioningContainer", "innerHeight:%d, innerWidth:%d", Integer.valueOf(iJ3), Integer.valueOf(iJ4));
        ViewGroup.LayoutParams layoutParams = appBrandNativeContainerView.getLayoutParams();
        layoutParams.height = iJ3;
        layoutParams.width = iJ4;
        appBrandNativeContainerView.setLayoutParams(layoutParams);
        return true;
    }
}
