package com.tencent.mm.plugin.lite.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.PlatformView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public final class v1 implements PlatformView, MethodChannel.MethodCallHandler {

    /* renamed from: d, reason: collision with root package name */
    public final MethodChannel f135829d;

    /* renamed from: e, reason: collision with root package name */
    public final String f135830e;

    /* renamed from: f, reason: collision with root package name */
    public final WeakReference f135831f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f135832g;

    public v1(Context context, int i16, Map map, MethodChannel methodChannel) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f135829d = methodChannel;
        this.f135830e = "WxaLiteAppPlatformView." + hashCode();
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(this);
        }
        Object obj = map != null ? map.get("viewId") : null;
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        com.tencent.mm.sdk.platformtools.m2.j("WxaLiteAppBaseView", "reused view viewId: " + (num != null ? num.intValue() : -1), null);
        Object obj2 = map != null ? map.get("appId") : null;
        String str = obj2 instanceof String ? (String) obj2 : null;
        str = str == null ? "" : str;
        Object obj3 = map != null ? map.get(WxaLiteAppInfo.KEY_PAGE) : null;
        String str2 = obj3 instanceof String ? (String) obj3 : null;
        str2 = str2 == null ? "" : str2;
        Object obj4 = map != null ? map.get("query") : null;
        String str3 = obj4 instanceof String ? (String) obj4 : null;
        String str4 = str3 != null ? str3 : "";
        View viewTa = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Ta(context, false, false, null);
        Bundle bundle = new Bundle();
        bundle.putString("appId", str);
        bundle.putString(ConstantsKinda.INTENT_LITEAPP_PATH, str2);
        bundle.putString("query", str4);
        ((WxaLiteAppView) viewTa).f27573q = true;
        this.f135831f = new WeakReference(viewTa);
        ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).le(viewTa, bundle, true, false, new t1(this));
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void dispose() {
        if (getView() instanceof WxaLiteAppView) {
            HashMap map = com.tencent.mm.plugin.lite.w.f135849q;
            View view = getView();
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.plugin.lite.ui.WxaLiteAppView");
            map.remove(Long.valueOf(((WxaLiteAppView) view).getAppUuid()));
            StringBuilder sb6 = new StringBuilder("dispose uuid:");
            View view2 = getView();
            kotlin.jvm.internal.o.e(view2, "null cannot be cast to non-null type com.tencent.mm.plugin.lite.ui.WxaLiteAppView");
            sb6.append(((WxaLiteAppView) view2).getAppUuid());
            com.tencent.mm.sdk.platformtools.m2.s(this.f135830e, sb6.toString(), null);
            View view3 = getView();
            kotlin.jvm.internal.o.e(view3, "null cannot be cast to non-null type com.tencent.mm.plugin.lite.ui.WxaLiteAppView");
            ((WxaLiteAppView) view3).a();
            this.f135832g = false;
        }
        MethodChannel methodChannel = this.f135829d;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        }
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public View getView() {
        WeakReference weakReference = this.f135831f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void onFlutterViewAttached(View flutterView) {
        kotlin.jvm.internal.o.g(flutterView, "flutterView");
        super.onFlutterViewAttached(flutterView);
        if (this.f135832g) {
            WeakReference weakReference = this.f135831f;
            View view = weakReference != null ? (View) weakReference.get() : null;
            WxaLiteAppView wxaLiteAppView = view instanceof WxaLiteAppView ? (WxaLiteAppView) view : null;
            if (wxaLiteAppView == null) {
                return;
            }
            Object context = flutterView.getContext();
            androidx.lifecycle.y yVar = context instanceof androidx.lifecycle.y ? (androidx.lifecycle.y) context : null;
            if (yVar == null) {
                return;
            }
            yVar.getLifecycle().a(wxaLiteAppView);
        }
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void onFlutterViewDetached() {
        super.onFlutterViewDetached();
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall call, MethodChannel.Result result) {
        kotlin.jvm.internal.o.g(call, "call");
        kotlin.jvm.internal.o.g(result, "result");
        if (call.method.equals("onBackPressed")) {
            WeakReference weakReference = this.f135831f;
            View view = weakReference != null ? (View) weakReference.get() : null;
            if (view instanceof WxaLiteAppView) {
                LiteAppCenter.navigateBack(((WxaLiteAppView) view).getAppUuid(), true);
            }
        }
    }
}
