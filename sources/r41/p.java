package r41;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.canvas.widget.AppBrandDrawableView;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class p extends c41.d {
    public static final int CTRL_INDEX = 67;
    public static final String NAME = "insertCanvas";

    @Override // c41.i
    public int H(JSONObject jSONObject) {
        return jSONObject.getInt("canvasId");
    }

    @Override // c41.d
    public View K(com.tencent.mm.plugin.appbrand.jsapi.t tVar, JSONObject jSONObject) {
        Context context = tVar.getContext();
        AppBrandDrawableView appBrandDrawableView = new AppBrandDrawableView(context);
        appBrandDrawableView.getDrawContext().f388317f = (w11.k) tVar.B(w11.k.class);
        appBrandDrawableView.getDrawContext().f388319h = tVar;
        appBrandDrawableView.setContentDescription(context.getString(R.string.f45991il));
        tVar.x(new n(this, appBrandDrawableView));
        tVar.A(new o(this, appBrandDrawableView));
        return new CoverViewContainer(context, appBrandDrawableView);
    }
}
