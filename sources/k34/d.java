package k34;

import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class d extends c {
    @Override // k34.c
    public void v(JSONObject data, MagicSclViewContainer rootView, int i16) {
        o.g(data, "data");
        o.g(rootView, "rootView");
        m2.j("MicroMsg.MBBaseRemoveCoverViewJsApi", "invokeImpl:data:" + data + ",viewId:" + i16, null);
        if (rootView.getF64667e() == null) {
            m2.e("MicroMsg.MBBaseRemoveCoverViewJsApi", "rootView.getCustomViewContainer() == null", null);
            u("fail:coverview is null");
            return;
        }
        cl0.a f64667e = rootView.getF64667e();
        o.d(f64667e);
        if (!(f64667e.p(i16) != null)) {
            m2.e("MicroMsg.MBBaseRemoveCoverViewJsApi", "view for this viewId is null", null);
            u("fail:view for this viewId is null");
            return;
        }
        cl0.a f64667e2 = rootView.getF64667e();
        o.d(f64667e2);
        if (!f64667e2.r(i16)) {
            u("fail:removeView error");
            return;
        }
        u("");
        m2.j("MicroMsg.MBBaseRemoveCoverViewJsApi", "remove view:viewId:" + i16 + ",result:true", null);
    }
}
