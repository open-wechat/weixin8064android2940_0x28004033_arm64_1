package gc;

import com.tencent.liteapp.WxaLiteAppWidgetAdapter;
import com.tencent.pigeon.liteapp.WxaLiteAppWidgetNavigateBackMessage;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes12.dex */
public final class j implements MethodChannel.Result {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WxaLiteAppWidgetAdapter f237202a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f237203b;

    public j(WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter, boolean z16) {
        this.f237202a = wxaLiteAppWidgetAdapter;
        this.f237203b = z16;
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public void error(String errorCode, String str, Object obj) {
        kotlin.jvm.internal.o.g(errorCode, "errorCode");
        rc.c.b("LiteApp.WxaLiteAppWidgetAdapter", "flutter navigate back.error: " + errorCode + ", " + str + ", " + obj, new Object[0]);
        this.f237202a.f27503q.finish();
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public void notImplemented() {
        rc.c.b("LiteApp.WxaLiteAppWidgetAdapter", "flutter navigate back.notImplemented", new Object[0]);
        this.f237202a.f27503q.finish();
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public void success(Object obj) {
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) obj).booleanValue()) {
            rc.c.c("LiteApp.WxaLiteAppWidgetAdapter", "flutter navigate back.do nothing in ui navigateback method", new Object[0]);
            return;
        }
        WxaLiteAppWidgetAdapter wxaLiteAppWidgetAdapter = this.f237202a;
        wxaLiteAppWidgetAdapter.f27501o.navigateBack(new WxaLiteAppWidgetNavigateBackMessage(wxaLiteAppWidgetAdapter.f27493d, this.f237203b), new i(wxaLiteAppWidgetAdapter));
    }
}
