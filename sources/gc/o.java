package gc;

import com.tencent.liteapp.WxaLiteAppWidgetAdapter;
import com.tencent.pigeon.liteapp.WxaLiteAppWidgetFlutterPluginApi;
import com.tencent.pigeon.liteapp.WxaLiteAppWidgetSetForbidRightGestureEnableMessage;
import java.util.HashMap;

/* loaded from: classes12.dex */
public final class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ WxaLiteAppWidgetAdapter f237211d;

    /* renamed from: e */
    public final /* synthetic */ WxaLiteAppWidgetSetForbidRightGestureEnableMessage f237212e;

    /* renamed from: f */
    public final /* synthetic */ boolean f237213f;

    public o(WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter, WxaLiteAppWidgetSetForbidRightGestureEnableMessage wxaLiteAppWidgetSetForbidRightGestureEnableMessage, boolean z16) {
        this.f237211d = wxaLiteAppWidgetAdapter;
        this.f237212e = wxaLiteAppWidgetSetForbidRightGestureEnableMessage;
        this.f237213f = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter = this.f237211d;
        WxaLiteAppWidgetFlutterPluginApi wxaLiteAppWidgetFlutterPluginApi = wxaLiteAppWidgetAdapter.f27501o;
        boolean z16 = this.f237213f;
        wxaLiteAppWidgetFlutterPluginApi.setForbidRightGestureEnable(this.f237212e, new n(wxaLiteAppWidgetAdapter, z16));
        HashMap map = new HashMap();
        map.put("activityId", String.valueOf(wxaLiteAppWidgetAdapter.f27493d));
        map.put("enable", Boolean.valueOf(z16));
        qf5.n.i().k(wxaLiteAppWidgetAdapter.f27495f, "setForbidRightGestureEnable", map);
    }
}
